package com.inspirecamp7.MySpringBoot4LabProject.runner;

import com.inspirecamp7.MySpringBoot4LabProject.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {

    @Value("${myprop.username}")
    String userName;

    @Value("${myprop.port}")
    int port;

    @Autowired
    MyPropProperties properties;

    Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    @Override
    public void run(ApplicationArguments args) throws Exception {

        logger.info("환경변수 info myprop.userName = {}", userName);
        logger.info("환경변수 info myprop.port = {}", port);

        logger.debug("환경변수 debug myprop.userName = {}", userName);
        logger.debug("환경변수 debug myprop.port = {}", port);
    }
}
