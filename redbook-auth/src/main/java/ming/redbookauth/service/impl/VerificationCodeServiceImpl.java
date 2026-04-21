package ming.redbookauth.service.impl;

import cn.hutool.core.util.RandomUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import ming.Exception.BizException;
import ming.redbookauth.constant.RedisKeyConstants;
import ming.redbookauth.enums.ResponseCodeEnum;
import ming.redbookauth.model.vo.verificationcode.SendVerificationCodeReqVO;
import ming.redbookauth.service.VerificationCodeService;
import ming.redbookauth.sms.AliyunSmsHelper;
import ming.response.Response;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class VerificationCodeServiceImpl implements VerificationCodeService {
    @Resource
    RedisTemplate redisTemplate;
    @Resource(name = "AuthtaskExecutor")
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;
    @Resource
    private AliyunSmsHelper aliyunSmsHelper;


    @Override
    public Response<?> send(SendVerificationCodeReqVO sendVerificationCodeReqVO) {
    //获取手机号
    String phone = sendVerificationCodeReqVO.getPhone();

    //获取Key
    String key= RedisKeyConstants.buildVerificationCodeKey(phone);
    //判断是否存在
    boolean exist = redisTemplate.hasKey(key);
    //存在
    if (exist){
        //请求频繁，提示信息
        throw new BizException(ResponseCodeEnum.VERIFICATION_CODE_SEND_FREQUENTLY);
    }
    //不存在，生成验证码
        String verificationCode = RandomUtil.randomNumbers(6);

        // 调用第三方短信发送服务
        threadPoolTaskExecutor.submit(() -> {
            String signName = "速通互联验证码"; // 签名，个人测试签名无法修改
            String templateCode = "100001"; // 短信模板编码
            // 短信模板参数，code 表示要发送的验证码；min 表示验证码有时间时长，即 3 分钟
            String templateParam = String.format("{\"code\":\"%s\",\"min\":\"3\"}", verificationCode);
            aliyunSmsHelper.sendMessage(signName, templateCode, phone, templateParam);
        });

    //redis存取设置有效时间
        redisTemplate.opsForValue().set(key, verificationCode, 3, TimeUnit.MINUTES);
        return Response.success();
    }
}
