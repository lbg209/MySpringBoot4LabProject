package com.inspirecamp7.MySpringBoot4LabProject.config;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class MyEnvironment {
    String mode;
}
