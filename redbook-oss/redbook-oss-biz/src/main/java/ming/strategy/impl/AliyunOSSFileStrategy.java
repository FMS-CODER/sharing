package ming.strategy.impl;

import lombok.extern.slf4j.Slf4j;
import ming.strategy.FileStrategy;
import org.springframework.web.multipart.MultipartFile;


@Slf4j
public class AliyunOSSFileStrategy implements FileStrategy {

    @Override
    public String uploadFile(MultipartFile file, String bucketName) {
        log.info("## 上传文件至阿里云 OSS ...");
        return "";
    }
}
