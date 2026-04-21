package ming;

/**
 * Hello world!
 *
 */
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("ming.domain.mapper")

@EnableFeignClients(basePackages = "ming")

public class RedbookNoteBizApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(RedbookNoteBizApplication.class, args);
    }
}
