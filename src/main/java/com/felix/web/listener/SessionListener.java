package com.felix.web.listener;

import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import com.sun.faces.application.view.ViewScopeManager;

public class SessionListener implements HttpSessionListener{
	private static int totalActiveSessions;
	public static int getTotalActiveSession(){
		return totalActiveSessions;
	  }
	public void sessionCreated(HttpSessionEvent se) {
		totalActiveSessions++;
		System.out.println("sessionCreated - add one session into counter");
		HttpSession session = se.getSession();
		session.setAttribute(ViewScopeManager.ACTIVE_VIEW_MAPS_SIZE, 2);
	}

	public void sessionDestroyed(HttpSessionEvent se) {
		totalActiveSessions--;
		System.out.println("sessionDestroyed - deduct one session from counter");
	}

}
