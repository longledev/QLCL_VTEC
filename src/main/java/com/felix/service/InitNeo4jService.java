package com.felix.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Function;
import com.felix.domain.Group;
import com.felix.domain.Supplier;
import com.felix.domain.User;
import com.felix.repository.FunctionRepository;
import com.felix.repository.GroupRepository;
import com.felix.service.impl.ScheduleService;
import com.felix.utils.Constant;
import com.felix.utils.Utility;
import org.mindrot.jbcrypt.BCrypt;

public class InitNeo4jService {

    @Autowired
    UserService userService;
    @Autowired
    GroupRepository groupRepository;
    @Autowired
    FunctionRepository functionRepository;
    @Autowired
    ScheduleService scheduleService;
    @Autowired
    SupplierService supplierService;

    @Transactional
    public void init() {
        Utility.printStart("InitNeo4jService", "init()", "");
        Date start = new Date();
        if (getDefaultUser() == null) {
            System.out.println("Start Init System......");
            initSystem();
            initSupplier();
        }
        scheduleService.checkConnect();
        Date end = new Date();
        Utility.printEnd("init()", start, end);
    }

    public void initSupplier() {
        Supplier sup = new Supplier();
        sup.setCode(Constant.SUPPLIER_CODE);
        sup.setName("Việt Tiến");
        supplierService.save(sup);
    }

    public void initSystem() {
        User admin = initAdmin();
        User root = initRoot();
        initGroup();
        userService.save(admin);
        userService.save(root);
        List<Function> funcs = initFunctions();
        if (funcs.size() > functionRepository.count()) {
            for (Function func : funcs) {
                if (functionRepository.findByCode(func.getCode()) == null) {
                    functionRepository.save(func);
                    System.out.println("Add new function: " + func.getName());
                }
            }
        }
    }

    private List<Function> initFunctions() {
        List<Function> funcs = new ArrayList<>();
        Function f1 = new Function(Constant.FUNC_USER, "Người dùng");
        Function f2 = new Function(Constant.FUNC_GROUP, "Nhóm người dùng");
        Function f3 = new Function(Constant.FUNC_GROUP_CONFIG, "Phân quyền");

        funcs.add(f1);
        funcs.add(f2);
        funcs.add(f3);

        return funcs;
    }

    public User initAdmin() {
        User user = new User();
        user.setCode("admin_vtec");
        user.setSystem(true);
        user.setType(0);
        user.setEmail("vtec@gmail.com");
        user.setFullName("Admin VTEC");
        user.setPassword(BCrypt.hashpw("vtec@123", BCrypt.gensalt()));
        user.setSystem(true);
        return userService.save(user);
    }

    public User initRoot() {
        User user = new User();
        user.setCode("root");
        user.setSystem(true);
        user.setEmail("vtec@gmail.com");
        user.setSystem(true);
        user.setFullName("Root");
        user.setPassword(BCrypt.hashpw("rootroot@123456", BCrypt.gensalt()));
        return userService.save(user);
    }

    public Group initGroup() {
        Group group = new Group();
        group.setCode("admin");
        group.setName("Administrator");
        return groupRepository.save(group);
    }

    public User getDefaultUser() {
        User user = null;
        try {
            user = userService.findByCode("admin_vtec");
        } catch (Exception e) {
        }
        return user;
    }

}
