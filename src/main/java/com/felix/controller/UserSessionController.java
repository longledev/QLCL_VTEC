package com.felix.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import com.felix.domain.User;
import com.felix.web.utils.Util;

@ManagedBean(name = "userSession")
@SessionScoped
public class UserSessionController extends BaseController {

    private static final long serialVersionUID = 2428552202125281265L;
    private transient int unread;
    private Locale locale;
    private boolean loggedIn;
    private boolean admin;
    private boolean system;
    private User user;
    private String token;
    private String originalURL;

    @PostConstruct
    public void init() {
        locale = new Locale("vi_vn");
        FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);
//        locale = FacesContext.getCurrentInstance().getExternalContext().getRequestLocale();
        count();
    }

    public void recordOriginalURL(String originalURL) {
        try {
            this.setOriginalURL(originalURL);
            HttpSession ses = Util.getSession();
            HttpServletRequest req = Util.getRequest();
            if (ses == null || ses.getAttribute("username") == null) {
                String requestURI = req.getRequestURI();
                String queryString = req.getQueryString();
                if (queryString != null && !queryString.trim().isEmpty()) {
                    requestURI += "?" + queryString;
                }
                String encodedURL = URLEncoder.encode(requestURI, "UTF-8");
                FacesContext.getCurrentInstance().getExternalContext().redirect(req.getContextPath() + "/login.xhtml?originalURL=" + encodedURL);
            }

        } catch (IOException ex) {
            System.out.println("UserSessionController - Exception: " + ex.toString());

        }
    }

    public String logout() {
        HttpSession session = Util.getSession();
        session.invalidate();
        return "/login.xhtml?faces-redirect=true";
    }

    /**
     * @return the loggedIn
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }

    public String username() {
        return Util.getUserName();
    }

    public Long userid() {
        return Util.getUserId();
    }

    public void onTimeout2() {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "BOOM", null));
    }

    public void initReminds() {
    }

    public String toTimes(Date current) {
        if (current != null) {
            return Util.toDuration(new Date().getTime() - current.getTime());
        } else {
            return "";
        }
    }

    public void refetchNotify() {
//    	if(username() != null) {
//    		notifies = getRemindService().findNewNotifyByUser(username());
//			count();
//    		
//    	}

    }
//    public boolean ifNoneGranted(Integer role, String... functionCodes) {
//    	boolean isAuthorized = false;
//		for (String code : functionCodes) {
//			if(ifGranted(code, role)){
//				isAuthorized = false;
//				break;
//			}else{
//				isAuthorized = true;
//                
//			}
//		}
//        return isAuthorized;
//    }

    /**
     * @param loggedIn the loggedIn to set
     */
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    /**
     * @return the originalURL
     */
    public String getOriginalURL() {
        return originalURL;
    }

    /**
     * @param originalURL the originalURL to set
     */
    public void setOriginalURL(String originalURL) {
        this.originalURL = originalURL;
    }

    public Locale getLocale() {
        return locale;
    }

    public String getLanguage() {
//    	System.out.println(locale.getLanguage());
        return locale.getLanguage();
    }

    public void setLanguage(String language) {
        locale = new Locale(language);
        FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public boolean isSystem() {
        return system;
    }

    public void setSystem(boolean system) {
        this.system = system;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    public String getToken() {
        token = getAppConfig().getToken();
        return token;
    }


    public void count() {
//        if (StringUtils.isNotBlank(username())) {
//            unread = getRemindService().countNotifyByUser(username());
//        }
    }


    public int getUnread() {
        return unread;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

}
