package com.felix.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.felix.domain.History;

public interface HistoryService extends GenericService<History> {

    public List<History> find(String keyword);

    public List<History> find(String code, String name);

    public List<History> findByConsumerCode(String userCode);

    public List<History> findByConsumerId(Long id);

    public History findByCode(String code);

    public int count(String searchConsumerCode, String searchConsumerName, String searchPhone, String searchCode, String searchName, Date from, Date to, Date from2,
            Date to2, Date birthDay, Integer gender, Integer caredNo);

    public List<Map<String, Object>> find(String searchConsumerCode, String searchConsumerName, String searchPhone, String searchCode, String searchName,
            Date from, Date to, Date birthDay, Integer gender, Integer caredNo, int first, int pageSize);
}
