package com.felix.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.felix.domain.Setting;
import com.felix.repository.SettingRepository;
import com.felix.service.SettingService;
import com.felix.utils.Utility;

@Service(value = "settingService")
public class SettingServiceImpl extends AbstractServiceImpl<Setting> implements SettingService {

    private final SettingRepository repository;

    @Autowired
    public SettingServiceImpl(SettingRepository repository) {
        super(repository);
        this.repository = repository;
    }

    public List<Setting> find(String keyword) {
        Date start = new Date();
        List<Setting> result = repository.find(keyword);
        Date end = new Date();
        Utility.printTime(start, end);
        return result;
    }

    public Setting findByCode(String code) {
        return repository.findByCode(code);
    }

}
