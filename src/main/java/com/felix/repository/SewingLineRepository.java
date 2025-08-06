package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.SewingLine;

@Lazy
public interface SewingLineRepository extends GraphRepository<SewingLine> {

    @Query("MATCH (n:SewingLine) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<SewingLine> find(String keyword);

    @Query("MATCH (n:SewingLine) WHERE n.code={0} RETURN n limit 1")
    SewingLine findByCode(String code);

    @Query("MATCH (n:SewingLine {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);
}
