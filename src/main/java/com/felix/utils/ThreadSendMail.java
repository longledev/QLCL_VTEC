package com.felix.utils;

import org.json.JSONArray;
import org.json.JSONObject;
import com.felix.service.impl.MailService;

public class ThreadSendMail implements Runnable {
	private MailService mailService;
	private JSONArray arrMails;
	public ThreadSendMail(MailService mailService, JSONArray arrMails) {
		super();
		this.mailService = mailService;
		this.arrMails = arrMails;
	}
	@Override
    public void run() {
		if(arrMails != null && arrMails.length() > 0 && mailService != null) {
			try {
				for(int i=0; i < arrMails.length(); i++) {
					JSONObject obj = arrMails.getJSONObject(i);
					mailService.sendMail(obj.optString("mailTo"), obj.optString("mailCC"), obj.optString("mailBCC"), obj.optString("mailContent"), obj.optString("mailSubject"));
				}
			} catch(Exception ex) {
				
			}
		}
	}
	public MailService getMailService() {
		return mailService;
	}
	public void setMailService(MailService mailService) {
		this.mailService = mailService;
	}
	public JSONArray getArrMails() {
		return arrMails;
	}
	public void setArrMails(JSONArray arrMails) {
		this.arrMails = arrMails;
	}
	
}
