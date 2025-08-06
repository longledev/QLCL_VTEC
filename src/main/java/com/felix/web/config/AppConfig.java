/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.web.config;
import org.springframework.beans.factory.annotation.Value;

/**
 *
 * @author hoanh.hv
 */
public class AppConfig {
	@Value("#{applicationProps['cpm.ip']}")
    private String cpmIp;
	@Value("#{applicationProps['pbx.connect']}")
    private boolean pbxConnect;
	@Value("#{applicationProps['pbx.server']}")
    private String pbxServer;
    @Value("#{applicationProps['pbx.username']}")
    private String pbxUsername;
    @Value("#{applicationProps['pbx.password']}")
    private String pbxPassword;
    @Value("#{applicationProps['cron.expression']}")
    private String expression;
    @Value("#{applicationProps['cron.auto_notify']}")
    private String cronNotify;
    @Value("#{applicationProps['cron.remind']}")
    private String cronRemind;
    @Value("#{applicationProps['cron.pbx.connect']}")
    private String cronPbxConnect;
    @Value("#{applicationProps['app.name']}")
    private String appName;
    @Value("#{applicationProps['server.ip']}")
    private String serverIp;
    @Value("#{applicationProps['server.port']}")
    private String serverPort;
    private String token;
	public String getPbxServer() {
		return pbxServer;
	}
	public void setPbxServer(String pbxServer) {
		this.pbxServer = pbxServer;
	}
	public String getPbxUsername() {
		return pbxUsername;
	}
	public void setPbxUsername(String pbxUsername) {
		this.pbxUsername = pbxUsername;
	}
	public String getPbxPassword() {
		return pbxPassword;
	}
	public void setPbxPassword(String pbxPassword) {
		this.pbxPassword = pbxPassword;
	}
	public String getExpression() {
		return expression;
	}
	public void setExpression(String expression) {
		this.expression = expression;
	}
	public String getCronNotify() {
		return cronNotify;
	}
	public void setCronNotify(String cronNotify) {
		this.cronNotify = cronNotify;
	}
	public String getCronRemind() {
		return cronRemind;
	}
	public void setCronRemind(String cronRemind) {
		this.cronRemind = cronRemind;
	}
	
	public String getCronPbxConnect() {
		return cronPbxConnect;
	}
	public void setCronPbxConnect(String cronPbxConnect) {
		this.cronPbxConnect = cronPbxConnect;
	}
	public String getServerIp() {
		return serverIp;
	}
	public void setServerIp(String serverIp) {
		this.serverIp = serverIp;
	}
	public String getServerPort() {
		return serverPort;
	}
	public void setServerPort(String serverPort) {
		this.serverPort = serverPort;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getCpmIp() {
		return cpmIp;
	}
	public void setCpmIp(String cpmIp) {
		this.cpmIp = cpmIp;
	}
	public boolean isPbxConnect() {
		return pbxConnect;
	}
	public void setPbxConnect(boolean pbxConnect) {
		this.pbxConnect = pbxConnect;
	}
	public String getAppName() {
		return appName;
	}
	public void setAppName(String appName) {
		this.appName = appName;
	}
	
    
    
    
}
