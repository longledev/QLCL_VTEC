package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Materials;

@Lazy
public interface MaterialsRepository extends GraphRepository<Materials> {

    @Query("MATCH (n:Materials) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Materials> find(String keyword);

    @Query("MATCH (n:Materials) WHERE n.code={0} RETURN n limit 1")
    Materials findByCode(String code);

    @Query("MATCH (n:Materials)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
}
