package com.felix.controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.apache.commons.lang.StringUtils;
import com.felix.domain.Customer;
import com.felix.utils.Utility;
import com.felix.web.utils.Util;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.faces.application.FacesMessage;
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
@ManagedBean(name = "customerController")
public class CustomerController extends BaseController implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    private transient List<Customer> model;
    private transient List<Customer> selectedList;
    private Customer selected;
    private boolean edit;
    private String searchCode;
    private String searchName;

    @PostConstruct
    public void init() {
        logger.info("-------------------Begin customerController--------------------");
        loadCustomers();
        logger.info("-------------------End customerController--------------------");
    }

    public void createInstance() {
        selected = new Customer();
        selected.setPosition(0);
    }

    public void view(Customer re) {
        logger.info("-------------------Begin view--------------------");
        selected = re;
        edit = true;
        logger.info("-------------------Begin view--------------------");
    }

    public void initNew() {
        resetForm();
        edit = false;
    }

    public void resetForm() {
        createInstance();
    }

    public void resetSearchForm() {
        searchName = searchCode = "";
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public void searchAd() {
        logger.info("-------------------Begin Search--------------------");
        try {
            model = getCustomerService().find(searchCode, searchName, -1, -1);
        } catch (Exception e) {
            logger.error("ERROR LOAD MODEL: ", e);
        }
        logger.info("-------------------End Search--------------------");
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

        if (!edit) {
            Customer existing = getCustomerService().findByCode(selected.getCode());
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

                selected = getCustomerService().save(selected);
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
                selected = getCustomerService().save(selected);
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

            if (getCustomerService().checkUsed(selected.getCode())) {
                Util.showWarn("confirm_used", selected.getName());
                return;
            }

            getModel().remove(selected);
            getCustomerService().delete(selected);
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
            for (Customer item : selectedList) {
                if (getCustomerService().checkUsed(item.getCode())) {
                    usedCodes.add(item.getName());
                }
            }

            if (!usedCodes.isEmpty()) {
                Util.showWarn("confirm_used", StringUtils.join(usedCodes, ", "));
                return;
            }

            getModel().removeAll(selectedList);
            getCustomerService().deleteMultiple(selectedList);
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
            Map<String, Customer> values = new HashMap<>();
            StringBuilder errors = new StringBuilder();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                Customer pc = parseRowToCustomer(row, i, values, errors);
                if (pc != null) {
                    values.put(pc.getCode(), pc);
                }
            }

            if (errors.length() == 0) {
                getCustomerService().save(values.values());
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

    private Customer parseRowToCustomer(Row row, int rowNum, Map<String, Customer> values, StringBuilder errors) {
        String code = Utility.getCellStringValue(row.getCell(0));
        String name = Utility.getCellStringValue(row.getCell(1));
        Integer position = Utility.getCellIntegerValue(row.getCell(2));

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

        Customer customer = new Customer();
        customer.setCreatedDate(new Date());
        customer.setCode(code);
        customer.setName(name);
        customer.setNameUnsigned(Utility.toUnsigned(name));
        customer.setPosition(position != null ? position : 0);

        return customer;
    }

    private void loadCustomers() {
        try {
            model = getCustomerService().find(null, null, -1, -1);
        } catch (Exception e) {
            logger.error("ERROR LOAD CUSTOMER LIST: ", e);
        }
    }

    public List<Customer> getModel() {
        return model;
    }

    public void setModel(List<Customer> model) {
        this.model = model;
    }

    public List<Customer> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<Customer> selectedList) {
        this.selectedList = selectedList;
    }

    public Customer getSelected() {
        if (selected == null) {
            selected = new Customer();
        }
        return selected;
    }

    public void setSelected(Customer selected) {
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

}
