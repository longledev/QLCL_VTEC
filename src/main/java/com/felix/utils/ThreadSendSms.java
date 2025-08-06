package com.felix.utils;

import java.util.Map;

import com.felix.web.utils.SpringJSFUtil;

public class ThreadSendSms implements Runnable {	
	private Map<String,Object> mapData;
	private String apiUrl;
	private String key;
	public ThreadSendSms(String apiUrl,String key, Map<String,Object> mapData) {
		super();
		this.apiUrl = apiUrl;
		this.mapData = mapData;
		this.key = key;
	}
	@Override
    public void run() {
		if(mapData != null && !mapData.isEmpty() && apiUrl != null && !apiUrl.isEmpty()) {
			
			try {
				SpringJSFUtil.doPost(apiUrl, mapData,key);
			} catch(Exception ex) {
				
			}
		}
	}
	public Map<String, Object> getMapData() {
		return mapData;
	}
	public void setMapData(Map<String, Object> mapData) {
		this.mapData = mapData;
	}
	public String getApiUrl() {
		return apiUrl;
	}
	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	
}
