/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.web.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONArray;
import org.json.JSONObject;
import org.primefaces.context.RequestContext;

/**
 *
 * @author iesvn17
 */
public class Util {
    public static HttpSession getSession() {
        return (HttpSession) FacesContext.
                getCurrentInstance().
                getExternalContext().
                getSession(false);
    }

    public static HttpServletRequest getRequest() {
        return (HttpServletRequest) FacesContext.
                getCurrentInstance().
                getExternalContext().getRequest();
    }
    public static HttpServletResponse getResponse() {
        return (HttpServletResponse) FacesContext.
                getCurrentInstance().
                getExternalContext().getResponse();
    }
    public static  void setFlashAttribute(String key,Object value){
        FacesContext.getCurrentInstance().getExternalContext().getFlash()
                .put(key, value);
    }
    public static Object getFashAttribute(String key){
        return FacesContext.getCurrentInstance().getExternalContext().getFlash().get(key);
    }
    public static String getRequestParam(String key){
        return FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(key);
    }

    public static String getUserName() {
        HttpSession session = getSession();
        if(session != null && session.getAttribute("username") != null) {
        	return session.getAttribute("username").toString();
        }else {
        	return null;
        }
    }
    public static String getExtension() {
        HttpSession session = getSession();
        if(session != null && session.getAttribute("extension") != null) {
        	return session.getAttribute("extension").toString();
        }else {
        	return null;
        }
    }
    public static void execute(String functions){
    	RequestContext.getCurrentInstance().execute(functions);
    }
    public static String getPassword() {        
        HttpSession session = getSession();
        if(session != null && session.getAttribute("password") != null) {
        	return session.getAttribute("password").toString();
        }else {
        	return null;
        }
    }
    public static String getSupplierCode() {
        HttpSession session = getSession();
        if(session != null) {
        	return (String)session.getAttribute("suppliercode");
        }else {
        	return null;
        }
    }
    public static Long getUserId() {
        HttpSession session = getSession();
        if (session != null) {
            return (Long) session.getAttribute("userid");
        } else {
            return null;
        }
    }
    public static String getURLWithContextPath(HttpServletRequest request) {
  	   return request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
  	}
//    public static boolean ifGranted(Integer role) {
//        HttpSession session = getSession();
//        return role.equals(session.getAttribute("role"));
//    }
//
//    public static boolean ifAllGranted(Integer... values) {
//        boolean isAuthorized = false;
//
//        for (Integer role : values) {
//            if (ifGranted(role)) {
//                isAuthorized = true;
//            } else {
//                isAuthorized = false;
//                break;
//            }
//        }
//
//        return isAuthorized;
//    }
//
//    public static boolean ifAnyGranted(Integer... values) {
//        boolean isAuthorized = false;
//
//        for (Integer role : values) {
//            if (ifGranted(role)) {
//                isAuthorized = true;
//                break;
//            }
//        }
//
//        return isAuthorized;
//    }
//
//    public static boolean ifNoneGranted(Integer... values) {
//        boolean isAuthorized = false;
//
//        for (Integer role : values) {
//            if (ifGranted(role)) {
//                isAuthorized = false;
//                break;
//            } else {
//                isAuthorized = true;
//            }
//        }
//
//        return isAuthorized;
//    }
    public static void showMessage(String message,Severity sev) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(null, new FacesMessage(sev, message, null));
    }
    public static String getMessage(String key, Object... params){
        return MessageFormat.format(MessageUtility.get().getString(key), params);
    }
    public static void showMessage(Severity severity, String key) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(null, new FacesMessage(severity, MessageUtility.get()
                .getString(key), null));
    }

    private static void showMessage(Severity severity, String key, Object... params) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(null, new FacesMessage(severity, MessageFormat.format(MessageUtility.get().getString(key), params) , null));
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     */
    public static void showWarn(String key) {
        showMessage(FacesMessage.SEVERITY_WARN, key);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     * @param param - String
     */
    public static void showWarn(String key, Object... param) {
        showMessage(FacesMessage.SEVERITY_WARN, key, param);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     */
    public static void showInfo(String key) {
        showMessage(FacesMessage.SEVERITY_INFO, key);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     * @param param - String
     */
    public static void showInfo(String key, Object... param) {
        showMessage(FacesMessage.SEVERITY_INFO, key, param);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     */
    public static void showError(String key) {
        showMessage(FacesMessage.SEVERITY_ERROR, key);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     * @param param - String
     */
    public static void showError(String key, Object... param) {
        showMessage(FacesMessage.SEVERITY_ERROR, key, param);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     */
    public static void showFatal(String key) {
        showMessage(FacesMessage.SEVERITY_FATAL, key);
    }

    /**
     * Method get message and show in faces
     *
     * @param key - String
     * @param param - String
     */
    public static void showFatal(String key, Object... param) {
        showMessage(FacesMessage.SEVERITY_FATAL, key, param);
    }
    
    public static String getFileExt(String fileName) {
		return fileName.split("\\.(?=[^\\.]+$)")[1];
	}
    public static JSONObject sendVTV(String url) throws Exception {
		JSONObject result = null;
		try {
			URL obj = new URL(url);
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();
			// optional default is GET
			con.setRequestMethod("GET");
//			con.setRequestProperty("content-Type", value);
			//add request header
			con.setRequestProperty("User-Agent", "Mozilla/5.0");
			con.setRequestProperty("Accept-Charset", "UTF-8");
			int responseCode = con.getResponseCode();
			System.out.println("\nSending 'GET' request to URL : " + url);
			System.out.println("Response Code : " + responseCode);
	 
			BufferedReader in = new BufferedReader(
			        new InputStreamReader(con.getInputStream(),"UTF-8"));
			String inputLine;
			StringBuffer response = new StringBuffer();
	 
			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();
			//print result
			result = new JSONObject(response.toString());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
 
	}
 
 public static JSONArray sendGetVTV(String url) throws Exception {
	 	JSONArray result = null;
		try {
			URL obj = new URL(url);
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();
			// optional default is GET
			con.setRequestMethod("GET");
			con.setRequestProperty("Accept-Charset", "UTF-8");
			//add request header
			con.setRequestProperty("User-Agent", "Mozilla/5.0");
	 
			int responseCode = con.getResponseCode();
			System.out.println("\nSending 'GET' request to URL : " + url);
			System.out.println("Response Code : " + responseCode);
	 
			BufferedReader in = new BufferedReader(
			        new InputStreamReader(con.getInputStream(),"UTF-8"));
			String inputLine;
			StringBuffer response = new StringBuffer();
	 
			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();
			//print result
			result = new JSONArray(response.toString());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
 
	}

 	
 	public static boolean hasContent(String s) {
		return s != null && !s.trim().isEmpty();
	}
 	
 	public static String toShortDate(Date d) {
		if (d == null) {
			return "";
		}
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		return formatter.format(d);
	}
 	public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
 	public static void redirectPage(String page){
 		try {
// 			getResponse().sendRedirect(page);
// 			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, page);
			System.out.println("Redirect:"+getRequest().getContextPath() + "/"+page);
 			FacesContext.getCurrentInstance().getExternalContext().redirect(getRequest().getContextPath() + "/"+page);
// 			FacesContext.getCurrentInstance().getExternalContext().dispatch(page);
 		} catch (IOException e) {
			e.printStackTrace();
		}
 	}
 	public static final List<Long> times = Arrays.asList(
 	        TimeUnit.DAYS.toMillis(365),
 	        TimeUnit.DAYS.toMillis(30),
 	        TimeUnit.DAYS.toMillis(1),
 	        TimeUnit.HOURS.toMillis(1),
 	        TimeUnit.MINUTES.toMillis(1),
 	        TimeUnit.SECONDS.toMillis(1) );
 	    public static final List<String> timesString = Arrays.asList("năm","tháng","ngày","giờ","phút","giây");
 	public static String toDuration(long duration) {

        StringBuilder res = new StringBuilder();
        for(int i=0;i< Util.times.size(); i++) {
            Long current = Util.times.get(i);
            long temp = duration/current;
            if(temp>0) {
                res.append(temp).append(" ").append( Util.timesString.get(i) ).append(" trước");
                break;
            }
        }
        if("".equals(res.toString()))
            return "0 giây trước";
        else
            return res.toString();
    }
}
