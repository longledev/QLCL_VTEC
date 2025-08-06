/**
 * Created by thienhaisoft.com on 8/2/2015.
 
 '88201:CCMS-PBX:Done#2017Daiko'
 e9901e50169f0d7dc6be160549516ea2
 */
var popup_server = "http://124.158.10.10:3000";
//var popup_extension = "88201";
var popup_extension = $("#call-status-icon").attr("extension");
var popup_password = $("#call-status-icon").attr("password");
//var popup_password = "88201:CCMS-PBX:Done#2017Daiko";
//var popup_password ="e9901e50169f0d7dc6be160549516ea2";
//var popup_url = "{'http://cpm2.felixvn.com:81/crm/consumer.xhtml'}";
var popup_url = location.protocol + "//" + location.host+"/crmHMH/consumer_popup.xhtml";
console.log('popup_extension:'+popup_extension);
console.log('popup_password:'+popup_password);
console.log('popup_url:'+popup_url);
var callPopupWindow = null;
function logEvent(evt) {
    console.log(evt);
}

function login() {
    var data = {
        'agent' : popup_extension,
        'password' : popup_password
    };
    localStorage.popupTabID = '';
    socket.emit('login', data);
}

function logout() {
    localStorage.popupTabID = '';
    socket.emit('logout');
}

function popup(data){
    $.ajax({
        url : popup_url,
        data : {'phone' : data.from},
        success: function(res){
//        	if(!callPopupWindow){
               callPopupWindow = window.open(popup_url+'?phone='+data.from+'&popup=true', '_blank');
//        	}else{
//        		callPopupWindow.focus();
//        	}
            if(!callPopupWindow || callPopupWindow.closed || typeof callPopupWindow.closed=='undefined') 
            { 
            	alert("Pop-up Blocker is enabled! Please add this site to your exception list.");
            }
        }
    });

}
function handleMessage(facesmessage) {
    console.log('abcccccccccccccc');
//     alert(facesmessage.token);
    popup(facesmessage);
//     var url= "https://www.geeksforgeeks.org"; 
//     window.location = url;
}

function popup_status(status){
    if(status){
    	$("#call-status-icon").removeClass('fa-unlink').addClass('fa-headphones');
        $("#popup_content").removeClass('popup-offline').addClass('popup-online');
        $("#popup_status").text('Online');
    }else{
    	$("#call-status-icon").removeClass('fa-headphones').addClass('fa-unlink');
        $("#popup_content").removeClass('popup-online').addClass('popup-offline');
        $("#popup_status").text('Offline');
    }
}