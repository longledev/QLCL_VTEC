package com.felix.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections.IteratorUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.RelUserGroup;
import com.felix.domain.Group;
import com.felix.domain.User;
import com.felix.repository.GroupRepository;
import com.felix.repository.RelUserGroupRepository;
import com.felix.service.GroupService;
import com.felix.service.UserService;
import com.felix.utils.Utility;

@Service(value = "groupService")
public class GroupServiceImpl extends AbstractServiceImpl<Group> implements GroupService {

    private final GroupRepository repository;
    
    @Autowired
    UserService userService;
    @Autowired
    RelUserGroupRepository relUserGroupRepository;

    @Autowired
    public GroupServiceImpl(GroupRepository repository) {
        super(repository);
        this.repository = repository;
    }

    public List<Group> find(String keyword) {
        Date start = new Date();
        List<Group> result = repository.find(keyword);
        Date end = new Date();
        Utility.printTime(start, end);
        return result;
    }

    @SuppressWarnings("unchecked")
    public List<Group> find(String code, String name) {
        Map<String, Object> params = new HashMap<String, Object>();
        String START = "START n=node:__types__(className='SeedGroup')";
        String MATCH = " ";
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

    @SuppressWarnings("unchecked")
    @Transactional
    public Group saveGroupAndUpdateUser(Group selected) {
        List<User> users = userService.findByGroup(selected.getCode());
        List<RelUserGroup> delRels = new ArrayList<RelUserGroup>();
        for (User user : users) {
            boolean check = false;
            List<RelUserGroup> groups = IteratorUtils.toList(user.getGroups().iterator());
            if (groups.size() > 1) {
                for (RelUserGroup rel : groups) {
                    if (!rel.getGroup().getCode().equals(selected.getCode())) {
                        check = true;
                        break;
                    }
                }
            }
            if (check) {
                for (RelUserGroup relUserGroup : groups) {
                    if (relUserGroup.getGroup().getCode().equals(selected.getCode())) {
                        delRels.add(relUserGroup);
                    }
                }
            }

        }
        relUserGroupRepository.delete(delRels);
        this.save(selected);
        return selected;
    }

    public List<Group> findByUserCode(String userCode) {
        return repository.findByUserCode(userCode);
    }

}
