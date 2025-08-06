package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Zone;

@Lazy
public interface ZoneRepository extends GraphRepository<Zone> {

    @Query("MATCH (n:Zone) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Zone> find(String keyword);

    @Query("MATCH (n:Zone) WHERE n.code = {0} RETURN n limit 1")
    Zone findByCode(String code);
    
    @Query("MATCH (n:Zone) WHERE n.name = {0} RETURN n limit 1")
    Zone findByName(String name);

    @Query("MATCH (n:Zone {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);
}
