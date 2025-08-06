package com.felix.controller;

import com.felix.domain.Category;
import com.felix.domain.Customer;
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
import com.felix.domain.ProductCode;
import com.felix.utils.Utility;
import com.felix.web.utils.Util;
import java.io.IOException;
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
@ManagedBean(name = "productCodeController")
public class ProductCodeController extends BaseController implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(ProductCodeController.class);

    private transient List<ProductCode> model;
    private transient List<ProductCode> selectedList;
    private transient List<Customer> customerList;
    private transient List<Category> categoryList;
    private Map<Long, String> mapCategories;
    private Map<Long, String> mapCustomers;
    private ProductCode selected;
    private boolean edit;
    private Long customerId;
    private Long categoryId;
    private Long searchCustomerId;
    private Long searchCategoryId;
    private String searchCode;
    private String searchName;
    private String searchVendor;

    @PostConstruct
    public void init() {
        logger.info("-------------------Begin productCodeController--------------------");
        loadInit();
        loadProductCodes();
        logger.info("-------------------End productCodeController--------------------");
    }

    public void loadInit() {
        try {
            customerList = getCustomerService().find(null, null, -1, -1);
            categoryList = getCategoryService().find(null, null, -1, -1);
            mapCategories = new HashMap<>();
            mapCustomers = new HashMap<>();
            if (categoryList != null) {
                for (Category c : categoryList) {
                    mapCategories.put(c.getId(), c.getName());
                }
            }
        } catch (Exception e) {
            logger.error("ERROR LOAD INIT: ", e);
        }
    }

    public void createInstance() {
        selected = new ProductCode();
        selected.setPosition(0);
        customerId = categoryId = null;
    }

    public void view(ProductCode item) {
        logger.info("-------------------Begin view--------------------");
        selected = item;
        if (selected != null) {
            logger.info("-------------------selected--------------------" + selected.getCode());
            customerId = selected.getCustomer() != null ? selected.getCustomer().getId() : null;
            categoryId = selected.getCategory() != null ? selected.getCategory().getId() : null;
            edit = true;
            logger.info("-------------------edit--------------------" + edit);
        }
        logger.info("-------------------End view--------------------");
    }

    public void initNew() {
        resetForm();
        edit = false;
    }

    public void resetForm() {
        createInstance();
    }

    public void resetSearchForm() {
        searchCode = searchName = searchVendor = null;
        searchCustomerId = searchCategoryId = null;
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public void searchAd() {
        logger.info("-------------------Begin search--------------------");
        try {
            model = getProductCodeService().find(searchCode, searchName, searchVendor, searchCustomerId, searchCategoryId, -1, -1);
            preloadInfo(model);
        } catch (Exception e) {
            logger.error("ERROR LOAD MODEL: ", e);
        }
        logger.info("-------------------End Search--------------------");
    }

    public void preloadInfo(List<ProductCode> list) {
        try {
            Set<Long> customerIds = new HashSet<>();

            for (ProductCode item : list) {
                if (item.getCustomer() != null) {
                    customerIds.add(item.getCustomer().getId());
                }
            }

            List<Customer> customers = getCustomerService().findByIds(customerIds);
            for (Customer c : customers) {
                mapCustomers.put(c.getId(), c.getName());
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

        if (selected.getCode() == null || selected.getCode().trim().isEmpty()) {
            Util.showMessage("Vui lòng nhập mã", FacesMessage.SEVERITY_ERROR);
            return false;
        }
        if (selected.getName() == null || selected.getName().trim().isEmpty()) {
            Util.showMessage("Vui lòng nhập tên", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (customerId == null) {
            Util.showMessage("Vui lòng chọn khách hàng", FacesMessage.SEVERITY_ERROR);
            return false;
        }

        if (selected.getVendor() != null && !selected.getVendor().trim().isEmpty()) {
            selected.setVendor(selected.getVendor().trim());
        }
        
        if (!edit) {
            ProductCode existing = getProductCodeService().findByCode(selected.getCode());
            if (existing != null) {
                Util.showMessage("Mã: " + selected.getCode() + " đã tồn tại", FacesMessage.SEVERITY_ERROR);
                return false;
            }
        }
        return true;
    }

    public void addSelected() {
        logger.info("-------------------Begin Add--------------------");
        try {
            if (validateSelected()) {
                selected.setCode(selected.getCode().trim());
                selected.setName(selected.getName().trim());
                selected.setNameUnsigned(Utility.toUnsigned(selected.getName()));

                if (categoryId != null) {
                    selected.setCategory(getCategoryService().findOne(categoryId));
                }
                if (customerId != null) {
                    selected.setCustomer(getCustomerService().findOne(customerId));
                }

                selected = getProductCodeService().save(selected);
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
                selected.setNameUnsigned(Utility.toUnsigned(selected.getName()));

                if (categoryId != null) {
                    selected.setCategory(getCategoryService().findOne(categoryId));
                }
                if (customerId != null) {
                    selected.setCustomer(getCustomerService().findOne(customerId));
                }

                selected = getProductCodeService().save(selected);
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

            if (getProductCodeService().checkUsed(selected.getCode())) {
                Util.showWarn("confirm_used", selected.getName());
                return;
            }

            getModel().remove(selected);
            getProductCodeService().delete(selected);
            Util.showInfo("remove_sussess");
            selected = null;

        } catch (Exception e) {
            Util.showError("remove_failed");
            logger.error("ERROR REMOVE: ", e);
        }
        logger.info("-------------------End Remove--------------------");
    }

    public void removeSelectedItem() {
        logger.info("-------------------Begin remove multi--------------------");
        try {
            if (selectedList == null || selectedList.isEmpty()) {
                Util.showInfo("not_select");
                return;
            }

            List<String> usedCodes = new ArrayList<>();
            for (ProductCode item : selectedList) {
                if (getProductCodeService().checkUsed(item.getCode())) {
                    usedCodes.add(item.getName());
                }
            }

            if (!usedCodes.isEmpty()) {
                Util.showWarn("confirm_used", StringUtils.join(usedCodes, ", "));
                return;
            }

            getModel().removeAll(selectedList);
            getProductCodeService().deleteMultiple(selectedList);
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
            Map<String, ProductCode> values = new HashMap<>();
            StringBuilder errors = new StringBuilder();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                ProductCode pc = parseRowToProductCode(row, i, values, errors);
                if (pc != null) {
                    values.put(pc.getCode(), pc);
                }
            }

            if (errors.length() == 0) {
                getProductCodeService().save(values.values());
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

    private ProductCode parseRowToProductCode(Row row, int rowNum, Map<String, ProductCode> values, StringBuilder errors) {
        String code = Utility.getCellStringValue(row.getCell(0));
        String vendor = Utility.getCellStringValue(row.getCell(1));
        String name = Utility.getCellStringValue(row.getCell(2));
        String customerName = Utility.getCellStringValue(row.getCell(3));
        String categoryName = Utility.getCellStringValue(row.getCell(4));
        Integer position = Utility.getCellIntegerValue(row.getCell(5));

        if (StringUtils.isBlank(code)) {
            errors.append("Mã tại dòng ").append(rowNum + 1).append(" bắt buộc nhập\n");
            return null;
        }

        if (values.containsKey(code)) {
            errors.append("Mã: ").append(code).append(" tại dòng ").append(rowNum + 1).append(" bị trùng\n");
            return null;
        }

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

        Category category = null;
        if (StringUtils.isNotBlank(categoryName)) {
            category = getCategoryService().findByName(categoryName);
            if (category == null) {
                errors.append("Nhóm hàng có tên: ").append(categoryName).append(" tại dòng ").append(rowNum + 1).append(" không tồn tại\n");
                return null;
            }
        }

        ProductCode productCode = new ProductCode();
        productCode.setCreatedDate(new Date());
        productCode.setCode(code);
        productCode.setVendor(vendor);
        productCode.setName(name);
        productCode.setNameUnsigned(Utility.toUnsigned(name));
        productCode.setCustomer(customer);
        productCode.setCategory(category);
        productCode.setPosition(position != null ? position : 0);

        return productCode;
    }

    private void loadProductCodes() {
        try {
            model = getProductCodeService().find(null, null, null, null, null, -1, -1);
            preloadInfo(model);
        } catch (Exception e) {
            logger.error("ERROR LOAD PRODUCTCODE LIST: ", e);
        }
    }

    public List<ProductCode> getModel() {
        return model;
    }

    public void setModel(List<ProductCode> model) {
        this.model = model;
    }

    public List<ProductCode> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<ProductCode> selectedList) {
        this.selectedList = selectedList;
    }

    public ProductCode getSelected() {
        if (selected == null) {
            selected = new ProductCode();
        }
        return selected;
    }

    public void setSelected(ProductCode selected) {
        this.selected = selected;
    }

    public String getSearchName() {
        return searchName;
    }

    public void setSearchName(String searchName) {
        this.searchName = searchName;
    }

    public String getSearchCode() {
        return searchCode;
    }

    public void setSearchCode(String searchCode) {
        this.searchCode = searchCode;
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

    public List<Category> getCategoryList() {
        return categoryList;
    }

    public void setCategoryList(List<Category> categoryList) {
        this.categoryList = categoryList;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getSearchCustomerId() {
        return searchCustomerId;
    }

    public void setSearchCustomerId(Long searchCustomerId) {
        this.searchCustomerId = searchCustomerId;
    }

    public Long getSearchCategoryId() {
        return searchCategoryId;
    }

    public void setSearchCategoryId(Long searchCategoryId) {
        this.searchCategoryId = searchCategoryId;
    }

    public String getSearchVendor() {
        return searchVendor;
    }

    public void setSearchVendor(String searchVendor) {
        this.searchVendor = searchVendor;
    }

    public String getCategoryName(ProductCode p) {
        if (p.getCategory() != null) {
            return mapCategories.get(p.getCategory().getId());
        }
        return "";
    }

    public String getCustomerName(ProductCode p) {
        if (p.getCustomer() != null) {
            return mapCustomers.get(p.getCustomer().getId());
        }
        return "";
    }

}
