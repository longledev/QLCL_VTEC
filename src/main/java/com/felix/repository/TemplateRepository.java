package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Template;

@Lazy
public interface TemplateRepository extends GraphRepository<Template> {

    @Query("MATCH (n:Template) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Template> find(String keyword);

    @Query("MATCH (n:Template) WHERE  n.code={0} RETURN n limit 1")
    Template findByCode(String code);

    @Query("MATCH (n:Template)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
