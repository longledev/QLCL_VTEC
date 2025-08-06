/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.controller;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;

import com.felix.domain.Setting;
import com.felix.web.utils.Util;

import javax.faces.bean.ApplicationScoped;


/**
 *
 * @author iesvn17
 */
@ApplicationScoped
@ManagedBean(name = "settingController")
public class SettingController extends BaseController implements Serializable{
	
    /**
	 * 
	 */
	private static final long serialVersionUID = 6317857751732587353L;
	/**
	 * 
	 */
	
	
	private Setting selected;
    private Setting deleteItem;
    private boolean edit;
    //Search Field
    private String keyword;
    private String searchName;
    private String searchCode;
    @PostConstruct
    public void init(){
        System.out.println("Start Init SettingController.......................................................");
      //check access
//        if(!getSession().ifGranted(Constant.FUNC_USER, Permission.VIEW.getValue())){
//        	Util.redirectPage("access_denied.xhtml");
//        	return;
//        }
    	selected = getSettingService().findByCode("SETTING");
    	if(selected != null){
        	setEdit(true);
    	}
        	
        System.out.println("End Init SettingController.......................................................");
    }
    public void createInstance(){
        selected = new Setting(); 
        selected.setCode("SETTING");
    }
    public void resetForm(){
        createInstance();
        edit = false;
        
    }
    public void resetSearchForm(){
        searchName = searchCode = "";
        
    }
    public void cancelForm(){
    	createInstance();
    	edit = false;
    }
    
    public void addSetting(){
        try {
//        	if(!getSession().ifGranted(Constant.FUNC_USER, Permission.ADD.getValue())){
//            	Util.showWarn("access_denied");
//            	return;
//            }
            if(selected != null){
                selected = getSettingService().save(selected);
//                model.add(selected);
                Util.showInfo("add_sussess");
//                createInstance();
            }else{
                Util.showInfo("not_select");
            }
        } catch (Exception e) {
            Util.showError("add_failed");
            e.printStackTrace();
            
        }
    }
   
	public void updateSetting(){
        try {
//        	if(!getSession().ifGranted(Constant.FUNC_USER, Permission.EDIT.getValue())){
//            	Util.showWarn("access_denied");
//            	return;
//            }
            if(selected != null){
//            	model.remove(selected);
                selected = getSettingService().save(selected);
//                model.add(selected);
                Util.showInfo("update_sussess");
            }else{
                Util.showInfo("not_existed");
            }
        } catch (Exception e) {
            Util.showError("update_failed");
            e.printStackTrace();
            
        }
    }
	

   
    /**
     * @return the edit
     */
    public boolean isEdit() {
        return edit;
    }

    /**
     * @param edit the edit to set
     */
    public void setEdit(boolean edit) {
        this.edit = edit;
    }
    
    
    
	
	public Setting getSelected() {
		if(selected == null){
			selected = new Setting();
			selected.setCode("SETTING");
		}
		return selected;
	}
	public void setSelected(Setting selected) {
		this.selected = selected;
	}
	public Setting getDeleteItem() {
		return deleteItem;
	}
	public void setDeleteItem(Setting deleteItem) {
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
	public String getSearchCode() {
		return searchCode;
	}
	public void setSearchCode(String searchCode) {
		this.searchCode = searchCode;
	}
	
	
	
	
    
}
