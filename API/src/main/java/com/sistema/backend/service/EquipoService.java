package com.sistema.backend.service;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.sistema.backend.model.Equipo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EquipoService {

    private static final String COLLECTION = "equipos";

    public List<Equipo> listar() {
        try {
            Firestore db = FirestoreClient.getFirestore();

            return db.collection(COLLECTION)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .map(doc -> doc.toObject(Equipo.class))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Equipo guardar(Equipo equipo) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            String id = UUID.randomUUID().toString();
            equipo.setId(id);

            db.collection(COLLECTION).document(id).set(equipo);

            return equipo;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Equipo actualizar(String id, Equipo equipo) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            equipo.setId(id);

            db.collection(COLLECTION).document(id).set(equipo);

            return equipo;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminar(String id) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            db.collection(COLLECTION).document(id).delete();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}