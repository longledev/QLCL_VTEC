package com.felix.service.impl;

import java.util.List;
import org.apache.commons.collections.IteratorUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.conversion.Result;
import org.springframework.data.neo4j.repository.GraphRepository;
import org.springframework.data.neo4j.support.Neo4jTemplate;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.AbstractEntity;
import com.felix.service.GenericService;
import java.util.Date;
import java.util.Map;

public abstract class AbstractServiceImpl<T extends AbstractEntity> implements GenericService<T> {

    private final GraphRepository<T> repository;
    @Autowired
    protected Neo4jTemplate neo4jTemplate;

    public AbstractServiceImpl(GraphRepository repository) {
        this.repository = repository;
    }

    @Transactional
    @Override
    public T saveObject(T entity) {
        return repository.save(entity);
    }

    @Transactional
    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            if (entity.getCreatedDate() == null) {
                entity.setCreatedDate(new Date());
            }
        } else {
            entity.setLastModified(new Date());
        }
        return repository.save(entity);
    }

    @Transactional
    @Override
    public Iterable<T> save(Iterable<T> entities) {
        return repository.save(entities);
    }

    @Transactional
    @Override
    public void delete(T entity) {
        repository.delete(entity);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        repository.delete(id);
    }

    @Transactional
    @Override
    public void deleteAll() {
        repository.deleteAll();
    }

    @Transactional
    @Override
    public void deleteMultiple(Iterable<T> list) {
        repository.delete(list);
    }

    @Transactional
    @Override
    public void remove(T entity) {
        entity.setDeleted(Boolean.TRUE);
        entity.setLastModified(new Date());
        repository.save(entity);
    }

    @Transactional
    @Override
    public void removeMultiple(Iterable<T> list) {
        for (T t : list) {
            t.setDeleted(Boolean.TRUE);
            t.setLastModified(new Date());
        }
        repository.save(list);
    }

    @Override
    public T findOne(Long id) {
        return repository.findOne(id);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<T> findAllByIds(Iterable<Long> mos) {
        List<T> list = IteratorUtils.toList(repository.findAll(mos).iterator());
        return list;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T findByPropertyValue(String property, Object value) {
        return repository.findByPropertyValue(property, value);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<T> findAllByPropertyValue(String property, Object value) {
        Result<T> eResult = repository.findAllByPropertyValue(property, value);
        return IteratorUtils.toList(eResult.iterator());
    }

    @Override
    public T findBySchemaPropertyValue(String property, Object value) {
        return repository.findBySchemaPropertyValue(property, value);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<T> findAllBySchemaPropertyValue(String property, Object value) {
        Result<T> eResult = repository.findAllBySchemaPropertyValue(property, value);
        return IteratorUtils.toList(eResult.iterator());
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<T> findAll() {
        Result<T> eResult = repository.findAll();
        return IteratorUtils.toList(eResult.iterator());
    }

    @Override
    public boolean exists(Long id) {
        return repository.exists(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    @Transactional
    @Override
    public <H> H fetch(H value) {
        return neo4jTemplate.fetch(value);
    }

    @Override
    @Transactional
    public Result<Map<String, Object>> query(String statement, Map<String, Object> params) {
        return neo4jTemplate.query(statement, params);
    }
}
