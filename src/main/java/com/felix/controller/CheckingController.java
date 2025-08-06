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
import com.felix.domain.Checking;
import com.felix.domain.Zone;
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
@ManagedBean(name = "checkingController")
public class CheckingController extends BaseController implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(CheckingController.class);

    private transient List<Checking> model;
    private transient List<Checking> selectedList;
    private transient List<Zone> zoneList;
    private Map<Long, String> mapZones;
    private Checking selected;
    private boolean edit;
    private Long zoneId;
    private Long searchZoneId;
    private String searchCode;
    private String searchName;

    @PostConstruct
    public void init() {
        logger.info("-------------------Begin checkingController--------------------");
        loadInit();
        loadCheckings();
        logger.info("-------------------End checkingController--------------------");
    }

    public void loadInit() {
        try {
            zoneList = getZoneService().find(null, null, -1, -1);
            mapZones = new HashMap<>();
            if (zoneList != null) {
                for (Zone z : zoneList) {
                    mapZones.put(z.getId(), z.getName());
                }
            }
        } catch (Exception e) {
            logger.error("ERROR LOAD INIT: ", e);
        }
    }

    public void createInstance() {
        selected = new Checking();
        selected.setPosition(0);
        zoneId = null;
    }

    public void view(Checking item) {
        logger.info("-------------------Begin view--------------------");
        selected = item;
        if (selected != null) {
            logger.info("-------------------selected--------------------" + selected.getCode());
            zoneId = selected.getZone()!= null ? selected.getZone().getId() : null;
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
        searchCode = searchName = null;
        searchZoneId = null;
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public void searchAd() {
        logger.info("-------------------Begin search--------------------");
        try {
            model = getCheckingService().find(searchCode, searchName, searchZoneId, -1, -1);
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
            Checking existing = getCheckingService().findByCode(selected.getCode());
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

                if (zoneId != null) {
                    selected.setZone(getZoneService().findOne(zoneId));
                }

                selected = getCheckingService().save(selected);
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

                if (zoneId != null) {
                    selected.setZone(getZoneService().findOne(zoneId));
                }

                selected = getCheckingService().save(selected);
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

            if (getCheckingService().checkUsed(selected.getCode())) {
                Util.showWarn("confirm_used", selected.getName());
                return;
            }

            getModel().remove(selected);
            getCheckingService().delete(selected);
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
            for (Checking item : selectedList) {
                if (getCheckingService().checkUsed(item.getCode())) {
                    usedCodes.add(item.getName());
                }
            }

            if (!usedCodes.isEmpty()) {
                Util.showWarn("confirm_used", StringUtils.join(usedCodes, ", "));
                return;
            }

            getModel().removeAll(selectedList);
            getCheckingService().deleteMultiple(selectedList);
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
            Map<String, Checking> values = new HashMap<>();
            StringBuilder errors = new StringBuilder();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                Checking pc = parseRowToChecking(row, i, values, errors);
                if (pc != null) {
                    values.put(pc.getCode(), pc);
                }
            }

            if (errors.length() == 0) {
                getCheckingService().save(values.values());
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

    private Checking parseRowToChecking(Row row, int rowNum, Map<String, Checking> values, StringBuilder errors) {
        String code = Utility.getCellStringValue(row.getCell(0));
        String name = Utility.getCellStringValue(row.getCell(1));
        String zoneName = Utility.getCellStringValue(row.getCell(2));
        Integer position = Utility.getCellIntegerValue(row.getCell(3));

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

        if (StringUtils.isBlank(zoneName)) {
            errors.append("Tên ku vực tại dòng ").append(rowNum + 1).append(" bắt buộc nhập\n");
            return null;
        }

        Zone zone = getZoneService().findByName(zoneName);
        if (zone == null) {
            errors.append("Khu vực có tên: ").append(zoneName).append(" tại dòng ").append(rowNum + 1).append(" không tồn tại\n");
            return null;
        }

        Checking checking = new Checking();
        checking.setCreatedDate(new Date());
        checking.setCode(code);
        checking.setName(name);
        checking.setNameUnsigned(Utility.toUnsigned(name));
        checking.setZone(zone);
        checking.setPosition(position != null ? position : 0);

        return checking;
    }

    private void loadCheckings() {
        try {
            model = getCheckingService().find(null, null, null, -1, -1);
        } catch (Exception e) {
            logger.error("ERROR LOAD ZONE LIST: ", e);
        }
    }

    public List<Checking> getModel() {
        return model;
    }

    public void setModel(List<Checking> model) {
        this.model = model;
    }

    public List<Checking> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<Checking> selectedList) {
        this.selectedList = selectedList;
    }

    public Checking getSelected() {
        if (selected == null) {
            selected = new Checking();
        }
        return selected;
    }

    public void setSelected(Checking selected) {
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

    public List<Zone> getZoneList() {
        return zoneList;
    }

    public void setZoneList(List<Zone> zoneList) {
        this.zoneList = zoneList;
    }

    public Long getZoneId() {
        return zoneId;
    }

    public void setZoneId(Long zoneId) {
        this.zoneId = zoneId;
    }

    public Long getSearchZoneId() {
        return searchZoneId;
    }

    public void setSearchZoneId(Long searchZoneId) {
        this.searchZoneId = searchZoneId;
    }

    public String getZoneName(Checking c) {
        if (c.getZone()!= null) {
            return mapZones.get(c.getZone().getId());
        }
        return "";
    }

}
