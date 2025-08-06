package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.RelChecking;

@Lazy
public interface RelCheckingRepository extends GraphRepository<RelChecking> {

    @Query("MATCH (n:RelChecking) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<RelChecking> find(String keyword);

    @Query("MATCH (n:RelChecking) WHERE n.code={0} RETURN n limit 1")
    RelChecking findByCode(String code);

    @Query("MATCH (n:RelChecking)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
