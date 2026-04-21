package ming.redbookauth.Controller;


import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import ming.Aspect.ApiOperationLog;
import ming.redbookauth.model.vo.user.UpdatePasswordReqVO;
import ming.redbookauth.model.vo.user.UserLoginReqVO;
import ming.redbookauth.service.AuthUserService;
import ming.response.Response;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: 犬小哈
 * @date: 2024/5/29 15:32
 * @version: v1.0.0
 * @description: TODO
 **/
@RestController("AuthUserController")
@Slf4j
public class AuthUserController {

    @Resource
    private AuthUserService  authUserService;

    @PostMapping("/login")
    @ApiOperationLog(description = "用户登录/注册")
    public Response<String> loginAndRegister(@Validated @RequestBody UserLoginReqVO userLoginReqVO) {
        return authUserService.loginAndRegister(userLoginReqVO);
    }

    @PostMapping("/logout")
    @ApiOperationLog(description = "账号登出")
    public Response<?> logout() {
        return authUserService.logout();
    }

    @PostMapping("/password/update")
    @ApiOperationLog(description = "修改密码")
    public Response<?> updatePassword(@Validated @RequestBody UpdatePasswordReqVO updatePasswordReqVO) {
        return authUserService.updatePassword(updatePasswordReqVO);
    }

}
