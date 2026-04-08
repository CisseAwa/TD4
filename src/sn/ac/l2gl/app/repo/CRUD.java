package sn.ac.l2gl.app.repo;

import sn.ac.l2gl.app.model.Identifiable;

import java.util.List;
import java.util.Optional;

public interface CRUD<T extends Identifiable> {
    void create(T item);
    Optional<T> readOpt(Long id);
    void update(T item);
    void delete(Long id);
    List<T> findAll();
}
