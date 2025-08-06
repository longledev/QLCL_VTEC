package com.felix.service;

import java.util.List;
import java.util.Map;
import org.springframework.data.neo4j.conversion.Result;

public interface GenericService<T> {

    public T saveObject(T entity);
    
    public T save(T entity);
    
    public Iterable<T> save(Iterable<T> entitys);
    
    public void remove(T entity);
    
    public void removeMultiple(Iterable<T> list);

    public void delete(Long id);

    public void delete(T entity);

    public void deleteMultiple(Iterable<T> list);
    
    public void deleteAll();

    public T findOne(Long id);

    public List<T> findAllByIds(Iterable<Long> mos);

    public T findByPropertyValue(String property, Object value);

    public List<T> findAllByPropertyValue(String property, Object value);
    
    public T findBySchemaPropertyValue(String property, Object value);
    
    public List<T> findAllBySchemaPropertyValue(String property, Object value);

    public List<T> findAll();
    
    public boolean exists(Long id);

    public long count();
    
    public <H> H fetch(H value);
    
    public Result<Map<String,Object>> query(String statement, Map<String,Object> params);
}
