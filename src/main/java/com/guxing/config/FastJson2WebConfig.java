//package com.guxing.config;
//
//import com.alibaba.fastjson2.JSONReader;
//import com.alibaba.fastjson2.JSONWriter;
//import com.alibaba.fastjson2.support.config.FastJsonConfig;
//import com.alibaba.fastjson2.support.spring6.http.converter.FastJsonHttpMessageConverter;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.MediaType;
//import org.springframework.http.converter.HttpMessageConverter;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//import java.nio.charset.StandardCharsets;
//import java.util.ArrayList;
//import java.util.List;
//
//@Configuration
//public class FastJson2WebConfig implements WebMvcConfigurer {
//
//    @Bean
//    public FastJsonConfig fastJsonConfig() {
//        FastJsonConfig config = new FastJsonConfig();
//
//        // 配置序列化特性
//        config.setWriterFeatures(
//                JSONWriter.Feature.WriteEnumUsingToString,  // 枚举使用toString
//                JSONWriter.Feature.PrettyFormat,            // 格式化输出
//                JSONWriter.Feature.WriteMapNullValue,       // 输出空值字段
//                JSONWriter.Feature.WriteNullListAsEmpty,    // 空列表返回[]
//                //JSONWriter.Feature.WriteNullStringAsEmpty,  // 空字符串返回""
//                //JSONWriter.Feature.WriteNullNumberAsZero,   // 空数字返回0
//                //JSONWriter.Feature.WriteNullBooleanAsFalse, // 空布尔返回false
//                //JSONWriter.Feature.WriteBigDecimalAsPlain,  // BigDecimal类型序列化为非科学计数法
//                JSONWriter.Feature.WriteLongAsString,      // Long类型输出为字符串
//                JSONWriter.Feature.BrowserCompatible        // 浏览器兼容
//        );
//
//        // 配置反序列化特性
//        config.setReaderFeatures(
////                JSONReader.Feature.SupportAutoType,         // 支持自动类型
//                JSONReader.Feature.UseNativeObject,         // 使用原生对象
//                JSONReader.Feature.FieldBased,              // 基于字段
//                JSONReader.Feature.SupportArrayToBean       // 支持数组转Bean
//        );
//
//        // 设置日期格式
//        config.setDateFormat("yyyy-MM-dd HH:mm:ss");
//
//        // 设置字符集
//        config.setCharset(StandardCharsets.UTF_8);
//
//        return config;
//    }
//
//    @Bean
//    public FastJsonHttpMessageConverter fastJsonHttpMessageConverter(FastJsonConfig fastJsonConfig) {
//        FastJsonHttpMessageConverter converter = new FastJsonHttpMessageConverter();
//        converter.setFastJsonConfig(fastJsonConfig);
//
//        // 支持多种MediaType
//        List<MediaType> supportedMediaTypes = new ArrayList<>();
//        supportedMediaTypes.add(MediaType.APPLICATION_JSON);
//        supportedMediaTypes.add(MediaType.TEXT_PLAIN);
//        supportedMediaTypes.add(MediaType.TEXT_HTML);
//        supportedMediaTypes.add(new MediaType("application", "*+json"));
//        converter.setSupportedMediaTypes(supportedMediaTypes);
//
//        return converter;
//    }
//
//    @Override
//    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
//
//        System.out.println("🚀 正在初始化 FastJSON2 全局配置...");
//
//        // 移除默认的Jackson转换器
//        converters.removeIf(converter -> {
//            String converterName = converter.getClass().getName();
//            return converterName.contains("Jackson") || converterName.contains("Gson");
//        });
//        converters.clear();
//
//        // 添加Fastjson2转换器到首位
//        converters.add(0, fastJsonHttpMessageConverter(fastJsonConfig()));
//
//        System.out.println("✅ FastJSON2 全局配置初始化完成");
//    }
//}