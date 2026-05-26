package com.itheima.utils;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "aliyun.oss")//配置文件的值导入
public class AliyunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
}
