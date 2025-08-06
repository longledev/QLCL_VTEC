package com.felix.controller;

import java.io.IOException;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.faces.context.ExternalContext;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.felix.domain.User;
import com.felix.web.utils.CookieUtils;
import com.felix.web.utils.Util;

@RequestScoped
@ManagedBean(name = "loginBean")
public class LoginController extends BaseController {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);

    @ManagedProperty(value = "#{userSession}")
    private UserSessionController userSession;

    private String originalURL;
    private String username;
    private String password;
    private boolean remember;

    @PostConstruct
    public void init() {
        loadRememberedUser();
        resolveOriginalURL();
    }

    public void login() {
        try {
            User user = getUserService().loginUsername(username);
            if (isValidUser(user, password)) {
                startUserSession(user);
                handleRememberCookies();
                redirectToOriginalURL();
            } else {
                Util.showError("login_failed");
            }
        } catch (IOException e) {
            logger.error("LOGIN ERROR: ", e);
            Util.showError("login_failed");
        }
    }

    private boolean isValidUser(User user, String rawPassword) {
        return user != null && BCrypt.checkpw(rawPassword, user.getPassword());
    }

    private void startUserSession(User user) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);

        userSession.setLoggedIn(true);
        userSession.setAdmin(user.isAdmin());
        userSession.setSystem(user.isSystem());
        userSession.setUser(user);
        userSession.initReminds();

        session.setAttribute("username", user.getCode());
        session.setAttribute("userid", user.getId());
    }

    private void handleRememberCookies() {
        HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
        if (remember) {
            CookieUtils.addSecureCookie(response, "btuser", username, 3600);
            CookieUtils.addSecureCookie(response, "btremember", "true", 3600);
        } else {
            CookieUtils.removeCookie(response, "btuser");
            CookieUtils.removeCookie(response, "btremember");
        }
    }

    private void loadRememberedUser() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        this.username = CookieUtils.getCookieValue(request, "btuser");
        String rememberFlag = CookieUtils.getCookieValue(request, "btremember");
        this.remember = "true".equalsIgnoreCase(rememberFlag);

        if (!remember) {
            this.username = null;
            this.password = null;
        }
    }

    private void redirectToOriginalURL() throws IOException {
        FacesContext.getCurrentInstance().getExternalContext().redirect(originalURL);
    }

    private void resolveOriginalURL() {
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
        String forwardedRequestURI = (String) externalContext.getRequestMap().get(RequestDispatcher.FORWARD_REQUEST_URI);

        if ((this.originalURL = request.getParameter("originalURL")) != null) {
            return;
        }

        if (forwardedRequestURI == null) {
            this.originalURL = getUserSession().getOriginalURL();
            if (this.originalURL == null) {
                this.originalURL = request.getContextPath() + "/index.xhtml";
            }
        } else {
            this.originalURL = forwardedRequestURI;
            String originalQuery = (String) externalContext.getRequestMap().get(RequestDispatcher.FORWARD_QUERY_STRING);
            if (originalQuery != null && !originalQuery.trim().isEmpty()) {
                this.originalURL += "?" + originalQuery;
            }
        }
    }

    // Getters and Setters
    public UserSessionController getUserSession() {
        return userSession;
    }

    public void setUserSession(UserSessionController userSession) {
        this.userSession = userSession;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isRemember() {
        return remember;
    }

    public void setRemember(boolean remember) {
        this.remember = remember;
    }
}
