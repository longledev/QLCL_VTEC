package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Job;

@Lazy
public interface JobRepository extends GraphRepository<Job> {

    @Query("MATCH (n:Job) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Job> find(String keyword);

    @Query("MATCH (n:Job) WHERE n.code={0} RETURN n limit 1")
    Job findByCode(String code);

    @Query("MATCH (n:Job {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);

    @Query("MATCH (n:Job {code: {0}}) OPTIONAL MATCH (n)-[r]->() DELETE r, n")
    void deleteOutgoing(String code);

    @Query("MATCH (n:Job {code: {0}}) DETACH DELETE n")
    void deleteDetach(String code);

    @Query("MATCH (n:Job) WHERE n.code IN {0} OPTIONAL MATCH (n)-[r]->() DELETE r, n")
    void deleteMultiOutgoing(List<String> codes);
    
    @Query("MATCH (n:Job {code: {0}}) WHERE n.code IN {0} DETACH DELETE n")
    void deleteMultiDetach(List<String> codes);
}
