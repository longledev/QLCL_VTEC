package com.felix.domain;

import java.io.Serializable;
import java.util.Date;
import org.springframework.data.neo4j.annotation.GraphProperty;
import org.springframework.data.neo4j.annotation.NodeEntity;

@NodeEntity
public class AutoNotify extends AbstractEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /* private declare property */
    private String smsContent;     // Noi dung tin nhan
    private String mailContent;     // Noi dung gui mail
    private String emails;          // Danh sach mail nhan thong bao
    private String phones;          // Danh sach so dien thoai nhan thong bao SMS
    private boolean sent;           // true : da gui; false chua gui
    @GraphProperty(propertyType = Long.class)
    private Date notifyDate;      // Ngay gui thong bao    

    public AutoNotify() {
    }

    public String getSmsContent() {
        return smsContent;
    }

    public void setSmsContent(String smsContent) {
        this.smsContent = smsContent;
    }

    public String getMailContent() {
        return mailContent;
    }

    public void setMailContent(String mailContent) {
        this.mailContent = mailContent;
    }

    public String getEmails() {
        return emails;
    }

    public void setEmails(String emails) {
        this.emails = emails;
    }

    public String getPhones() {
        return phones;
    }

    public void setPhones(String phones) {
        this.phones = phones;
    }

    public Date getNotifyDate() {
        return notifyDate;
    }

    public void setNotifyDate(Date notifyDate) {
        this.notifyDate = notifyDate;
    }

    public boolean isSent() {
        return sent;
    }

    public void setSent(boolean sent) {
        this.sent = sent;
    }

}
