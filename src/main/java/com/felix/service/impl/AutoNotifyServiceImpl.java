package com.felix.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.felix.domain.AutoNotify;
import com.felix.repository.AutoNotifyRepository;
import com.felix.service.AutoNotifyService;



@Service(value = "autoNotifyService")
public class AutoNotifyServiceImpl extends AbstractServiceImpl<AutoNotify> implements AutoNotifyService {

//	private static Logger logger = Logger.getLogger(ServiceServiceImpl.class);
	private final AutoNotifyRepository repository;
	
	@Autowired
	public AutoNotifyServiceImpl(AutoNotifyRepository repository) {
		super(repository);
		this.repository = repository;
	}
		

	public List<AutoNotify> findAllByConsumer(Long consumerId) {
		return repository.findAllByConsumer(consumerId);
	}
	public List<AutoNotify> findForSchedule(Long from, Long to) {
		return repository.findForSchedule(from, to);				
	}
	/*
	@SuppressWarnings("unchecked")
	@Override
	public List<HashMap<String, Object>> find(String searchCode, String searchName,
			Date from, Date to, int first, int pageSize) {
		Date start = new Date();
		Map<String,Object> params = new HashMap<String, Object>();
		params.put("begin", first);
		params.put("maxSize", pageSize);
 		String START = "MATCH (n:Feedback)-[:FEEDBACK_CONSUMER]->c";
 		String MATCH = " ";       
       String WHERE = " WHERE c.deleted = false";
       String WITH = "";
       
       if(StringUtil.isNotBlank(searchCode)){
    	   params.put("code", "(?i).*"+searchCode.trim()+".*");
    	   WHERE += " AND c.code =~ {code}";
       }
//       if(StringUtil.isNotBlank(searchTermCode)){
//    	   params.put("term", "(?i).*"+searchTermCode.trim()+".*");
//    	   WHERE += " AND n.dterm =~ {term}";
//       }
       if(StringUtil.isNotBlank(searchName)){
    	   params.put("name", "(?i).*"+searchName.trim()+".*");
    	   WHERE += " AND c.name =~ {name}";
       }
       
//	   WITH += " WITH n OPTIONAL MATCH n<-[:REL_TIMETABLE_COURSE]-t WHERE t.deleted = false";
	   if(from != null){
           params.put("fromDate", Utility.getStartOfDay(from).getTime());
           WHERE += " AND n.caredDate >= {fromDate}";
	   }
	   if(to != null){
           params.put("toDate", Utility.getEndOfDay(to).getTime());
           WHERE += " AND n.caredDate <= {toDate}";
	   }
       String RETURN = " RETURN ID(n) as id, c.code as code, c.name as name,  n.caredDate as caredDate,c.gender as gender, c.phone as phone, c.birthday as birthday, c.address as address, n.title as title, n.careType as careType, n.serviceRating as srating, n.productionRating as prating, n.feedback as feedback";
       String ORDER_BY = " ";
       String SKIP = " SKIP {begin}";
       String LIMIT = " LIMIT {maxSize}";
       String squery = START + MATCH + WHERE +WITH+ RETURN + ORDER_BY + SKIP + LIMIT;
       List<HashMap<String, Object>> result = neo4jTemplate.query(squery, params).to(Map.class).as(List.class);
       Date end = new Date();
       Utility.printEnd("find(String searchCode, String searchName,Date from, Date to, int first, int pageSize)", start, end);
		return result;
	}
	@Override
	public int count(String searchCode,String searchName, Date from, Date to, Date from2,
			Date to2) {
		Date start = new Date();
		Map<String,Object> params = new HashMap<String, Object>();
 		String START = "MATCH (n:Feedback)-[:FEEDBACK_CONSUMER]->c";
 		String MATCH = " ";       
       String WHERE = " WHERE c.deleted = false";
       
       if(StringUtil.isNotBlank(searchCode)){
    	   params.put("code", "(?i).*"+searchCode.trim()+".*");
    	   WHERE += " AND c.code =~ {code}";
       }
//       if(StringUtil.isNotBlank(searchTermCode)){
//    	   params.put("term", "(?i).*"+searchTermCode.trim()+".*");
//    	   WHERE += " AND n.dterm =~ {term}";
//       }
       if(StringUtil.isNotBlank(searchName)){
    	   params.put("name", "(?i).*"+searchName.trim()+".*");
    	   WHERE += " AND c.name =~ {name}";
       }
       if(from != null){
           params.put("fromDate", Utility.getStartOfDay(from).getTime());
           WHERE += " AND n.caredDate >= {fromDate}";
	   }
	   if(to != null){
           params.put("toDate", Utility.getEndOfDay(to).getTime());
           WHERE += " AND n.caredDate <= {toDate}";
	   }
       String RETURN = " RETURN count(ID(n))";
       String ORDER_BY = " ";
       String SKIP = "";
       String LIMIT = "";
       String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
       Integer result = neo4jTemplate.query(squery, params).to(Integer.class).single();
       Date end = new Date();
       Utility.printEnd("count(String searchCode,String searchName, Date from, Date to, Date from2,Date to2)", start, end);
       return result;
	}
	*/
}
