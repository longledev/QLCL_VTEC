package com.felix.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.view.ViewScoped;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import com.felix.domain.History;
import com.felix.domain.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ViewScoped
@ManagedBean(name = "historyReportController")
public class HistoryReportController extends BaseController {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(HistoryReportController.class);

    private transient List<User> users;
    private transient LazyDataModel<Map<String, Object>> lazyModel;
    private transient List<Map<String, Object>> selectedList;
    private History selected;
    private Long userId;
    private int careType;
    private boolean searchAd;
    //Search Field
    private String searchCode;
    private String searchName;
    private String searchConsumerCode;
    private String searchConsumerName;
    private String searchPhone;
    private Date from;
    private Date to;
    private Date searchBirthday;
    private Integer searchGender;
    private Integer caredNo;

    @PostConstruct
    public void init() {
        System.out.println("Start Init HistoryController.......................................................");
        System.out.println("End Init HistoryController.......................................................");
    }

    public void createInstance() {
        selected = new History();
    }

    public void resetForm() {
        createInstance();
    }

    public void resetSearchForm() {
        searchCode = searchName = searchConsumerCode = "";
        from = to = null;
    }

    public void cancelForm() {
        createInstance();
        getSelectedList().clear();
    }

    public boolean isSearchAd() {
        return searchAd;
    }

    public void setSearchAd(boolean searchAd) {
        this.searchAd = searchAd;
    }

    public void search() {
        setSearchAd(false);
    }

    public void searchAd() {
        setSearchAd(true);
    }

    public LazyDataModel<Map<String, Object>> getLazyModel() {
        if (lazyModel == null) {
            initModellList();
        }
        return lazyModel;
    }

    public void setLazyModel(LazyDataModel<Map<String, Object>> lazyModel) {
        this.lazyModel = lazyModel;
    }

    private void initModellList() {
        lazyModel = new LazyDataModel<Map<String, Object>>() {
            private static final long serialVersionUID = 1L;

            @SuppressWarnings("unchecked")
            @Override
            public Map<String, Object> getRowData(String rowKey) {
                for (Map<String, Object> item : (List<Map<String, Object>>) lazyModel.getWrappedData()) {
                    if (rowKey.equals(item.get("id").toString())) {

                        return item;
                    }
                }
                return null;
            }

            @Override
            public Object getRowKey(Map<String, Object> item) {
                return item.get("id");
            }

            ;
            @Override
            public List<Map<String, Object>> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
                List<Map<String, Object>> result = getHistoryService().find(searchConsumerCode, searchConsumerName, searchPhone, searchCode, searchName, from, to, searchBirthday, searchGender, caredNo, first, pageSize);
                lazyModel.setRowCount(getHistoryService().count(searchConsumerCode, searchConsumerName, searchPhone, searchCode, searchName, from, to, from, to, searchBirthday, searchGender, caredNo));
                return result;
            }

        };
    }

    public void onRowSelect(SelectEvent event) {
        selected = ((History) event.getObject());
    }

    public void onRowUnselect(UnselectEvent event) {

    }

    public List<Map<String, Object>> getSelectedList() {
        if (selectedList == null) {
            selectedList = new ArrayList<>();
        }
        return selectedList;
    }

    public void setSelectedList(List<Map<String, Object>> selectedList) {
        this.selectedList = selectedList;
    }

    public History getSelected() {
        if (selected == null) {
            selected = new History();
        }
        return selected;
    }

    public void setSelected(History selected) {
        this.selected = selected;
    }

    public String getSearchName() {
        return searchName;
    }

    public void setSearchName(String searchName) {
        this.searchName = searchName;
    }

    public Date getFrom() {
        return from;
    }

    public void setFrom(Date from) {
        this.from = from;
    }

    public Date getTo() {
        return to;
    }

    public void setTo(Date to) {
        this.to = to;
    }

    public String getSearchConsumerCode() {
        return searchConsumerCode;
    }

    public void setSearchConsumerCode(String searchConsumerCode) {
        this.searchConsumerCode = searchConsumerCode;
    }

    public String getSearchCode() {
        return searchCode;
    }

    public void setSearchCode(String searchCode) {
        this.searchCode = searchCode;
    }

    public String getSearchConsumerName() {
        return searchConsumerName;
    }

    public void setSearchConsumerName(String searchConsumerName) {
        this.searchConsumerName = searchConsumerName;
    }

    public String getSearchPhone() {
        return searchPhone;
    }

    public void setSearchPhone(String searchPhone) {
        this.searchPhone = searchPhone;
    }

    public Date getSearchBirthday() {
        return searchBirthday;
    }

    public void setSearchBirthday(Date searchBirthday) {
        this.searchBirthday = searchBirthday;
    }

    public Integer getSearchGender() {
        return searchGender;
    }

    public void setSearchGender(Integer searchGender) {
        this.searchGender = searchGender;
    }

    public Integer getCaredNo() {
        return caredNo;
    }

    public void setCaredNo(Integer caredNo) {
        this.caredNo = caredNo;
    }

    public List<User> getUsers() {
        if (users == null) {
            users = getUserService().findAllNormalUser();
        }
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getCareType() {
        return careType;
    }

    public void setCareType(int careType) {
        this.careType = careType;
    }

}
