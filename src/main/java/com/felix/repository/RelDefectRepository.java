package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.RelDefect;

@Lazy
public interface RelDefectRepository extends GraphRepository<RelDefect> {

    @Query("MATCH (n:RelDefect) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<RelDefect> find(String keyword);

    @Query("MATCH (n:RelDefect) WHERE n.code={0} RETURN n limit 1")
    RelDefect findByCode(String code);

    @Query("MATCH (n:RelDefect)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
