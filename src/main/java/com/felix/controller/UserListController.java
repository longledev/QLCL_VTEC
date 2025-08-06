/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

import com.felix.domain.Group;
import com.felix.domain.RelUserGroup;
import com.felix.domain.User;
import com.felix.utils.Constant;
import com.felix.utils.Permission;
import com.felix.web.utils.Util;

/**
 *
 * @author iesvn17
 */
@ViewScoped
@ManagedBean(name = "userListController")
public class UserListController extends BaseController{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6370214824448089802L;
	private transient List<User> model;
    private transient List<User> selectedList;
    private transient List<Group> groups;
    private transient List<String> selectedGroups;
    private User selected;
    private User deleteItem;
    //Search Field
    private String keyword;
    private String searchName;
    private String searchUsername;
    private String searchEmail;
    private Integer searchGender;
    @PostConstruct
    public void init(){
        System.out.println("Start Init UserController.......................................................");
      //check access
//        if(!getSession().ifGranted(Constant.FUNC_USER, Permission.VIEW.getValue())){
//        	Util.redirectPage("access_denied.xhtml");
//        	return;
//        }
        if(!getSession().isAdmin()){
        	Util.redirectPage("access_denied.xhtml");
        	return;
        }
        System.out.println("End Init UserController.......................................................");
    }
    public void createInstance(){
        selected = new User();
    }
    public void resetForm(){
        createInstance();
        getSelectedGroups().clear();
        
    }
    public void resetSearchForm(){
        searchName = searchUsername = searchEmail = "";
        searchGender = -1;
        
    }
    public void cancelForm(){
    	createInstance();
    	getSelectedGroups().clear();
    	getSelectedList().clear();
    }
    
    public void search(){
        if(keyword != null){
           model = getUserService().find(".*"+keyword.trim()+".*");
        }
    }
    public void searchAd(){
        model = getUserService().find(searchUsername, searchName, searchEmail,searchGender);
    }
    public void removeUser(){
        try {
//        	if(!getSession().ifGranted(Constant.FUNC_USER, Permission.DELETE.getValue())){
//            	Util.showWarn("access_denied");
//            	return;
//            }
            if(deleteItem != null){
            	if(deleteItem.getId().equals(getSelected().getId())){
            		resetForm();
            	}
                model.remove(deleteItem);
                getUserService().delete(deleteItem);
                Util.showInfo("remove_sussess");
                selected = null;
            }else{
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("remove_failed");
            e.printStackTrace();
            
        }
    }
    public void removeSelectedUser(){
        try {
//        	if(!getSession().ifGranted(Constant.FUNC_USER, Permission.DELETE.getValue())){
//            	Util.showWarn("access_denied");
//            	return;
//            }
            if(selectedList != null && selectedList.size() > 0){
            	if(selectedList.contains(selected)){
            		resetForm();
            	}
                model.removeAll(selectedList);
                getUserService().deleteMultiple(selectedList);
                Util.showInfo("remove_sussess");
                selectedList.clear();
            }else{
                Util.showInfo("not_select");
            }
        } catch (Exception e) {
            Util.showError("remove_failed");
            e.printStackTrace();
            
        }
    }
   

   
    
   
    private void loadUsers(){
        model = getUserService().findAllNormalUser();
    }
    public void onRowSelect(SelectEvent event) {
    	selected = ((User) event.getObject());
    	getSelectedGroups().clear();
    	for (RelUserGroup rug : selected.getGroups()) {
			getSelectedGroups().add(rug.getGroup().getCode());
		}
    }
 
    public void onRowUnselect(UnselectEvent event) {
    	getSelectedGroups().clear();
//    	User user = (User)event.getObject();
    }
   
    
	public List<User> getModel() {
		if(model == null){
            loadUsers();
        }
		return model;
	}
	public void setModel(List<User> model) {
		this.model = model;
	}
	public List<User> getSelectedList() {
		if(selectedList == null){
			selectedList = new ArrayList<User>();
		}
		return selectedList;
	}
	public void setSelectedList(List<User> selectedList) {
		this.selectedList = selectedList;
	}
	public User getSelected() {
		if(selected == null){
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
		if(groups == null){
			groups = getGroupService().findAll();
		}
		return groups;
	}
	public void setGroups(List<Group> groups) {
		this.groups = groups;
	}
	public List<String> getSelectedGroups() {
		if(selectedGroups == null){
			selectedGroups = new ArrayList<String>();
		}
		return selectedGroups;
	}
	public void setSelectedGroups(List<String> selectedGroups) {
		this.selectedGroups = selectedGroups;
	}
	public Integer getSearchGender() {
		return searchGender;
	}
	public void setSearchGender(Integer searchGender) {
		this.searchGender = searchGender;
	}
	
	
	
	
    
}
