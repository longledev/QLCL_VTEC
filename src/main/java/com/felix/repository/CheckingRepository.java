package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Checking;

@Lazy
public interface CheckingRepository extends GraphRepository<Checking> {

    @Query("MATCH (n:Checking) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Checking> find(String keyword);

    @Query("MATCH (n:Checking) WHERE n.code = {0} RETURN n limit 1")
    Checking findByCode(String code);

    @Query("MATCH (n:Checking) WHERE n.name = {0} RETURN n limit 1")
    Checking findByName(String name);

    @Query("MATCH (n:Checking {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);
}
