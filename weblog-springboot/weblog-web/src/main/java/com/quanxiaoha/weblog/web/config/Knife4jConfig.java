package com.quanxiaoha.weblog.web.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;

/**
 * @author: hyokkro
 * @url: www.quanxiaoha.com
 * @date: 2025-07-07 21:08
 * @description: Knife4j 配置
 **/
@Configuration
@EnableSwagger2WebMvc
@Profile("dev")
public class Knife4jConfig {

    @Bean
    public Docket createApiDoc() {
        Docket docket = new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(buildApiInfo())
                //分组名称
                .groupName("Web前台接口")
                .select()
                //这里指定Controller扫描包路径
                .apis(RequestHandlerSelectors.basePackage("com.quanxiaoha.weblog.web.controller"))
                .paths(PathSelectors.any())
                .build();
        return docket;
    }

    /**
     * 构造API信息
     * @return
     */
    private ApiInfo buildApiInfo() {
        return new ApiInfoBuilder()
                .title("Weblog博客前台接口文档")//标题
                .description("Weblog是一款由Spring Boot + Vue3.2  + Vite 4.3 开发的前后端分离博客。")
                .termsOfServiceUrl("https://www.quanxiaoha.com/") //API服务条款
                .contact(new Contact("犬小哈", "https://www.quanxiaoha.com","871361652@qq.com"))//联系人
                .version("1.0") //版本号
                .build();
    }

}
