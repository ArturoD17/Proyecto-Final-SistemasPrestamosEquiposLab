package com.sistema.backend.service;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.sistema.backend.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private static final String COLLECTION = "usuarios";

    // LISTAR
    public List<Usuario> listar() {
        try {
            Firestore db = FirestoreClient.getFirestore();

            return db.collection(COLLECTION)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .map(doc -> doc.toObject(Usuario.class))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException("Error al listar usuarios", e);
        }
    }

    //  GUARDAR
    public Usuario guardar(Usuario usuario) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            // ID tipo STRING (OBLIGATORIO para Firebase)
            String id = UUID.randomUUID().toString();
            usuario.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(usuario);

            return usuario;

        } catch (Exception e) {
            throw new RuntimeException("Error al guardar usuario", e);
        }
    }

    //  ACTUALIZAR
    public Usuario actualizar(String id, Usuario usuario) {
        try {
            Firestore db = FirestoreClient.getFirestore();

            usuario.setId(id);

            db.collection(COLLECTION)
                    .document(id)
                    .set(usuario);

            return usuario;

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar usuario", e);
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
            throw new RuntimeException("Error al eliminar usuario", e);
        }
    }
}