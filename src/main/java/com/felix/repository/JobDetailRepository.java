package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.JobDetail;
import java.util.Set;

@Lazy
public interface JobDetailRepository extends GraphRepository<JobDetail> {

    @Query("MATCH (n:JobDetail) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<JobDetail> find(String keyword);

    @Query("MATCH (n:JobDetail) WHERE n.code={0} RETURN n limit 1")
    JobDetail findByCode(String code);

    @Query("MATCH (n:JobDetail)<-[r]-() WHERE n.code = {0} RETURN COUNT(r) > 0")
    boolean checkUsed(String code);
    
    @Query("MATCH (n:JobDetail) WHERE n.id IN {0} OPTIONAL MATCH (n)-[r]->() DELETE r, n")
    void deleteMultiOutgoing(Set<Long> ids);
}
