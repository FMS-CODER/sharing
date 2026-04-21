package ming.redbookauth.Controller;


import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import ming.Aspect.ApiOperationLog;
import ming.redbookauth.model.vo.verificationcode.SendVerificationCodeReqVO;
import ming.redbookauth.service.VerificationCodeService;
import ming.response.Response;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class VerificationCodeController {
    @Resource
    VerificationCodeService verificationCodeService;

    @PostMapping("/verification/code/send")
    @ApiOperationLog(description = "发送短信验证码")
    public Response<?> send(@Validated @RequestBody SendVerificationCodeReqVO sendVerificationCodeReqVO) {
        return verificationCodeService.send(sendVerificationCodeReqVO);
    }

}
