package com.felix.controller;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.primefaces.push.EventBus;
import org.primefaces.push.RemoteEndpoint;
import org.primefaces.push.annotation.OnClose;
import org.primefaces.push.annotation.OnMessage;
import org.primefaces.push.annotation.OnOpen;
import org.primefaces.push.annotation.PathParam;
import org.primefaces.push.annotation.PushEndpoint;
import org.primefaces.push.impl.JSONDecoder;
import org.primefaces.push.impl.JSONEncoder;

@PushEndpoint("/notify")
public class NotifyResource {
	private static final Logger logger = Logger.getLogger("com.felix.controller.NotifyResource");
	@OnOpen
	public void onOpen(RemoteEndpoint r, EventBus eventBus) {
	    logger.log(Level.INFO, "NotifyResource.onOpen endpoint: {0}", 
	            new Object[]{r});
	}

	@OnClose
	public void onClose(RemoteEndpoint r, EventBus eventBus) {
	    logger.log(Level.INFO, "NotifyResource.onClose endpoint: {0}", 
	            new Object[]{r});
	}

	@OnMessage(decoders = JSONDecoder.class,encoders = {JSONEncoder.class})
	public String onMessage(String message) {
	    logger.log(Level.INFO, "data: {0}",message);
	    return message;
	}
		

}
