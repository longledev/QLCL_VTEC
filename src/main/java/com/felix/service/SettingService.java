package com.felix.service;

import java.util.List;
import com.felix.domain.Setting;

public interface SettingService extends GenericService<Setting> {

    public List<Setting> find(String keyword);

    public Setting findByCode(String userCode);

}
