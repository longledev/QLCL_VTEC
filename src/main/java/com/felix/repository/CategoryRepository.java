package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Category;
import java.util.Map;

@Lazy
public interface CategoryRepository extends GraphRepository<Category> {

    @Query("MATCH (n:Category) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Category> find(String keyword);

    @Query("MATCH (n:Category) WHERE n.code = {0} RETURN n limit 1")
    Category findByCode(String code);

    @Query("MATCH (n:Category) WHERE n.name = {0} RETURN n limit 1")
    Category findByName(String name);

    @Query("MATCH (n:Category {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);

    @Query("MATCH (c:Category) WHERE toLower(c.nameUnsigned) CONTAINS toLower({0}) OR toLower(c.code) STARTS WITH toLower({0}) "
            + "RETURN id(c) AS id, c.code AS code, c.name AS name ORDER BY c.name LIMIT 10")
    List<Map<String, Object>> autocompleteCategory(String keyword);
}
