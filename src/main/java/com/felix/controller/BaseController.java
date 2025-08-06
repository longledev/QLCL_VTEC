package com.felix.controller;

import java.io.Serializable;

import com.felix.service.AutoNotifyService;
import com.felix.service.CategoryService;
import com.felix.service.CheckingService;
import com.felix.service.CustomerService;
import com.felix.service.DefectCatalogService;
import com.felix.service.FactoryService;
import com.felix.service.GroupService;
import com.felix.service.HistoryService;
import com.felix.service.JobDetailService;
import com.felix.service.JobService;
import com.felix.service.MaterialsService;
import com.felix.service.ProductCodeService;
import com.felix.service.RelCheckingService;
import com.felix.service.RelDefectService;
import com.felix.service.RelTemplateService;
import com.felix.service.SettingService;
import com.felix.service.SewingLineService;
import com.felix.service.SupplierService;
import com.felix.service.TemplateService;
import com.felix.service.UserService;
import com.felix.service.ZoneService;
import com.felix.service.impl.MailService;
import com.felix.service.impl.ScheduleService;
import com.felix.web.config.AppConfig;
import com.felix.web.utils.SpringJSFUtil;

public abstract class BaseController implements Serializable {

    public <T> T getService(String name) {
        return SpringJSFUtil.getBean(name);
    }

    protected UserService getUserService() {
        return SpringJSFUtil.getBean("userService");
    }

    protected UserSessionController getSession() {
        return SpringJSFUtil.getBean("userSession");
    }

    protected GroupService getGroupService() {
        return SpringJSFUtil.getBean("groupService");
    }

    protected SettingService getSettingService() {
        return SpringJSFUtil.getBean("settingService");
    }

    protected AppConfig getAppConfig() {
        return SpringJSFUtil.getBean("appConfig");
    }

    protected MailService getMailService() {
        return SpringJSFUtil.getBean("mailService");
    }

    protected HistoryService getHistoryService() {
        return SpringJSFUtil.getBean("historyService");
    }

    protected AutoNotifyService getAutoNotifyService() {
        return SpringJSFUtil.getBean("autoNotifyService");
    }

    protected ScheduleService getScheduleService() {
        return SpringJSFUtil.getBean("scheduleService");
    }

    protected CategoryService getCategoryService() {
        return SpringJSFUtil.getBean("categoryService");
    }
    
    protected CustomerService getCustomerService() {
        return SpringJSFUtil.getBean("customerService");
    }

    protected CheckingService getCheckingService() {
        return SpringJSFUtil.getBean("checkingService");
    }
    
    protected DefectCatalogService getDefectCatalogService() {
        return SpringJSFUtil.getBean("defectCatalogService");
    }

    protected FactoryService getFactoryService() {
        return SpringJSFUtil.getBean("factoryService");
    }

    protected JobService getJobService() {
        return SpringJSFUtil.getBean("jobService");
    }

    protected JobDetailService getJobDetailService() {
        return SpringJSFUtil.getBean("jobDetailService");
    }

    protected MaterialsService getMaterialsService() {
        return SpringJSFUtil.getBean("materialsService");
    }

    protected ProductCodeService getProductCodeService() {
        return SpringJSFUtil.getBean("productCodeService");
    }

    protected RelCheckingService getRelCheckingService() {
        return SpringJSFUtil.getBean("relCheckingService");
    }

    protected RelDefectService getRelDefectService() {
        return SpringJSFUtil.getBean("relDefectService");
    }
    
    protected RelTemplateService getRelTemplateService() {
        return SpringJSFUtil.getBean("relTemplateService");
    }

    protected SewingLineService getSewingLineService() {
        return SpringJSFUtil.getBean("sewingLineService");
    }

    protected TemplateService getTemplateService() {
        return SpringJSFUtil.getBean("templateService");
    }

    protected ZoneService getZoneService() {
        return SpringJSFUtil.getBean("zoneService");
    }
    
    protected SupplierService getSupplierService() {
        return SpringJSFUtil.getBean("supplierService");
    }
}
