package sn.ac.l2gl.app.repo;

import sn.ac.l2gl.app.model.Identifiable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryCrud<T extends Identifiable> implements CRUD<T> {
    private final Map<Long, T> storage= new HashMap<>();

    @Override
    public void create(T item) {
        storage.put(item.getId(), item);
    }

    @Override
    public Optional<T> readOpt(Long id) {
        return Optional.ofNullable(storage.get(id));

    }

    @Override
    public void update(T item) {
        if(storage.containsKey(item.getId())){
            storage.put(item.getId(), item);
        }else{
            throw new IllegalArgumentException("L'entité n'existe pas");
        }
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }

    @Override
    public List<T> findAll() {
        return (List<T>) storage.values();
    }
}
