package com.felix.service;

import java.util.Collection;
import java.util.List;
import com.felix.domain.RelUserGroup;
import com.felix.domain.User;
import java.util.Set;

public interface UserService extends GenericService<User> {

    public User login(String username, String password);
    
    public User loginUsername(String username);

    public User findByCode(String code);

    public User findByPhone(String code);

    public List<User> findByGroup(String groupCode);

    public List<User> findAllNormalUser();

    public List<User> findAllSystemUser();

    public List<String> findAllSystemUserCode();

    public List<User> find(String keyword);

    public List<User> find(String username, String name, String email, Integer groupId);

    public User save(User selected, Iterable<RelUserGroup> selectedGroups);

    public List<User> searchByNotificationID(Long notificationId);

    public Collection<? extends User> find(String searchUserCode,
            String searchUsername, String searchUserGender,
            String searchUserEmail, String searchUserPhone,
            List<String> userCodes, int first, int pageSize);

    public int count(String searchUserCode, String searchUsername,
            String searchUserGender, String searchUserEmail,
            String searchUserPhone, List<String> userCodes);

    public Collection<? extends User> find(String keywork, List<String> userCodes, int first, int pageSize);

    public int count(String keywork, List<String> userCodes);
    
    public List<User> findByIds(Set<Long> ids);

}
