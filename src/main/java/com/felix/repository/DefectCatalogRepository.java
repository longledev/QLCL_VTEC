package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.DefectCatalog;

@Lazy
public interface DefectCatalogRepository extends GraphRepository<DefectCatalog> {

    @Query("MATCH (n:DefectCatalog) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<DefectCatalog> find(String keyword);

    @Query("MATCH (n:DefectCatalog) WHERE n.code={0} RETURN n limit 1")
    DefectCatalog findByCode(String code);

    @Query("MATCH (n:DefectCatalog)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
