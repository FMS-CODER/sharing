package ming;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@MapperScan("ming.domain.mapper")
@EnableFeignClients(basePackages  = "ming")
public class RedbookUserRelationBizApplication {
    public static void main( String[] args )
    {
        SpringApplication.run(RedbookUserRelationBizApplication.class,args);

    }
}
