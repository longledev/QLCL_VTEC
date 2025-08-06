package com.felix.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.codec.digest.DigestUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.felix.domain.AutoNotify;
import com.felix.domain.Setting;
import com.felix.service.AutoNotifyService;
import com.felix.service.SettingService;
import com.felix.service.SupplierService;
import com.felix.utils.Constant;
import com.felix.utils.ThreadSendMail;
import com.felix.utils.ThreadSendSms;
import com.felix.utils.Utility;
import com.felix.web.config.AppConfig;
import com.felix.web.utils.PostUtil;

@Service
public class ScheduleService {

    @Autowired
    MailService mailService;
    @Autowired
    SettingService settingService;
    @Autowired
    AppConfig appConfig;
    @Autowired
    AutoNotifyService autoNotifyService;
    @Autowired
    SupplierService supplierService;

    @Autowired
    public void syncData() {
//        try {
//            Setting setting = settingService.findByCode(Constant.SETTING_CODE);
//            if (setting == null) {
//                setting = new Setting();
//                setting.setCode(Constant.SETTING_CODE);
//            }
////			Calendar cal = Calendar.getInstance();
//            Long from = setting.getSyncDate() != null ? setting.getSyncDate().getTime() : null;
//            Long to = new Date().getTime();
//            Map<String, Object> params = new HashMap<>();
//            if (from != null) {
//                params.put("from", from);
//            }
//            params.put("to", to);
//            params.put("token", "2222222222222222333333####@@@@");
//            params.put("supplierCode", Constant.SUPPLIER_CODE);
//            System.out.println("link:" + appConfig.getCpmIp() + "retrieveWarrantyNoteServlet");
//            JSONObject obj = SpringJSFUtil.doGet(appConfig.getCpmIp() + "retrieveWarrantyNoteServlet", params);
//            if (obj != null && obj.optString("status").equals("success")) {
//                setting.setSyncDate(new Date(to));
//                settingService.save(setting);
//                System.out.println("Schedule is successfully");
//            } else {
//                System.out.println("Schedule failed: " + obj);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
    }

    public void checkConnect() {
//        if (appConfig.isPbxConnect()) {
//            System.out.println("System reconnect to PBX.............");
//            String url = appConfig.getPbxServer() + "/api/v1.0.4";
//            Setting setting = settingService.findByCode(Constant.SETTING_CODE);
//            if (setting == null) {
//                setting = new Setting();
//                setting.setCode(Constant.SETTING_CODE);
//            }
//            if (setting.getPbxToken() != null) {
////    		/heartbeat
//                Map<String, Object> params = new HashMap<String, Object>();
////        	params.put("ipaddr", appConfig.getServerIp());
//                params.put("port", appConfig.getServerPort());
//                params.put("url", appConfig.getAppName() + "/reportServlet");
//                params.put("urlflag", "1");
//                JSONObject result = PostUtil.doPost(url + "/heartbeat?token=" + setting.getPbxToken(), params);
//                if (!"Success".equals(result.optString("status"))) {
//                    //relogin
//                    loginPBX(setting, url);
//                }
//            } else {
//                loginPBX(setting, url);
//            }
//            appConfig.setToken(setting.getPbxToken());
//
//            System.out.println("System reconnect to PBX.............OK");
//        }
    }

    private void loginPBX(Setting setting, String url) {
        url += "/login";
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("username", appConfig.getPbxUsername());
        params.put("password", DigestUtils.md5Hex(appConfig.getPbxPassword()));
        params.put("version", "1.0.2");
        params.put("port", appConfig.getServerPort());
        params.put("url", appConfig.getAppName() + "/reportServlet");
        params.put("urlflag", "1");
        JSONObject result = PostUtil.doPost(url, params);
        if ("Success".equals(result.optString("status"))) {
            setting.setPbxToken(result.optString("token"));

        } else {
            setting.setPbxToken(null);
            System.out.println("Login PBX failed..." + result.toString());
        }
        settingService.save(setting);
    }

    public void sendAutoNotify() {
        List<AutoNotify> notifies = autoNotifyService.findForSchedule(Utility.getStartOfDay(new Date()).getTime(), Utility.getEndOfDay(new Date()).getTime());
        if (!notifies.isEmpty()) {
            JSONArray arrMails = new JSONArray();
            JSONArray arrSMSs = new JSONArray();
            for (AutoNotify each : notifies) {
//                if (each.getConsumer() != null) {
//                    try {
//                        if (each.getConsumer().getEmail() != null && !each.getConsumer().getEmail().isEmpty()
//                                && each.getMailContent() != null && !each.getMailContent().isEmpty()) {
//                            JSONObject objMail = new JSONObject();
//                            objMail.put("mailTo", each.getConsumer().getEmail().trim())
//                                    .put("mailCC", "")
//                                    .put("mailBCC", "")
//                                    .put("mailContent", each.getMailContent().trim())
//                                    .put("mailSubject", "Chăm sóc khách hàng");
//                            arrMails.put(objMail);
//                            //mailService.sendMail(each.getConsumer().getEmail().trim(), null, null, each.getMailContent(), "Chăm sóc khách hàng");
//                        }
//                        if (each.getConsumer().getPhone() != null && !each.getConsumer().getPhone().isEmpty()
//                                && each.getSmsContent() != null && !each.getSmsContent().isEmpty()) {
//                            JSONObject objSms = new JSONObject();
//                            objSms.put("phone", each.getConsumer().getPhone())
//                                    .put("content", Utility.stripVN(each.getSmsContent().trim()));
//                            arrSMSs.put(objSms);
//                        }
//                    } catch (Exception ex) {
//                        ex.printStackTrace();
//                    }
//                }
                each.setSent(true);
            }
            autoNotifyService.save(notifies);
            if (arrMails.length() > 0) {
                new Thread(new ThreadSendMail(mailService, arrMails)).start();
            }
            if (arrSMSs.length() > 0) {

                String url = Constant.FELIXCORE_URL + "cpmNotifyMaintenanceServlet";
                Map<String, Object> mapData = new HashMap<String, Object>();
                mapData.put("token", Constant.TOKEN_API);
                mapData.put("notifys", arrSMSs);
                //json.put("smsBrandName","YOKOHAMA");
                mapData.put("supplierCode", Constant.SUPPLIER_CODE);
                new Thread(new ThreadSendSms(url, "json", mapData)).start();

            }
        }

    }

}
