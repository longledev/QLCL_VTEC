package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.Group;

@Lazy
public interface GroupRepository extends GraphRepository<Group> {

    @Query("MATCH (n:Group) WHERE  "
            + "(LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name!) =~ LOWER({0})"
            + " ) RETURN n")
    List<Group> find(String keyword);

    @Query("MATCH (n:User), n-[:REL_USER_GROUP]->g WHERE n.code = {0} AND  n.system = true RETURN DISTINCT g")
    List<Group> findByUserCode(String userCode);

}
