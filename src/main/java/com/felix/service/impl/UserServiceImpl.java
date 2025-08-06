package com.felix.service.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.RelUserGroup;
import com.felix.domain.User;
import com.felix.repository.UserRepository;
import com.felix.service.UserService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

@Service(value = "userService")
public class UserServiceImpl extends AbstractServiceImpl<User> implements UserService {

    private final UserRepository userRepository;
    
    @Autowired
    public UserServiceImpl(UserRepository repository) {
        super(repository);
        this.userRepository = repository;
    }

    @Override
    public User login(String username, String password) {
        User result = userRepository.login(username, password);

        return result;
    }
    
    @Override
    public User loginUsername(String username) {
        User result = userRepository.loginUsername(username);

        return result;
    }

    @Override
    public User findByCode(String code) {
        return userRepository.findByCode(code);
    }

    @Override
    public User findByPhone(String code) {
        return userRepository.findByPhone(code);
    }

    @Override
    public List<User> findAllNormalUser() {
        return userRepository.findAllNormalUser();
    }

    @Override
    public List<User> findAllSystemUser() {
        return userRepository.findAllSystemUser();

    }

    @Override
    public List<String> findAllSystemUserCode() {
        return userRepository.findAllSystemUserCode();
    }

    @Override
    public List<User> findByGroup(String groupCode) {
        return userRepository.findByGroup(groupCode);
    }

    @Override
    public List<User> find(String keyword) {
        return userRepository.find(keyword);
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<User> find(String username, String name, String email, Integer gender) {
        Map<String, Object> params = new HashMap<>();
        String START = "MATCH (n:User)";
        String MATCH = " ";
        String WHERE = " WHERE  n.system = false";
        if (gender != -1) {
            params.put("gender", gender);
            WHERE += " AND LOWER(n.gender) =~ LOWER({gender})";
        }
        if (username != null && !username.trim().isEmpty()) {
            username = ".*" + username.trim() + ".*";
            params.put("code", username);
            WHERE += " AND LOWER(n.code) =~ LOWER({code})";
        }
        if (name != null && !name.trim().isEmpty()) {
            name = ".*" + name.trim() + ".*";
            params.put("name", name);
            WHERE += " AND LOWER(n.fullName) =~ LOWER({name})";
        }
        if (email != null && !email.trim().isEmpty()) {
            email = ".*" + email.trim() + ".*";
            params.put("email", email);
            WHERE += " AND LOWER(n.email) =~ LOWER({email})";
        }

        String RETURN = " RETURN n";
        String ORDER_BY = "";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        System.out.println(squery);
        return userRepository.query(squery, params).as(List.class);
    }

    @Transactional
    @Override
    public User save(User selected, Iterable<RelUserGroup> selectedGroups) {
//    	 relUserGroupService.save(selectedGroups);
//    	 selected.setGroups(selectedGroups);
        return save(selected);

    }

    @Override
    public List<User> searchByNotificationID(Long notificationId) {
        return userRepository.searchByNotificationID(notificationId);
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public Collection<? extends User> find(String searchUserCode,
            String searchUsername, String searchUserGender,
            String searchUserEmail, String searchUserPhone,
            List<String> userCodes, int first, int pageSize) {
        Map<String, Object> params = new HashMap<>();
        params.put("first", first);
        params.put("pageSize", pageSize);
        String START = "MATCH (n:User)";
        
        String MATCH = " ";
        String WHERE = " WHERE n.deleted = false AND n.system = false";
        if (searchUserCode != null && !searchUserCode.trim().isEmpty()) {
            START = " AND n.node = {0}";
        }
        if (StringUtils.isNotBlank(searchUserGender)) {
            params.put("gender", searchUserGender);
            WHERE += " AND n.gender = {gender}";
        }
        if (StringUtils.isNotBlank(searchUsername)) {
            searchUsername = ".*" + searchUsername.trim() + ".*";
            params.put("name", searchUsername);
            WHERE += " AND LOWER(n.fullName!) =~ LOWER({name})";
        }
        if (StringUtils.isNotBlank(searchUserEmail)) {
            searchUserEmail = ".*" + searchUserEmail.trim() + ".*";
            params.put("email", searchUserEmail);
            WHERE += " AND LOWER(n.email) =~ LOWER({email})";
        }
        if (StringUtils.isNotBlank(searchUserPhone)) {
            searchUserPhone = ".*" + searchUserPhone.trim() + ".*";
            params.put("phone", searchUserPhone);
            WHERE += " AND LOWER(n.phone) =~ LOWER({phone})";
        }
        if (CollectionUtils.isNotEmpty(userCodes)) {
            params.put("userCodes", userCodes);
            WHERE += " AND NOT(n.code IN {userCodes})";
        }

        String RETURN = " RETURN n";
        String ORDER_BY = " ORDER BY n.fullName!";
        String SKIP = " SKIP {first}";
        String LIMIT = " LIMIT {pageSize}";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        System.out.println(squery);
        return userRepository.query(squery, params).as(Collection.class);

    }

    @Override
    public int count(String searchUserCode, String searchUsername,
            String searchUserGender, String searchUserEmail,
            String searchUserPhone, List<String> userCodes) {
        Map<String, Object> params = new HashMap<>();
        String START = "START n=node:__types__(className='com.felix.domain.User')";
        if (searchUserCode != null && !searchUserCode.trim().isEmpty()) {
            START = "START n=node:UserCode(code={0})";
        }
        String MATCH = " ";
        String WHERE = " WHERE n.deleted = false AND n.system! = false";
        if (StringUtils.isNotBlank(searchUserGender)) {
            params.put("gender", searchUserGender);
            WHERE += " AND n.gender! = {gender}";
        }
        if (StringUtils.isNotBlank(searchUsername)) {
            searchUsername = ".*" + searchUsername.trim() + ".*";
            params.put("name", searchUsername);
            WHERE += " AND LOWER(n.fullName!) =~ LOWER({name})";
        }
        if (StringUtils.isNotBlank(searchUserEmail)) {
            searchUserEmail = ".*" + searchUserEmail.trim() + ".*";
            params.put("email", searchUserEmail);
            WHERE += " AND LOWER(n.email!) =~ LOWER({email})";
        }
        if (StringUtils.isNotBlank(searchUserPhone)) {
            searchUserPhone = ".*" + searchUserPhone.trim() + ".*";
            params.put("phone", searchUserPhone);
            WHERE += " AND LOWER(n.phone!) =~ LOWER({phone})";
        }
        if (CollectionUtils.isNotEmpty(userCodes)) {
            params.put("userCodes", userCodes);
            WHERE += " AND NOT(n.code IN {userCodes})";
        }

        String RETURN = " RETURN count(n)";
        String ORDER_BY = "";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        return neo4jTemplate.query(squery, params).to(Integer.class).single();

    }

    @SuppressWarnings("unchecked")
    @Override
    public Collection<? extends User> find(String keywork, List<String> userCodes, int first, int pageSize) {
        Map<String, Object> params = new HashMap<>();
        params.put("first", first);
        params.put("pageSize", pageSize);
        String START = "START n=node:__types__(className='com.felix.domain.User')";
        String MATCH = " ";
        String WHERE = " WHERE n.deleted = false AND n.system = false";
        if (StringUtils.isNotBlank(keywork)) {
            keywork = ".*" + keywork.trim() + ".*";
            params.put("keywork", keywork);
            WHERE += " AND (LOWER(n.fullName!) =~ LOWER({keywork}) OR LOWER(n.gender!) =~ LOWER({keywork}) OR LOWER(n.code) =~ LOWER({keywork}) OR LOWER(n.email!) =~ LOWER({keywork}) OR LOWER(n.phone!) =~ LOWER({keywork}))";
        }
        if (CollectionUtils.isNotEmpty(userCodes)) {
            params.put("userCodes", userCodes);
            WHERE += " AND NOT(n.code IN {userCodes})";
        }

        String RETURN = " RETURN n";
        String ORDER_BY = " ORDER BY n.fullName!";
        String SKIP = " SKIP {first}";
        String LIMIT = " LIMIT {pageSize}";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        System.out.println(squery);
        return userRepository.query(squery, params).as(List.class);

    }

    @Override
    public int count(String keywork, List<String> userCodes) {
        Map<String, Object> params = new HashMap<>();
        String START = "START n=node:__types__(className='com.felix.domain.User')";
        String MATCH = " ";
        String WHERE = " WHERE n.deleted = false AND n.system = false";
        if (StringUtils.isNotBlank(keywork)) {
            keywork = ".*" + keywork.trim() + ".*";
            params.put("keywork", keywork);
            WHERE += " AND (LOWER(n.fullName!) =~ LOWER({keywork}) OR LOWER(n.gender!) =~ LOWER({keywork}) OR LOWER(n.code) =~ LOWER({keywork}) OR LOWER(n.email!) =~ LOWER({keywork}) OR LOWER(n.phone!) =~ LOWER({keywork}))";
        }
        if (CollectionUtils.isNotEmpty(userCodes)) {
            params.put("userCodes", userCodes);
            WHERE += " AND NOT(n.code IN {userCodes})";
        }
        String RETURN = " RETURN count(n)";
        String ORDER_BY = "";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        return neo4jTemplate.query(squery, params).to(Integer.class).single();

    }
    
    @Transactional
    @Override
    @SuppressWarnings("unchecked")
    public List<User> findByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        String query = "MATCH (c:User) WHERE id(c) IN {ids} RETURN c";
        Map<String, Object> params = new HashMap<>();
        params.put("ids", new ArrayList<>(ids));

        return userRepository.query(query, params).as(List.class);
    }

}
