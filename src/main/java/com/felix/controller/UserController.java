package com.felix.controller;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.view.ViewScoped;
import org.apache.commons.collections.IteratorUtils;
import org.primefaces.event.UnselectEvent;
import com.felix.domain.RelUserGroup;
import com.felix.domain.Group;
import com.felix.domain.User;
import com.felix.web.utils.Util;
import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ViewScoped
@ManagedBean(name = "userController")
public class UserController extends BaseController {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private transient List<Group> groups;
    private transient List<Group> selectedGroups;
    private transient List<RelUserGroup> selectedRels;
    private User selected;
    private User deleteItem;
    private Long userId;
    private boolean edit;
    //Search Field
    private String keyword;
    private String searchName;
    private String searchUsername;
    private String searchEmail;
    private Long searchGroupId;
    private String rePassword;
    private String newPassword;
    private String oldPassword;

    @PostConstruct
    public void init() {
        System.out.println("Start Init UserController.......................................................");
        if (!getSession().isAdmin()) {
            Util.redirectPage("access_denied.xhtml");
            return;
        }
        if (getUserId() != null) {
            selected = getUserService().findOne(getUserId());
            if (selected != null) {
                selectedRels = this.toList(selected.getGroups());
                setEdit(true);
            }

        } else {
            selectedRels = new ArrayList<>();
        }
        System.out.println("End Init UserController.......................................................");
    }

    @SuppressWarnings("unchecked")
    private List<RelUserGroup> toList(Iterable<RelUserGroup> iterable) {
        if (iterable != null) {
            return IteratorUtils.toList(iterable.iterator());
        } else {
            return null;
        }
    }

    public void createInstance() {
        selected = new User();
        selectedRels = new ArrayList<>();
    }

    public void resetForm() {
        createInstance();
        edit = false;
        getSelectedGroups().clear();

    }

    public void resetSearchForm() {
        searchName = searchUsername = searchEmail = "";
        searchGroupId = Long.valueOf(-1);

    }

    public void cancelForm() {
        createInstance();
        edit = false;
        getSelectedGroups().clear();
    }

    public void addUser() {
        try {
            if (selected != null) {
                User u = getUserService().findByCode(selected.getCode());
                if (u != null) {
                    Util.showWarn("dublicated_code_user");
                    return;
                }

                String hashedPassword = BCrypt.hashpw(selected.getPassword(), BCrypt.gensalt());
                selected.setPassword(hashedPassword);
                selected = getUserService().save(selected, selectedRels);
                Util.showInfo("add_sussess");
                createInstance();
            } else {
                Util.showInfo("not_select");
            }
        } catch (Exception e) {
            Util.showError("add_failed");
            logger.error("ERROR ADD: ", e);
        }
    }

    public void updateUser() {
        try {
            if (selected != null) {
                selected = getUserService().save(selected, selectedRels);
                Util.showInfo("update_sussess");
            } else {
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("update_failed");
            logger.error("ERROR UPDATE: ", e);
        }
    }

    public void updateInfoUser() {
        try {
            if (selected != null) {
                getUserService().save(selected);
                Util.showInfo("update_sussess");
            } else {
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("update_failed");
            logger.error("ERROR UPDATE INFO: ", e);
        }
    }

    public void changePassword() {
        try {
            if (selected != null) {
                if (!BCrypt.checkpw(getOldPassword(), selected.getPassword())) {
                    Util.showInfo("not_match_password");
                    return;
                }
                String hashedPassword = BCrypt.hashpw(getNewPassword(), BCrypt.gensalt());
                selected.setPassword(hashedPassword);
                getUserService().save(selected);
                Util.showInfo("update_sussess");
            } else {
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("update_failed");
            logger.error("ERROR CHANGE PASSWORD: ", e);
        }
    }

    public void resetPassword() {
        try {
            if (selected != null) {
                String hashedPassword = BCrypt.hashpw(selected.getPassword(), BCrypt.gensalt());
                selected.setPassword(hashedPassword);
                getUserService().save(selected);
                Util.showInfo("update_sussess");
            } else {
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("update_failed");
            logger.error("ERROR RESET PASSWORD: ", e);
        }
    }

    public String getStringGroup() {
        if (selectedGroups == null || selectedGroups.isEmpty()) {
            return "Chọn";
        }

        StringBuilder result = new StringBuilder();
        for (Group group : selectedGroups) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(group.getName());
        }
        return result.toString();
    }

    public boolean isEdit() {
        return edit;
    }

    public void setEdit(boolean edit) {
        this.edit = edit;
    }

    public Long getUserId() {
        String iid = Util.getRequestParam("userId");
        if (iid != null) {
            try {
                userId = Long.valueOf(iid);
            } catch (NumberFormatException e) {
                logger.error("ERROR GET USER ID: ", e);
            }
        }
        return userId;
    }

    public void onRowUnselect(UnselectEvent event) {
        getSelectedGroups().clear();
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public User getSelected() {
        if (selected == null) {
            selected = new User();
        }
        return selected;
    }

    public void setSelected(User selected) {
        this.selected = selected;
    }

    public User getDeleteItem() {
        return deleteItem;
    }

    public void setDeleteItem(User deleteItem) {
        this.deleteItem = deleteItem;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getSearchName() {
        return searchName;
    }

    public void setSearchName(String searchName) {
        this.searchName = searchName;
    }

    public String getSearchUsername() {
        return searchUsername;
    }

    public void setSearchUsername(String searchUsername) {
        this.searchUsername = searchUsername;
    }

    public String getSearchEmail() {
        return searchEmail;
    }

    public void setSearchEmail(String searchEmail) {
        this.searchEmail = searchEmail;
    }

    public List<Group> getGroups() {
        if (groups == null) {
            groups = getGroupService().findAll();
        }
        return groups;
    }

    public void setGroups(List<Group> groups) {
        this.groups = groups;
    }

    public List<Group> getSelectedGroups() {
        if (selectedGroups == null) {
            selectedGroups = new ArrayList<>();
        }
        return selectedGroups;
    }

    public void setSelectedGroups(List<Group> selectedGroups) {
        this.selectedGroups = selectedGroups;
    }

    public Long getSearchGroupId() {
        return searchGroupId;
    }

    public void setSearchGroupId(Long searchGroupId) {
        this.searchGroupId = searchGroupId;
    }

    public String getRePassword() {
        return rePassword;
    }

    public void setRePassword(String rePassword) {
        this.rePassword = rePassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public List<RelUserGroup> getSelectedRels() {
        return selectedRels;
    }

    public void setSelectedRels(List<RelUserGroup> selectedRels) {
        this.selectedRels = selectedRels;
    }

}
