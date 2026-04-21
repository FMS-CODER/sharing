package ming.redbookauth;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTest {

    @Resource
    private RedisTemplate <String,Object> redisTemplate;

    @Test
     void test() {
        redisTemplate.opsForValue().set("key1","value1");
    }
}
