package com.felix.repository;

import java.util.List;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import com.felix.domain.Customer;
import java.util.Map;

@Lazy
public interface CustomerRepository extends GraphRepository<Customer> {

    @Query("MATCH (n:Customer) WHERE (LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name) =~ LOWER({0})) RETURN n")
    List<Customer> find(String keyword);

    @Query("MATCH (n:Customer) WHERE n.code = {0} RETURN n limit 1")
    Customer findByCode(String code);

    @Query("MATCH (n:Customer) WHERE n.name = {0} RETURN n limit 1")
    Customer findByName(String name);

    @Query("MATCH (n:Customer {code: {0}}) OPTIONAL MATCH (n)<-[r]-() RETURN coalesce(COUNT(r), 0) > 0")
    Boolean checkUsed(String code);

    @Query("MATCH (c:Customer) WHERE toLower(c.nameUnsigned) CONTAINS toLower({0}) OR toLower(c.code) STARTS WITH toLower({0}) "
            + "RETURN id(c) AS id, c.code AS code, c.name AS name ORDER BY c.name LIMIT 10")
    List<Map<String, Object>> autocompleteCustomer(String keyword);
}
