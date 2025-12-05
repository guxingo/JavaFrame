package com.guxing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.util.pattern.PathPatternParser;

import static com.guxing.consts.SystemConstant.STATIC_WITHE_LOCATION_LIST;
import static com.guxing.consts.SystemConstant.STATIC_WITHE_PATH_LIST;

/**
 * Web配置类
 *
 * @author guxing
 * @date 2025-12-01
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

//    /**
//     * 解决resources下的静态资源无法访问
//     *
//     * @param registry 资源映射注册器
//     */
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//
//        // 静态资源映射
//        registry.addResourceHandler(STATIC_WITHE_PATH_LIST)
//                .addResourceLocations(STATIC_WITHE_LOCATION_LIST)
//                .setCachePeriod(0);
//    }

    /**
     * 请求路径忽略大小写
     */
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.setPatternParser(new PathPatternParser());
    }


    /**
     * 跨域配置
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", buildCorsConfig());
        return new CorsFilter(source);
    }

    private CorsConfiguration buildCorsConfig() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.addAllowedOriginPattern(CorsConfiguration.ALL);
        corsConfiguration.addAllowedHeader(CorsConfiguration.ALL);
        corsConfiguration.addAllowedMethod(CorsConfiguration.ALL);
        corsConfiguration.setAllowCredentials(true);
        corsConfiguration.setMaxAge(3600L);
        return corsConfiguration;
    }
}
