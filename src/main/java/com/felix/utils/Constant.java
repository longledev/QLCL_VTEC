package com.felix.utils;

public interface Constant {
	
	/*FunctionCode*/	
	public static final String FUNC_PROGRAM = "PROGRAM";
	public static final String FUNC_NOTIFICATION= "NOTIFICATION";
	public static final String FUNC_USER = "F1_USER";
	public static final String FUNC_GROUP = "F2_GROUP";
	public static final String FUNC_GROUP_CONFIG = "F3_GC";
	public static final String FUNC_CONFIG = "F4_CONFIG";
	public static final String FUNC_ACTIVE_CONSUMERS = "F5_AC";
	public static final String FUNC_WARRANTY_CONSUMERS = "F6_WC";
	public static final String FUNC_CARE_FEEDBACK = "F7_CF";
	public static final String FUNC_REQUEST_RANK = "F8_RR";	

	/* messages BASE*/
	/*
	public static final String MSUCCESS = "msuccess_yeu_cau_duoc_thuc_hien_thanh_cong";
	public static final String MERROR = "merror_yeu_cau_chua_duoc_thuc_hien";
	public static final String MWARM_TRUNG = "mwarm_ma_code_da_duoc_su_dung";
	public static final String MWARM_NOT_CHOSE = "mwarm_du_lieu_chua_duoc_chon";
	public static final String MERROR_LOAD_DATA = "merror_co_loi_trong_qua_trinh_cap_nhat_du_lieu";
	public static final String MWARM_UPLOAD_FILE = "mwarm_so_file_da_du_gioi_han";
	public static final String MWARM_UPLOAD_FILE_FAILED = "mwarm_file_tai_khong_thanh_cong";
	public static final String MWARM_UPLOAD_FILE_NOT_ENOUGH = "mwarm_so_luong_file_khong_du";
    */
	
	/*contants mobile service*/
	
	public static final String MO_SUCCESS = "success";
	public static final String MO_FAIL = "fail";
	public static final String MO_ERROR = "error";
	public static final String MO_MESSAGE = "message";
	public static final String MO_STATUS = "status";
	public static final String MO_STATUS_CODE = "statusCode";
	public static final String MO_OTP_CODE = "otpCode";
	public static final String MO_STATE = "state";
	public static final String MO_CONTENT_TYPE = "application/json";
	public static final String MO_CHARSET = "UTF-8";
	public static final String MO_DESCRIPTION = "description";
	public static final String MO_RECOGNITION = "recognition";
	public final String MOBILE_PHONE_PARTERN = "^[0]{1}[1|2|3|4|5|6|7|8|9]{1}[0-9]{8}$";
	/*Admin group code*/	
	//public static final String ADMIN_GROUP_CODE = "QTVTV";
	public static final String SETTING_CODE = "SETTING";
	
	// ******** Config for product **********************
//	public static final String CPM_URL = "http://localhost:81/HMH/"; 
//	public static final String CPM_URL = "http://demo.felixvn.com:81/cpmHMH/";
	public static final String FELIXCORE_URL = "http://172.16.100.2:81/";
	
	
	//********* Config for CPM2 *************************
//	public static final String CPM_URL = "http://localhost:81/cpm/";
//	public static final String FELIXCORE_URL = "http://localhost:81/";
	
	//********** Config for local ************************
	//public static final String CPM_URL = "http://cpm2.felixvn.com:81/cpm/";
	//public static final String FELIXCORE_URL = "http://cpm2.felixvn.com:81/";
	//********* Config for HMH *************************
//	public static final String CPM_URL = "http://localhost:81/CloudCPM/";
//	
//	
//	public static final String FELIXCORE_URL = "http://felixvn.com:81/";
	
	public static final String TOKEN_API = "81c6bd0808449a84ac1d11eff6fe80fa"; // Product
	//public static final String PUBLIC_TOKEN_API = "81c6bd0808449a84ac1d11eff6fe80fa";// Product
	//public static final String TOKEN_API = "91c6bd0808449a84ac1d11eff6fe80fa";     // Test
	//API name
	public static final String API_SYNC_RECEIPT = "syncWarrantyDetailServlet";
	public static final String API_SYNC_WARRANTY = "updateWarrantyExpiredDateServlet";
	
	//public static final String MOFIT_SUPPLIER_CODE = "A37";
	//public static final String HMH_SUPPLIER_CODE = "A52";
	//public static final String DV_SUPPLIER_CODE = "FES";
	public static final String SUPPLIER_CODE = "VTEC";  // Thay doi khi build he thong cho nhung khach hang khac nhau
        public final String EXPORT_FOLDER_PATH = "/opt/apps/Export/CRM/";
}