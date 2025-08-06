package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.RelTemplate;

@Lazy
public interface RelTemplateRepository extends GraphRepository<RelTemplate> {

    @Query("MATCH (n:RelTemplate) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<RelTemplate> find(String keyword);

    @Query("MATCH (n:RelTemplate) WHERE n.code={0} RETURN n limit 1")
    RelTemplate findByCode(String code);

    @Query("MATCH (n:RelTemplate)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
