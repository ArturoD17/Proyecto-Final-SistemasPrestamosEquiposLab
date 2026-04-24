// =========================
// FIREBASE 
// =========================
const firebaseConfig = {
  apiKey: "AIzaSyB7ztWBZuK4vSAYdJ-2GGdt2hHdKioOy90",
  authDomain: "prestamos-equipos-d9fe7.firebaseapp.com",
  projectId: "prestamos-equipos-d9fe7",
  storageBucket: "prestamos-equipos-d9fe7.appspot.com",
  messagingSenderId: "236861761486",
  appId: "1:236861761486:web:fcc30e67c8c1057dc96d9f"
};

if (!firebase.apps.length) {
    firebase.initializeApp(firebaseConfig);
}

const db = firebase.firestore();

console.log("🔥 Firebase listo");


// =========================
// VARIABLES
// =========================
let prestamos = [];
let inventario = [];
let usuarioLogueado = JSON.parse(localStorage.getItem("usuario"));


// =========================
//  LOGIN
// =========================
function login() {

    let input = document.getElementById("loginUsuario").value.trim();
    let pass = document.getElementById("loginClave").value;
    let msg = document.getElementById("mensajeLogin");

    if (!input || !pass) {
        msg.innerText = "Completa usuario y contraseña";
        return;
    }

    db.collection("usuarios").get().then(snapshot => {

        let encontrado = null;

        snapshot.forEach(doc => {
            let u = doc.data();

            if (
                (u.usuario === input ||
                 u.matricula === input ||
                 u.correo === input) &&
                u.contraseña === pass
            ) {
                encontrado = u;
            }
        });

        if (encontrado) {

            usuarioLogueado = encontrado;
            localStorage.setItem("usuario", JSON.stringify(encontrado));

            msg.innerText = "Acceso correcto";

            setTimeout(() => {
                window.location.href = "dashboard.html";
            }, 800);

        } else {
            msg.innerText = "Usuario o contraseña incorrectos";
        }
    });
}


// =========================
//  REGISTRO
// =========================
function registrar() {

    let nombre = document.getElementById("nombre").value.trim();
    let matricula = document.getElementById("matricula").value.trim();
    let correo = document.getElementById("correo").value.trim();
    let usuario = document.getElementById("regUsuario").value.trim();
    let clave = document.getElementById("regClave").value;
    let msg = document.getElementById("mensajeRegistro");

    if (!nombre || !matricula || !correo || !usuario || !clave) {
        msg.innerText = "Completa todos los campos";
        msg.style.color = "red";
        return;
    }

    db.collection("usuarios")
        .where("matricula", "==", matricula)
        .get()
        .then(snap => {

            if (!snap.empty) throw new Error("EXISTE");

            return db.collection("usuarios").add({
                nombre,
                matricula,
                correo,
                usuario,
                contraseña: clave,
                fecha: new Date().toISOString()
            });
        })
        .then(docRef => {
            return db.collection("usuarios").doc(docRef.id).update({
                id: docRef.id
            });
        })
        .then(() => {

            msg.innerText = "Usuario registrado ✔";
            msg.style.color = "green";

        })
        .catch(err => {

            msg.innerText = err.message === "EXISTE"
                ? "❌ Usuario ya existe"
                : "Error al registrar";

            msg.style.color = "red";
        });
}


// =========================
//  RESERVA (FIREBASE + AUTO ID)
// =========================
function reservarEquipo() {

    let equipo = document.getElementById("equipo").value;
    let estudiante = document.getElementById("estudiante").value;
    let matricula = document.getElementById("matricula").value;
    let inicio = document.getElementById("fechaInicio")?.value;
    let fin = document.getElementById("fechaFin")?.value;
    let msg = document.getElementById("mensaje");

    if (!equipo || !estudiante || !matricula || !inicio || !fin) {
        msg.innerText = "Complete todos los campos";
        msg.style.color = "red";
        return;
    }

    let data = {
        equipo,
        estudiante,
        matricula,
        inicio,
        fin,
        estado: "Activo",
        fecha: new Date().toISOString()
    };

    //  FIREBASE CREA LA COLECCIÓN AUTOMÁTICAMENTE
    db.collection("prestamos").add(data)
    .then((docRef) => {

        // guardar ID dentro del documento
        return db.collection("prestamos").doc(docRef.id).update({
            id: docRef.id
        });
    })
    .then(() => {

        return db.collection("incidencias").add({
            equipo,
            estudiante,
            matricula,
            descripcion: "Reserva automática",
            gravedad: "info",
            fecha: new Date().toISOString()
        });
    })
    .then(() => {

        msg.innerText = "Reserva exitosa ✔";
        msg.style.color = "green";

    })
    .catch(err => {
        console.error(err);
        msg.innerText = "Error al reservar";
        msg.style.color = "red";
    });
}


// =========================
// PRESTAMOS EN TIEMPO REAL
// =========================
function cargarPrestamos() {

    db.collection("prestamos").onSnapshot(snapshot => {

        prestamos = [];

        snapshot.forEach(doc => {
            let p = doc.data();

            prestamos.push(p);
        });

        renderHistorial();
        actualizarCards();
    });
}


// =========================
//  DASHBOARD CARDS
// =========================
function actualizarCards() {

    let total = new Set(prestamos.map(p => p.equipo)).size;
    let prestados = prestamos.filter(p => p.estado === "Activo").length;
    let disponibles = total - prestados;

    document.getElementById("totalEquipos").innerText = total;
    document.getElementById("equiposPrestados").innerText = prestados;
    document.getElementById("equiposDisponibles").innerText = disponibles;
}


// =========================
//  HISTORIAL
// =========================
function renderHistorial() {

    let tbody = document.getElementById("historial");
    if (!tbody) return;

    tbody.innerHTML = "";

    prestamos.forEach(p => {

        tbody.innerHTML += `
            <tr>
                <td>${p.equipo || ""}</td>
                <td>${p.estudiante || ""}</td>
                <td>${p.matricula || ""}</td>
                <td>${p.inicio || ""}</td>
                <td>${p.fin || ""}</td>
                <td>${p.estado || ""}</td>
                <td>${p.fecha || ""}</td>
            </tr>
        `;
    });
}


// =========================
// INIT
// =========================
window.onload = function () {

    console.log("Sistema cargado ✔");

    cargarPrestamos();
};