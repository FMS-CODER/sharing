package ming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Hello world!
 *
 */
@SpringBootApplication

public class RedbookOssBizApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(RedbookOssBizApplication.class,args);
    }
}
