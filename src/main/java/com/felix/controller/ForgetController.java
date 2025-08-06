package com.felix.controller;

import javax.faces.bean.ManagedBean;
import javax.enterprise.context.RequestScoped;
import org.apache.commons.codec.digest.DigestUtils;
import com.felix.domain.User;
import com.felix.utils.GenerateCodeUtils;
import com.felix.web.utils.Util;

@ManagedBean(name = "forgetBean")
@RequestScoped
public class ForgetController extends BaseController {

    private static final long serialVersionUID = 1L;

    private String email;

    private void sendEmail(String email, String password) {
        getMailService().sendMail(email, null, null, "Hi, <br/><br/>" + "Yêu cầu thiệt lập mật khẩu mới của bạn thành công. <br/> Mật khẩu mới của bạn là:" + password + "<br/><br/>Vui lòng thay đổi mật khẩu khi bạn đăng nhập lại.", "Quên mật khẩu");
    }

    public void sendEmail() {
        // Perform login logic
        User result = getUserService().findByCode(email);
        if (result != null && "admin".equals(result.getCode())) {
            String password = GenerateCodeUtils.generateRandomTextBySize(6);
            sendEmail(result.getEmail(), password);
            result.setPassword(DigestUtils.md5Hex(password));
            getUserService().save(result);
            // Redirect the user back to where they have been after successful login
            Util.showError("forget_success");
        } else {
            Util.showError("forget_failed");
        }

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
