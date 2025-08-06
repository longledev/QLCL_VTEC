package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.ProductCode;

@Lazy
public interface ProductCodeRepository extends GraphRepository<ProductCode> {

    @Query("MATCH (n:ProductCode) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<ProductCode> find(String keyword);
    
    @Query("MATCH (n:ProductCode) WHERE n.code={0} RETURN n limit 1")
    ProductCode findByCode(String code);

    @Query("MATCH (n:ProductCode {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);
}
