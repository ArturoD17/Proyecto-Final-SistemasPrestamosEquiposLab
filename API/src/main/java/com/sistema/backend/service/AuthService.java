package com.sistema.backend.service;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.sistema.backend.model.Usuario;
import com.sistema.backend.security.JwtUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private static final String COLLECTION = "usuarios";

    public String login(String input, String clave) {

        try {
            Firestore db = FirestoreClient.getFirestore();

            List<Usuario> usuarios = db.collection(COLLECTION)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .map(doc -> doc.toObject(Usuario.class))
                    .toList();

            Usuario encontrado = usuarios.stream()
                    .filter(u ->
                            (u.getUsuario() != null && u.getUsuario().equals(input)) ||
                            (u.getCorreo() != null && u.getCorreo().equals(input)) ||
                            (u.getMatricula() != null && u.getMatricula().equals(input))
                    )
                    .findFirst()
                    .orElse(null);

            if (encontrado == null) {
                throw new RuntimeException("Usuario no encontrado");
            }

            if (!encontrado.getClave().equals(clave)) {
                throw new RuntimeException("Contraseña incorrecta");
            }

            //  Generar token JWT
            return JwtUtil.generateToken(encontrado.getUsuario());

        } catch (Exception e) {
            throw new RuntimeException("Error en autenticación: " + e.getMessage());
        }
    }
}