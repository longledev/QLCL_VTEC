package com.felix.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.jetty.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.felix.domain.History;
import com.felix.repository.HistoryRepository;
import com.felix.service.HistoryService;
import com.felix.service.UserService;
import com.felix.utils.Utility;

@Service(value = "historyService")
public class HistoryServiceImpl extends AbstractServiceImpl<History> implements HistoryService {

    private final HistoryRepository repository;

    @Autowired
    UserService userService;

    @Autowired
    public HistoryServiceImpl(HistoryRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<History> find(String keyword) {
        Date start = new Date();
        List<History> result = repository.find(keyword);
        Date end = new Date();
        Utility.printTime(start, end);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<History> find(String code, String name) {
        Map<String, Object> params = new HashMap<>();
        String START = "";
        String MATCH = " MATCH (n:History)";
        String WHERE = " WHERE n.deleted = false";
        if (code != null && !code.trim().isEmpty()) {
            code = ".*" + code.trim() + ".*";
            params.put("code", code);
            WHERE += " AND LOWER(n.code) =~ LOWER({code})";
        }
        if (name != null && !name.trim().isEmpty()) {
            name = ".*" + name.trim() + ".*";
            params.put("name", name);
            WHERE += " AND LOWER(n.name) =~ LOWER({name})";
        }

        String RETURN = " RETURN n";
        String ORDER_BY = "";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        System.out.println(squery);
        return repository.query(squery, params).as(List.class);
    }

    @Override
    public List<History> findByConsumerCode(String userCode) {
        return repository.findByConsumerCode(userCode);
    }

    @Override
    public List<History> findByConsumerId(Long id) {
        return repository.findByConsumerId(id);
    }

    @Override
    public History findByCode(String code) {
        return repository.findByCode(code);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Map<String, Object>> find(String searchConsumerCode, String searchConsumerName, String searchPhone, String searchCode, String searchName,
            Date from, Date to, Date birthDay, Integer gender, Integer caredNo, int first, int pageSize) {
        Date start = new Date();
        Map<String, Object> params = new HashMap<>();
        params.put("begin", first);
        params.put("maxSize", pageSize);
        String START = "MATCH (n:History)-[:HISTORY_CONSUMER]->c";
        String MATCH = " ";
        String WHERE = " WHERE c.deleted = false";
        String WITH = "";
        if (StringUtil.isNotBlank(searchConsumerCode)) {
            params.put("searchConsumerCode", "(?i).*" + searchConsumerCode.trim() + ".*");
            WHERE += " AND c.code =~ {searchConsumerCode}";
        }
        if (StringUtil.isNotBlank(searchConsumerName)) {
            params.put("searchConsumerName", "(?i).*" + searchConsumerName.trim() + ".*");
            WHERE += " AND c.name =~ {searchConsumerName}";
        }
        if (StringUtil.isNotBlank(searchPhone)) {
            params.put("searchPhone", "(?i).*" + searchPhone.trim() + ".*");
            WHERE += " AND c.phone =~ {searchPhone}";
        }
        if (birthDay != null) {
            params.put("bfrom", Utility.getStartOfDay(birthDay).getTime());
            params.put("bto", Utility.getEndOfDay(birthDay).getTime());
            WHERE += " AND c.birthday >= {bfrom} AND c.birthday <= {bto}";
        }
        if (gender != null && gender != -1) {
            params.put("gender", gender);
            WHERE += " AND c.gender = {gender}";
        }
        if (StringUtil.isNotBlank(searchCode)) {
            params.put("code", "(?i).*" + searchCode.trim() + ".*");
            WHERE += " AND n.code =~ {code}";
        }
        if (StringUtil.isNotBlank(searchName)) {
            params.put("name", "(?i).*" + searchName.trim() + ".*");
            WHERE += " AND n.name =~ {name}";
        }
        if (caredNo != null && caredNo != -1) {
            params.put("caredNo", caredNo);
            WHERE += " AND n.caredNo = {caredNo}";
        }
        if (from != null) {
            params.put("fromDate", Utility.getStartOfDay(from).getTime());
            WHERE += " AND n.purchaseDate >= {fromDate}";
        }
        if (to != null) {
            params.put("toDate", Utility.getEndOfDay(to).getTime());
            WHERE += " AND n.purchaseDate <= {toDate}";
        }

        String RETURN = " RETURN ID(n) as id, n.code as code, n.name as name, n.month as month,  n.purchaseDate as purchaseDate, n.caredNo as caredNo, c.name as consumerName, c.gender as gender, c.phone as phone, c.birthday as birthday, c.address as address";
        String ORDER_BY = " ORDER BY purchaseDate desc";
        String SKIP = " SKIP {begin}";
        String LIMIT = " LIMIT {maxSize}";
        String squery = START + MATCH + WHERE + WITH + RETURN + ORDER_BY + SKIP + LIMIT;
        List<Map<String, Object>> result = neo4jTemplate.query(squery, params).to(Map.class).as(List.class);
        Date end = new Date();
        Utility.printEnd("find(String searchConsumerCode,String searchCode, String searchName,Date from, Date to, int first, int pageSize)", start, end);
        return result;
    }

    @Override
    public int count(String searchConsumerCode, String searchConsumerName, String searchPhone, String searchCode, String searchName, Date from, Date to, Date from2,
            Date to2, Date birthDay, Integer gender, Integer caredNo) {
        Date start = new Date();
        Map<String, Object> params = new HashMap<>();
        String START = "MATCH (n:History)-[:HISTORY_CONSUMER]->c";
        String MATCH = " ";
        String WHERE = " WHERE c.deleted = false";
        if (StringUtil.isNotBlank(searchConsumerCode)) {
            params.put("searchConsumerCode", "(?i).*" + searchConsumerCode.trim() + ".*");
            WHERE += " AND c.code =~ {searchConsumerCode}";
        }
        if (StringUtil.isNotBlank(searchConsumerName)) {
            params.put("searchConsumerName", "(?i).*" + searchConsumerName.trim() + ".*");
            WHERE += " AND c.name =~ {searchConsumerName}";
        }
        if (StringUtil.isNotBlank(searchPhone)) {
            params.put("searchPhone", "(?i).*" + searchPhone.trim() + ".*");
            WHERE += " AND c.phone =~ {searchPhone}";
        }
        if (birthDay != null) {
            params.put("bfrom", Utility.getStartOfDay(birthDay).getTime());
            params.put("bto", Utility.getEndOfDay(birthDay).getTime());
            WHERE += " AND c.birthday >= {bfrom} AND c.birthday <= {bto}";
        }
        if (gender != null && gender != -1) {
            params.put("gender", gender);
            WHERE += " AND c.gender = {gender}";
        }
        if (StringUtil.isNotBlank(searchCode)) {
            params.put("code", "(?i).*" + searchCode.trim() + ".*");
            WHERE += " AND n.code =~ {code}";
        }
        if (StringUtil.isNotBlank(searchName)) {
            params.put("name", "(?i).*" + searchName.trim() + ".*");
            WHERE += " AND n.name =~ {name}";
        }
        if (from != null) {
            params.put("fromDate", Utility.getStartOfDay(from).getTime());
            WHERE += " AND n.purchaseDate >= {fromDate}";
        }
        if (to != null) {
            params.put("toDate", Utility.getEndOfDay(to).getTime());
            WHERE += " AND n.purchaseDate <= {toDate}";
        }
        if (caredNo != null && caredNo != -1) {
            params.put("caredNo", caredNo);
            WHERE += " AND n.caredNo = {caredNo}";
        }
        String RETURN = " RETURN count(ID(n))";
        String ORDER_BY = " ";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        Integer result = neo4jTemplate.query(squery, params).to(Integer.class).single();
        Date end = new Date();
        Utility.printEnd("count(String searchConsumerCode, String searchCode,String searchName, Date from, Date to, Date from2,Date to2)", start, end);
        return result;
    }

}
