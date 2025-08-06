package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.Function;


@Lazy
public interface FunctionRepository extends GraphRepository<Function> {
    @Query("MATCH (n:Function) WHERE n.deleted = false AND n.warranty = {0} RETURN n")
    List<Function> findByWarranty(boolean warranty);
    @Query("MATCH (n:Function) WHERE n.code = {0} RETURN n LIMIT 1")
    Function findByCode(String code);
}
