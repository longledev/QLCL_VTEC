package com.felix.service;

import java.util.List;
import java.util.Map;

import com.felix.domain.AutoNotify;

public interface AutoNotifyService extends GenericService<AutoNotify> { 
	public List<AutoNotify> findAllByConsumer(Long consumerId);
	public List<AutoNotify> findForSchedule(Long from, Long to);
	
}
