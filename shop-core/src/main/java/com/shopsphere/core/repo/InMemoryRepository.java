package com.shopsphere.core.repo;

import com.shopsphere.common.Identifiable;
import com.shopsphere.common.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {

    private final Map<ID, T> store = new HashMap<>();

    @Override
    public T save(T entity) {
    	store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<T> findById(ID id) {
    	return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> findAll() {
    	return new ArrayList<>(store.values());
    }

    @Override
    public void delete(ID id) {
    	 store.remove(id);
    }
}