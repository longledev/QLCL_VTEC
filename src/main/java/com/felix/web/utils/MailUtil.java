package com.felix.web.utils;

import java.util.ArrayList;
import java.util.List;

import javax.mail.internet.InternetAddress;

import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;

public class MailUtil {
	private static final boolean MAIL_SMTP_AUTH = true;
    //private static final boolean MAIL_SMTP_ENABLE = true;
    private static final String MAIL_SMTP_HOST = "smtp.gmail.com";
    private static final String MAIL_SMTP_PASSWORD = "Felix!2014";
    private static final Integer MAIL_SMTP_PORT = 587;
    private static final boolean MAIL_SMTP_STARTTLS_ENABLE = true;
    private static final String MAIL_SMTP_USER = "noreply@felixvn.com";
    
    
    
    public static void sendMail(String mailTo, String mailCC, String mailBCC, String mailContent, String mailSubject) {        
        try {
                List<InternetAddress> emailReceiveList = null;
                List<InternetAddress> emailCCList =  null;
                List<InternetAddress> emailBCCList =  null;
                if(mailTo != null && !mailTo.trim().isEmpty()) {
                        emailReceiveList =  createMailList(mailTo);
                }
                if(mailCC != null && !mailCC.trim().isEmpty()) {
                        emailCCList =  createMailList(mailCC);
                }
                if(mailBCC != null && !mailBCC.trim().isEmpty()) {
                        emailBCCList =  createMailList(mailBCC);
                }

                final HtmlEmail email = newEmail(mailSubject, mailContent);
                
                
                if(emailReceiveList != null ) { email.setTo(emailReceiveList); }
                if (emailCCList != null ) { email.setCc(emailCCList); }
                if (emailBCCList != null ) { email.setBcc(emailBCCList); }
                if(emailReceiveList != null || emailCCList != null  || emailBCCList != null) {
                        email.send();
                }
        } catch (final EmailException e) {
                e.printStackTrace();
        }
    }
    
    private static List<InternetAddress> createMailList(String strMail) {
            List<InternetAddress> emailList = new ArrayList<InternetAddress>();	
            String[] arrEmail = strMail.split(",");
            if(arrEmail.length > 0) {
                try {
                    for(int i = 0; i < arrEmail.length; i++ ) {
                        if(!arrEmail[i].isEmpty()) {
                                emailList.add(new InternetAddress(arrEmail[i].trim()));
                        }
                    }
                }catch(Exception ex) {
                        ex.printStackTrace();
                }
            }	
            return emailList;
    }
    private static HtmlEmail newEmail(final String subject, final String message)
			throws EmailException {
        final HtmlEmail email = new HtmlEmail();
        // email.setDebug(true);
        email.setHostName(MAIL_SMTP_HOST);
        email.setSmtpPort(MAIL_SMTP_PORT);
        if (MAIL_SMTP_AUTH) {
                email.setAuthentication(MAIL_SMTP_USER, MAIL_SMTP_PASSWORD);
        }
        email.setSSL(MAIL_SMTP_STARTTLS_ENABLE);
        email.setFrom(MAIL_SMTP_USER);		
        email.setCharset("utf-8");
        email.setBoolHasAttachments(false);
        email.setSubject(subject);
        email.setHtmlMsg(message);
        return email;
    }
    public static void main(String[] args) {
		MailUtil.sendMail("hoanhhv84@gmail.com", null, null, "test content", "test 1");
	}
}
