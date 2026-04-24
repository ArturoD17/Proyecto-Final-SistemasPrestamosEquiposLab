package com.sistema.backend.service;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.sistema.backend.model.Prestamo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PrestamoService {

    private static final String COLLECTION = "prestamos";

    //  LISTAR
    public List<Prestamo> listar() {
        try {
            Firestore db = FirestoreClient.getFirestore();

            return db.collection(COLLECTION)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .map(doc -> doc.toObject(Prestamo.class))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException("Error al listar préstamos", e);
        }
    }

    //  GUARDAR
    public Prestamo guardar(Prestamo prestamo) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            String id = UUID.randomUUID().toString();
            prestamo.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(prestamo);

            return prestamo;

        } catch (Exception e) {
            throw new RuntimeException("Error al guardar préstamo", e);
        }
    }

    //  ACTUALIZAR
    public Prestamo actualizar(String id, Prestamo prestamo) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            prestamo.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(prestamo);

            return prestamo;

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar préstamo", e);
        }
    }

    //  ELIMINAR
    public void eliminar(String id) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            db.collection(COLLECTION)
                    .document(id)
                    .delete();

        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar préstamo", e);
        }
    }
}