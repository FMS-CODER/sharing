package ming.redbookauth.service;

import ming.redbookauth.model.vo.verificationcode.SendVerificationCodeReqVO;
import ming.response.Response;

public interface VerificationCodeService {
    /**
     * 发送短信验证码
     *
     * @param sendVerificationCodeReqVO
     * @return
     */
    Response<?> send(SendVerificationCodeReqVO sendVerificationCodeReqVO);
}
