package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Factory;

@Lazy
public interface FactoryRepository extends GraphRepository<Factory> {

    @Query("MATCH (n:Factory) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Factory> find(String keyword);

    @Query("MATCH (n:Factory) WHERE n.code={0} RETURN n limit 1")
    Factory findByCode(String code);

    @Query("MATCH (n:Factory {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);
}
