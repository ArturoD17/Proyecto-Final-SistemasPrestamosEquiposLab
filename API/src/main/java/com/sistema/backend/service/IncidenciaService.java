package com.sistema.backend.service;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.sistema.backend.model.Incidencia;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class IncidenciaService {

    private static final String COLLECTION = "incidencias";

    //  LISTAR
    public List<Incidencia> listar() {
        try {
            Firestore db = FirestoreClient.getFirestore();

            return db.collection(COLLECTION)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .map(doc -> doc.toObject(Incidencia.class))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException("Error al listar incidencias", e);
        }
    }

    // GUARDAR
    public Incidencia guardar(Incidencia incidencia) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            String id = UUID.randomUUID().toString();
            incidencia.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(incidencia);

            return incidencia;

        } catch (Exception e) {
            throw new RuntimeException("Error al guardar incidencia", e);
        }
    }

    //  ACTUALIZAR
    public Incidencia actualizar(String id, Incidencia incidencia) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            incidencia.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(incidencia);

            return incidencia;

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar incidencia", e);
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
            throw new RuntimeException("Error al eliminar incidencia", e);
        }
    }
}