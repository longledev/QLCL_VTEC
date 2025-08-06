package com.felix.controller;

import com.felix.domain.Category;
import com.felix.domain.Checking;
import com.felix.domain.Customer;
import com.felix.domain.Factory;
import java.io.Serializable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.application.FacesMessage;
import com.felix.domain.Job;
import com.felix.domain.JobDetail;
import com.felix.domain.ProductCode;
import com.felix.domain.User;
import com.felix.domain.Zone;
import com.felix.utils.Utility;
import com.felix.web.utils.Util;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.lang.StringUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.primefaces.event.FileUploadEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ViewScoped
@ManagedBean(name = "jobController")
public class JobController extends BaseController implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(JobController.class);

    private transient List<Job> model;
    private transient List<Job> selectedList;
    private transient List<Checking> checkingList;
    private transient List<Checking> selectCheckingList;
    private transient List<Zone> zoneList;
    private transient List<Customer> customerList;
    private transient List<ProductCode> productCodeList;
    private transient List<Factory> factoryList;
    private Map<Long, String> mapCustomers;
    private Map<Long, String> mapProductCodes;
    private Map<Long, String> mapFactories;
    private Map<Long, String> mapUsers;
    private Map<Long, String> mapZones;
    private Job selected;
    private boolean edit;
    private Long customerId;
    private Long productCodeId;
    private Long factoryId;
    private String searchOrderCode;
    private Long searchCustomerId;
    private Long searchProductCodeId;
    private Long searchFactoryId;

    @PostConstruct
    public void init() {
        logger.info("-------------------Begin jobController--------------------");
        loadInit();
        loadJobs();
        logger.info("-------------------End jobController--------------------");
    }

    public void loadInit() {
        try {
            productCodeList = getProductCodeService().find(null, null, null, null, null, -1, -1);
            customerList = getCustomerService().find(null, null, -1, -1);
            factoryList = getFactoryService().find(null, null, -1, -1);
            mapUsers = new HashMap<>();
            mapCustomers = new HashMap<>();
            mapFactories = new HashMap<>();
            mapProductCodes = new HashMap<>();
        } catch (Exception e) {
            logger.error("ERROR LOAD INIT: ", e);
        }
    }

    public void createInstance() {
        selected = new Job();
        customerId = productCodeId = factoryId = null;
    }

    public void createChecking() {

        mapZones = new HashMap<>();
        selectCheckingList = new ArrayList<>();
        zoneList = getZoneService().find(null, null, -1, -1);
        if (zoneList != null) {
            for (Zone z : zoneList) {
                mapZones.put(z.getId(), z.getName());
            }
        }
    }

    public void view(Job item) {
        logger.info("----- Begin view -----");
        selected = item;
        loadCheckings();
        if (selected == null) {
            logger.warn("No job selected.");
            return;
        }

        logger.info("Selected job: {}", selected.getCode());

        ProductCode pc = selected.getProductCode();
        if (pc != null) {
            productCodeId = pc.getId();
            Customer cust = pc.getCustomer();
            if (cust != null) {
                customerId = cust.getId();
            }
        }

        Factory fac = selected.getFactory();
        factoryId = fac != null ? fac.getId() : null;

        if (item.getJobDetail() != null) {
            getJobDetailService().fetch(item.getJobDetail());
            for (JobDetail j : item.getJobDetail()) {
                selectCheckingList.add(j.getChecking());
            }
        }

        edit = true;
        logger.info("----- End view -----");
    }

    public void initNew() {
        resetForm();
        createChecking();
        edit = false;
    }

    public void resetForm() {
        createInstance();
    }

    public void resetSearchForm() {
        searchOrderCode = null;
        searchCustomerId = searchProductCodeId = searchFactoryId = null;
    }

    public void changeCustomer() {
        if (customerId != null) {
            productCodeList = getProductCodeService().find(null, null, null, customerId, null, -1, -1);
        } else {
            productCodeList.clear();
        }
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public void searchAd() {
        logger.info("-------------------Begin search--------------------");
        try {
            model = getJobService().find(searchOrderCode, searchCustomerId, searchProductCodeId, searchFactoryId, -1, -1);
            preloadInfo(model);
        } catch (Exception e) {
            logger.error("ERROR LOAD MODEL: ", e);
        }
        logger.info("-------------------End Search--------------------");
    }

    public void preloadInfo(List<Job> list) {
        try {
            Set<Long> productCodeIds = new HashSet<>();
            Set<Long> customerIds = new HashSet<>();
            Set<Long> factoryIds = new HashSet<>();
            Set<Long> userIds = new HashSet<>();

            for (Job item : list) {
                Customer cust = item.getCustomer();
                if (cust != null) {
                    customerIds.add(cust.getId());
                }

                ProductCode pc = item.getProductCode();
                if (pc != null) {
                    productCodeIds.add(pc.getId());
                }

                Factory fact = item.getFactory();
                if (fact != null) {
                    factoryIds.add(fact.getId());
                }

                User user = item.getUser();
                if (user != null) {
                    userIds.add(user.getId());
                }
            }

            List<ProductCode> productCodes = getProductCodeService().findByIds(productCodeIds);
            for (ProductCode pc : productCodes) {
                mapProductCodes.put(pc.getId(), pc.getCode());
            }

            List<Customer> customers = getCustomerService().findByIds(customerIds);
            for (Customer cus : customers) {
                mapCustomers.put(cus.getId(), cus.getName());
            }
            List<Factory> factories = getFactoryService().findByIds(factoryIds);
            for (Factory fac : factories) {
                mapFactories.put(fac.getId(), fac.getName());
            }

            List<User> users = getUserService().findByIds(userIds);
            for (User u : users) {
                mapUsers.put(u.getId(), u.getCode());
            }

        } catch (Exception e) {
            logger.error("ERROR LOAD INFO: ", e);
        }
    }

    public boolean validateSelected() {
        logger.info("-------------------Begin check validate--------------------");
        if (selected == null) {
            Util.showMessage("Dữ liệu chưa đúng", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (selected.getOrderCode() == null || selected.getOrderCode().trim().isEmpty()) {
            Util.showMessage("Vui lòng nhập tên", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (selected.getQuantity() < 1) {
            Util.showMessage("Vui lòng nhập số lượng phân bổ", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (customerId == null) {
            Util.showMessage("Vui lòng chọn khách hàng", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (productCodeId == null) {
            Util.showMessage("Vui lòng chọn mã hàng", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (factoryId == null) {
            Util.showMessage("Vui lòng chọn đơn vị", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        return true;
    }

    public void addSelected() {
        logger.info("-------------------Begin Add--------------------");
        try {
            if (validateSelected()) {
                selected.setOrderCode(selected.getOrderCode().trim().toUpperCase());
                DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
                selected.setCode("JOB-" + dateFormat.format(new Date()) + "-" + new Date().getTime());
                if (customerId != null) {
                    selected.setCustomer(getCustomerService().findOne(customerId));
                }
                if (productCodeId != null) {
                    selected.setProductCode(getProductCodeService().findOne(productCodeId));
                }
                if (factoryId != null) {
                    selected.setFactory(getFactoryService().findOne(factoryId));
                }
                selected.setUser(getUserService().findByCode(Util.getUserName()));
                selected = getJobService().save(selected);
                if (!selectCheckingList.isEmpty()) {
                    JobDetail jd;
                    List<JobDetail> jobDetails = new ArrayList();
                    Date cDate = new Date();
                    logger.info("---------------1-------------");
                    for (Checking c : selectCheckingList) {
                        logger.info("---------------2-------------");
                        jd = new JobDetail();
                        jd.setCreatedDate(cDate);
                        jd.setQuantity(selected.getQuantity());
                        jd.setCquantity(0);
                        jd.setChecking(c);
                        jd.setJob(selected);
                        jd.setStatus(0);
                        jobDetails.add(jd);
                    }
                    getJobDetailService().save(jobDetails);
                }
                getModel().add(selected);
                Util.showMessage("Thêm mới thành công", FacesMessage.SEVERITY_INFO);
                createInstance();
            }

        } catch (Exception e) {
            Util.showMessage("Thêm mới thất bại", FacesMessage.SEVERITY_ERROR);
            logger.error("ERROR ADD NEW: ", e);
        }
        logger.info("-------------------End Add--------------------");
    }

    public void updateSelected() {
        logger.info("-------------------Begin update--------------------");
        try {
            if (validateSelected()) {
                selected.setOrderCode(selected.getOrderCode().trim().toUpperCase());
                if (customerId != null) {
                    selected.setCustomer(getCustomerService().findOne(customerId));
                }
                if (productCodeId != null) {
                    selected.setProductCode(getProductCodeService().findOne(productCodeId));
                }
                if (factoryId != null) {
                    selected.setFactory(getFactoryService().findOne(factoryId));
                }

                selected = getJobService().save(selected);
                if (!selectCheckingList.isEmpty()) {
                    JobDetail jd;
                    List<JobDetail> jobDetails = new ArrayList();
                    Date cDate = new Date();
                    logger.info("---------------1-------------");
                    for (Checking c : selectCheckingList) {
                        logger.info("---------------2-------------");
                        jd = new JobDetail();
                        jd.setCreatedDate(cDate);
                        jd.setQuantity(selected.getQuantity());
                        jd.setCquantity(0);
                        jd.setChecking(c);
                        jd.setJob(selected);
                        jd.setStatus(0);
                        jobDetails.add(jd);
                    }
                    
                    getJobDetailService().save(jobDetails);
                }
                Util.showMessage("Cập nhật thành công", FacesMessage.SEVERITY_INFO);
            }
        } catch (Exception e) {
            Util.showMessage("Cập nhật thất bại", FacesMessage.SEVERITY_ERROR);
            logger.error("ERROR UPDATE: ", e);
        }
        logger.info("-------------------End update--------------------");
    }

    public void removeItem() {
        logger.info("-------------------Begin remove--------------------");
        try {
            if (selected == null) {
                Util.showInfo("not_existed");
                return;
            }

            if (getJobService().checkUsed(selected.getCode())) {
                Util.showWarn("confirm_used", selected.getCode());
                return;
            }

            getModel().remove(selected);
            getJobService().deleteOutgoing(selected.getCode());
            Util.showInfo("remove_sussess");
            selected = null;

        } catch (Exception e) {
            Util.showError("remove_failed");
            logger.error("ERROR REMOVE: ", e);
        }
        logger.info("-------------------End Remove--------------------");
    }

    public void removeDetachItem() {
        logger.info("-------------------Begin remove--------------------");
        try {
            if (selected == null) {
                Util.showInfo("not_existed");
                return;
            }

            getModel().remove(selected);
            getJobService().deleteDetach(selected.getCode());
            Util.showInfo("remove_sussess");
            selected = null;

        } catch (Exception e) {
            Util.showError("remove_failed");
            logger.error("ERROR REMOVE: ", e);
        }
        logger.info("-------------------End Remove--------------------");
    }

    public void removeMultilItem() {
        logger.info("-------------------Begin remove multi--------------------");
        try {
            if (selectedList == null || selectedList.isEmpty()) {
                Util.showInfo("not_select");
                return;
            }

            List<String> usedCodes = new ArrayList<>();
            List<String> deleteCodes = new ArrayList<>();
            for (Job item : selectedList) {
                if (getJobService().checkUsed(item.getCode())) {
                    usedCodes.add(item.getCode());
                } else {
                    deleteCodes.add(item.getCode());
                }
            }

            if (!usedCodes.isEmpty()) {
                Util.showWarn("confirm_used", StringUtils.join(usedCodes, ", "));
                return;
            }

            getModel().removeAll(selectedList);
            getJobService().deleteMultiOutgoing(deleteCodes);
            Util.showInfo("remove_sussess");
            selectedList.clear();

        } catch (Exception e) {
            Util.showError("remove_failed");
            logger.error("ERROR REMOVE MULTI: ", e);
        }
        logger.info("-------------------End remove multi--------------------");
    }

    public void removeMultilDeatchItem() {
        logger.info("-------------------Begin remove multi--------------------");
        try {
            if (selectedList == null || selectedList.isEmpty()) {
                Util.showInfo("not_select");
                return;
            }

            List<String> deleteCodes = new ArrayList<>();
            for (Job item : selectedList) {
                deleteCodes.add(item.getCode());
            }

            getModel().removeAll(selectedList);
            getJobService().deleteMultiDetach(deleteCodes);
            Util.showInfo("remove_sussess");
            selectedList.clear();

        } catch (Exception e) {
            Util.showError("remove_failed");
            logger.error("ERROR REMOVE MULTI: ", e);
        }
        logger.info("-------------------End remove multi--------------------");
    }

    public void importExcel(FileUploadEvent event) {
        logger.info("-------------------Begin import--------------------");
        try ( InputStream is = event.getFile().getInputstream()) {
            Workbook wb = WorkbookFactory.create(is);
            Sheet sheet = wb.getSheetAt(0);
            Map<String, Job> values = new HashMap<>();
            StringBuilder errors = new StringBuilder();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                Job pc = parseRowToJob(row, i, values, errors);
                if (pc != null) {
                    values.put(pc.getCode(), pc);
                }
            }

            if (errors.length() == 0) {
                getJobService().save(values.values());
                Util.showInfo("add_sussess");
            } else {
                Util.showMessage(errors.toString(), FacesMessage.SEVERITY_INFO);
            }

        } catch (IOException | EncryptedDocumentException | InvalidFormatException e) {
            Util.showError("add_failed");
            logger.error("ERROR IMPORT EXCEL: ", e);
        }
        logger.info("-------------------End import--------------------");
    }

    private Job parseRowToJob(Row row, int rowNum, Map<String, Job> values, StringBuilder errors) {
        String name = Utility.getCellStringValue(row.getCell(2));
        String customerName = Utility.getCellStringValue(row.getCell(3));
        String categoryName = Utility.getCellStringValue(row.getCell(4));

        if (StringUtils.isBlank(name)) {
            errors.append("Tên tại dòng ").append(rowNum + 1).append(" bắt buộc nhập\n");
            return null;
        }

        if (StringUtils.isBlank(customerName)) {
            errors.append("Tên khách hàng tại dòng ").append(rowNum + 1).append(" bắt buộc nhập\n");
            return null;
        }

        Customer customer = getCustomerService().findByName(customerName);
        if (customer == null) {
            errors.append("Khách hàng có tên: ").append(customerName).append(" tại dòng ").append(rowNum + 1).append(" không tồn tại\n");
            return null;
        }

        Category category;
        if (StringUtils.isNotBlank(categoryName)) {
            category = getCategoryService().findByName(categoryName);
            if (category == null) {
                errors.append("Nhóm hàng có tên: ").append(categoryName).append(" tại dòng ").append(rowNum + 1).append(" không tồn tại\n");
                return null;
            }
        }

        Job job = new Job();
        job.setCreatedDate(new Date());

        return job;
    }

    private void loadJobs() {
        try {
            model = getJobService().find(null, null, null, null, -1, -1);
            preloadInfo(model);
        } catch (Exception e) {
            logger.error("ERROR LOAD PRODUCTCODE LIST: ", e);
        }
    }

    private void loadCheckings() {
        try {
            checkingList = getCheckingService().find(null, null, null, -1, -1);
        } catch (Exception e) {
            logger.error("ERROR LOAD CHECKING LIST: ", e);
        }
    }

    public List<Job> getModel() {
        return model;
    }

    public void setModel(List<Job> model) {
        this.model = model;
    }

    public List<Job> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<Job> selectedList) {
        this.selectedList = selectedList;
    }

    public Job getSelected() {
        if (selected == null) {
            selected = new Job();
        }
        return selected;
    }

    public void setSelected(Job selected) {
        this.selected = selected;
    }

    public boolean isEdit() {
        return edit;
    }

    public void setEdit(boolean edit) {
        this.edit = edit;
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    public void setCustomerList(List<Customer> customerList) {
        this.customerList = customerList;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getSearchCustomerId() {
        return searchCustomerId;
    }

    public void setSearchCustomerId(Long searchCustomerId) {
        this.searchCustomerId = searchCustomerId;
    }

    public List<ProductCode> getProductCodeList() {
        return productCodeList;
    }

    public void setProductCodeList(List<ProductCode> productCodeList) {
        this.productCodeList = productCodeList;
    }

    public List<Factory> getFactoryList() {
        return factoryList;
    }

    public void setFactoryList(List<Factory> factoryList) {
        this.factoryList = factoryList;
    }

    public Long getProductCodeId() {
        return productCodeId;
    }

    public void setProductCodeId(Long productCodeId) {
        this.productCodeId = productCodeId;
    }

    public Long getFactoryId() {
        return factoryId;
    }

    public void setFactoryId(Long factoryId) {
        this.factoryId = factoryId;
    }

    public Long getSearchProductCodeId() {
        return searchProductCodeId;
    }

    public void setSearchProductCodeId(Long searchProductCodeId) {
        this.searchProductCodeId = searchProductCodeId;
    }

    public Long getSearchFactoryId() {
        return searchFactoryId;
    }

    public void setSearchFactoryId(Long searchFactoryId) {
        this.searchFactoryId = searchFactoryId;
    }

    public String getSearchOrderCode() {
        return searchOrderCode;
    }

    public void setSearchOrderCode(String searchOrderCode) {
        this.searchOrderCode = searchOrderCode;
    }

    public List<Checking> getCheckingList() {
        return checkingList;
    }

    public void setCheckingList(List<Checking> checkingList) {
        this.checkingList = checkingList;
    }

    public List<Checking> getSelectCheckingList() {
        return selectCheckingList;
    }

    public void setSelectCheckingList(List<Checking> selectCheckingList) {
        this.selectCheckingList = selectCheckingList;
    }

    public String getUser(Job j) {
        User user = j.getUser();
        if (user != null) {
            return mapUsers.get(user.getId());
        }
        return "";
    }

    public String getFactoryName(Job j) {
        Factory fac = j.getFactory();
        if (fac != null) {
            return mapFactories.get(fac.getId());
        }
        return "";
    }

    public String getProductCode(Job j) {
        ProductCode pc = j.getProductCode();
        if (pc != null) {
            return mapProductCodes.get(pc.getId());
        }
        return "";
    }

    public String getCustomerName(Job j) {
        Customer cus = j.getCustomer();
        if (cus != null) {
            return mapCustomers.get(cus.getId());
        }
        return "";
    }

    public String getZoneName(Checking c) {
        Zone zone = c.getZone();
        if (zone != null) {
            return mapZones.get(zone.getId());
        }
        return "";
    }

}
