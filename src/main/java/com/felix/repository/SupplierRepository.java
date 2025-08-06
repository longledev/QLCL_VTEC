package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Supplier;

@Lazy
public interface SupplierRepository extends GraphRepository<Supplier> {

    @Query("MATCH (n:Supplier) WHERE  "
            + "(LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name!) =~ LOWER({0})"
            + " ) RETURN n")
    List<Supplier> find(String keyword);

    @Query("MATCH (n:Supplier) WHERE n.code={0} RETURN n limit 1")
    Supplier findByCode(String supplierCode);

}
