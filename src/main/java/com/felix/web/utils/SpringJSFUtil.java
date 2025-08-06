/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.web.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.protocol.HTTP;
import org.json.JSONArray;
import org.json.JSONObject;

import com.felix.service.impl.MailService;

/**
 *
 * @author iesvn17
 */
public class SpringJSFUtil {
    public static <T> T getBean(String beanName) {
        if (beanName == null) {
            return null;
        }
        return getValue("#{" + beanName + "}");
    }

    @SuppressWarnings("unchecked")
    private static <T> T getValue(String expression) {
        FacesContext context = FacesContext.getCurrentInstance();
        return (T) context.getApplication().evaluateExpressionGet(context,
                expression, Object.class);
    }
    public static int doPost(String url, Map<String,Object> data, String paramKey){
        int rs;
        HttpClient client = new DefaultHttpClient();
        HttpConnectionParams.setConnectionTimeout(client.getParams(), 20000); // Timeout
        HttpResponse response;
        try {
            HttpPost post = new HttpPost(url);
            post.setHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
            List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>(1);
            //nameValuePairs.add(new BasicNameValuePair("data", new JSONObject(data).toString()));
            nameValuePairs.add(new BasicNameValuePair(paramKey, new JSONObject(data).toString()));
            // MinhNN check connect server success or unsuccess
            HttpEntity httpEntity = new UrlEncodedFormEntity(nameValuePairs,HTTP.UTF_8);
            post.setEntity(httpEntity);
//            logger.info(MessageFormat.format("API URL : "+url+"	\nPOST: {0}", data.getJson()));
            response = client.execute(post);
            String resultString = null;
            /* Checking response */
            if (response != null) {
                InputStream instream = response.getEntity().getContent();
                // convert content stream to a String
                System.out.println("postJsonNotify--- resultString " + resultString);
//                logger.info("postJsonNotify--- resultString " + resultString);
                resultString = convertStreamToString(instream);
                System.out.println("postJsonNotify--- resultString convert" + resultString);
//                logger.info("postJsonNotify--- resultString convert" + resultString);
                instream.close();
                // Transform the String into a JSONObject
                JSONObject  result = new JSONObject(resultString);
                if("success".equals(result.get("status"))){
                    rs = 0;
                }else{
                    //return fail
                    rs = 1;
                }
            } else {
                System.out.println("postJson response null");
                rs = 2;
//                logger.info("postJson response null");
            }
            
        } catch(UnknownHostException e){
            rs = 3;
            e.printStackTrace();
        }catch(HttpHostConnectException ex){
            rs = 4;
            ex.printStackTrace();
        }catch (Exception e) {
            rs = 5;
            e.printStackTrace();
            
        }
            
        return rs;
    }
    public static JSONObject doGet(String url, Map<String,Object> data){
        JSONObject  result = null;
        System.out.println("post params " + data);
        HttpClient client = new DefaultHttpClient();
        HttpConnectionParams.setConnectionTimeout(client.getParams(), 20000); // Timeout
        HttpResponse response;
        try {
            HttpPost post = new HttpPost(url);
            post.setHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
            List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>(1);
            nameValuePairs.add(new BasicNameValuePair("data", new JSONObject(data).toString()));
            // MinhNN check connect server success or unsuccess
            HttpEntity httpEntity = new UrlEncodedFormEntity(nameValuePairs,HTTP.UTF_8);
            post.setEntity(httpEntity);
            response = client.execute(post);
            String resultString = null;
            /* Checking response */
            if (response != null) {
                InputStream instream = response.getEntity().getContent();
                // convert content stream to a String
                System.out.println("postJsonNotify--- resultString " + resultString);
//                logger.info("postJsonNotify--- resultString " + resultString);
                resultString = convertStreamToString(instream);
                System.out.println("postJsonNotify--- resultString convert" + resultString);
//                logger.info("postJsonNotify--- resultString convert" + resultString);
                instream.close();
                // Transform the String into a JSONObject
                result = new JSONObject(resultString);
            } else {
                System.out.println("postJson response null");
//                logger.info("postJson response null");
            }
            
        } catch(UnknownHostException e){
            e.printStackTrace();
        }catch(HttpHostConnectException ex){
            ex.printStackTrace();
        }catch (Exception e) {
            e.printStackTrace();
            
        }
            
        return result;
    }
    public static JSONArray doGet(String url){
        JSONArray  result = null;
        HttpClient client = new DefaultHttpClient();
        HttpConnectionParams.setConnectionTimeout(client.getParams(), 20000); // Timeout
        HttpResponse response;
        try {
            HttpGet post = new HttpGet(url);
//            post.setHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
//            List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>(1);
//            nameValuePairs.add(new BasicNameValuePair("json", data.getJson()));
            // MinhNN check connect server success or unsuccess
//            HttpEntity httpEntity = new UrlEncodedFormEntity(nameValuePairs,HTTP.UTF_8);
//            post.setEntity(httpEntity);
            response = client.execute(post);
            String resultString = null;
            /* Checking response */
            if (response != null) {
                InputStream instream = response.getEntity().getContent();
                // convert content stream to a String
                System.out.println("postJsonNotify--- resultString " + resultString);
//                logger.info("postJsonNotify--- resultString " + resultString);
                resultString = convertStreamToString(instream);
                System.out.println("postJsonNotify--- resultString convert" + resultString);
//                logger.info("postJsonNotify--- resultString convert" + resultString);
                instream.close();
                // Transform the String into a JSONObject
                result = new JSONArray(resultString);
            } else {
                System.out.println("postJson response null");
//                logger.info("postJson response null");
            }
            
        } catch(UnknownHostException e){
            e.printStackTrace();
        }catch(HttpHostConnectException ex){
            ex.printStackTrace();
        }catch (Exception e) {
            e.printStackTrace();
            
        }
            
        return result;
    }
    private static String convertStreamToString(InputStream in) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return sb.toString();

    }
    //https://stackoverflow.com/questions/4183646/java-md5-the-php-way
    //Here is Java implementation of MD5 hashing that will produce exactly the same result as md5() function in PHP and MySQL:
    public static String md5(String input)   {
        String result = input;
        try {
	        if(input != null) {
	            MessageDigest md = MessageDigest.getInstance("MD5"); //or "SHA-1"
	            md.update(input.getBytes());
	            BigInteger hash = new BigInteger(1, md.digest());
	            result = hash.toString(16);
	            while(result.length() < 32) { //40 for SHA-1
	                result = "0" + result;
	            }
	        }
        } catch (NoSuchAlgorithmException e) {
			// TODO: handle exception
		}
        return result;
    }
    public static void sendReportViaEmail(MailService mailService,Map<String,Object> data,String error, String url){
		mailService.sendMail("phuc.lc@felixvn.com", null, null, "Hi Ad!<br/><br/>The data transfer process from CRM Server to CPM Server might be in trouble. Please check it out!<br/> - API Name: "+ url 
    				+ "<br/> - Data : " + new JSONObject(data).toString() + "<br/> - Message : " + error, "Transferring Data Failure");
    }
    public static void main(String[] args){
    	System.out.println(md5("88201:CCMS-PBX:Done#2017Daiko"));
    	Map<String,Object> map = new HashMap<String,Object>();
    	map.put("token", "UKO6EGUSP3ZNXG16ZQOS");
    	map.put("code", "Anote10%割引");
    	System.out.println(SpringJSFUtil.doPost("http://app.anote.jp:81/searchAnoteServlet", map, "data"));
    	long secs = (new Date().getTime())/1000;
    	try {
			Thread.sleep(5325);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	long secs2 = (new Date().getTime())/1000;
    	System.out.println(secs2 - secs);
	}
}
