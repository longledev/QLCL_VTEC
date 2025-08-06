package com.felix.controller;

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
import com.felix.domain.SewingLine;
import com.felix.utils.Utility;
import com.felix.web.utils.Util;
import java.io.IOException;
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
@ManagedBean(name = "sewingLineController")
public class SewingLineController extends BaseController implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(SewingLineController.class);

    private transient List<SewingLine> model;
    private transient List<SewingLine> selectedList;
    private SewingLine selected;
    private boolean edit;
    private String searchCode;
    private String searchName;

    @PostConstruct
    public void init() {
        logger.info("-------------------Begin sewingLineController--------------------");
        loadSewingLines();
        logger.info("-------------------End sewingLineController--------------------");
    }

    public void loadInit() {
    }

    public void createInstance() {
        selected = new SewingLine();
        selected.setPosition(0);
    }

    public void view(SewingLine item) {
        logger.info("-------------------Begin view--------------------");
        selected = item;
        edit = true;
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
        searchName = searchCode = null;
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public void searchAd() {
        logger.info("-------------------Begin search--------------------");
        try {
            model = getSewingLineService().find(searchCode, searchName, -1, -1);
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
            SewingLine existing = getSewingLineService().findByCode(selected.getCode());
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

                selected = getSewingLineService().save(selected);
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
                selected = getSewingLineService().save(selected);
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

            if (getSewingLineService().checkUsed(selected.getCode())) {
                Util.showWarn("confirm_used", selected.getName());
                return;
            }

            getModel().remove(selected);
            getSewingLineService().delete(selected);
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
            for (SewingLine item : selectedList) {
                if (getSewingLineService().checkUsed(item.getCode())) {
                    usedCodes.add(item.getName());
                }
            }

            if (!usedCodes.isEmpty()) {
                Util.showWarn("confirm_used", StringUtils.join(usedCodes, ", "));
                return;
            }

            getModel().removeAll(selectedList);
            getSewingLineService().deleteMultiple(selectedList);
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
            Map<String, SewingLine> values = new HashMap<>();
            StringBuilder errors = new StringBuilder();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                SewingLine pc = parseRowToSewingLine(row, i, values, errors);
                if (pc != null) {
                    values.put(pc.getCode(), pc);
                }
            }

            if (errors.length() == 0) {
                getSewingLineService().save(values.values());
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

    private SewingLine parseRowToSewingLine(Row row, int rowNum, Map<String, SewingLine> values, StringBuilder errors) {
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

        SewingLine sewingLine = new SewingLine();
        sewingLine.setCreatedDate(new Date());
        sewingLine.setCode(code);
        sewingLine.setName(name);
        sewingLine.setPosition(position != null ? position : 0);

        return sewingLine;
    }

    private void loadSewingLines() {
        try {
            model = getSewingLineService().find(null, null, -1, -1);
        } catch (Exception e) {
            logger.error("ERROR LOAD SEWINGLINE LIST: ", e);
        }
    }

    public List<SewingLine> getModel() {
        return model;
    }

    public void setModel(List<SewingLine> model) {
        this.model = model;
    }

    public List<SewingLine> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<SewingLine> selectedList) {
        this.selectedList = selectedList;
    }

    public SewingLine getSelected() {
        if (selected == null) {
            selected = new SewingLine();
        }
        return selected;
    }

    public void setSelected(SewingLine selected) {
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
