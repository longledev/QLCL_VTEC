package com.felix.web.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.SingleClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.log4j.Logger;
import org.json.JSONObject;


public class PostUtil {
	private static Logger logger = Logger.getLogger(PostUtil.class);
	public static SSLSocketFactory getSSLSocketFactory(){
		try {
			X509HostnameVerifier hostnameVerifier = SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER;

			SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
			// set up a TrustManager that trusts everything
			sslContext.init(null, new TrustManager[] { new X509TrustManager() {
			            public X509Certificate[] getAcceptedIssuers() {
//			                    System.out.println("getAcceptedIssuers =============");
			                    return null;
			            }
	
			            public void checkClientTrusted(X509Certificate[] certs,
			                            String authType) {
//			                    System.out.println("checkClientTrusted =============");
			            }
	
			            public void checkServerTrusted(X509Certificate[] certs,
			                            String authType) {
//			                    System.out.println("checkServerTrusted =============");
			            }
			} }, new SecureRandom());
			SSLSocketFactory sf = new SSLSocketFactory(sslContext);
			sf.setHostnameVerifier(hostnameVerifier);
			return sf;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	public static  JSONObject doPost(String url, Map<String,Object> data) {
		 BasicHttpParams basichttpparams = new BasicHttpParams();
		Scheme httpsScheme = new Scheme("https", getSSLSocketFactory(),8088);
		SchemeRegistry schemeRegistry = new SchemeRegistry();
		schemeRegistry.register(httpsScheme);
		HttpConnectionParams.setConnectionTimeout(basichttpparams, 20000); // Timeout
		ClientConnectionManager cm = new SingleClientConnManager(basichttpparams,schemeRegistry);
		JSONObject result = new JSONObject();
        HttpClient client = new DefaultHttpClient(cm,basichttpparams);
       
        HttpResponse response;
        try {
            HttpPost post = new HttpPost(url);
            post.setHeader("Content-Type", "application/json;charset=UTF-8");
            JSONObject rdata = new JSONObject(data);
            logger.info(MessageFormat.format("POST : {0}	\nParams: {1}", url,rdata.toString()));
            post.setEntity(new StringEntity(rdata.toString(), "UTF-8"));
            response = client.execute(post);
            String resultString = null;
            /* Checking response */
            if (response != null) {
                InputStream instream = response.getEntity().getContent();
                // convert content stream to a String
                resultString = convertStreamToString(instream);
                logger.info(MessageFormat.format("Result : {0}", resultString));
                instream.close();
                // Transform the String into a JSONObject
                result = new JSONObject(resultString);
                if (!"Success".equals(result.optString("status"))) {
                	String message = result.optString("errno","");
                    sendReportViaEmail(data,message,url);
                } 
            } else {
            	logger.info("Result : Response was null");
                sendReportViaEmail(data,"Response was null",url);
            }

        } catch (UnknownHostException e) {
            e.printStackTrace();
            sendReportViaEmail(data,e.getMessage(),url);
        } catch (HttpHostConnectException ex) {
            ex.printStackTrace();
            sendReportViaEmail(data,ex.getMessage(),url);
        } catch (Exception e) {
            e.printStackTrace();
            sendReportViaEmail(data,e.getMessage(),url);

        }
        return result;

    }
	private static  String convertStreamToString(InputStream in) {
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
    
    private static void sendReportViaEmail(Map<String,Object> data,String error, String url){
    	MailUtil.sendMail("hoanhhv84@gmail.com", null, null, "Hi Ad!<br/><br/>The data transfer process from CRM Server to PBX Server might be in trouble. Please check it out!<br/> - API Name: "+ url 
				+ "<br/> - Data : " + new JSONObject(data).toString() + "<br/> - Message : " + error, "Transferring Data Failure");
    	
    }
    public static void main(String[] args) {
		String url = "https://118.70.185.160:8088/api/v1.0.4/login";
		String username = "api";
		String password = DigestUtils.md5Hex("E0fXm47c");
		Map<String,Object> data = new HashMap<String,Object>();
		data.put("username", username);
		data.put("password", password);
		data.put("version", "1.0.2");
		data.put("url", "103.1.209.117:81/crm/reportServlet");
		data.put("urltag", "1");
		JSONObject result = PostUtil.doPost(url, data);
//		JSONObject result = new JSONObject();
//		try {
//		
//		result.put("a", "1");
//		result.put("a", "2");
//		System.out.println(result.optInt("a"));
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
		if("Success".equals(result.optString("status"))){
			System.out.println("Response Result:"+result.toString());
		}else{
			System.out.println("Failed connect");
		}
	}
}
