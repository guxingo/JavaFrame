package com.guxing.config;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Configuration
public class JacksonWebMvcConfig {

    @Bean
    public ObjectMapper objectMapper() {

        ObjectMapper mapper = new ObjectMapper();

        // ====== 1. 基础设置 ======
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        // ====== 2. 日期与时间序列化/反序列化 ======
        SimpleModule javaTimeModule = new SimpleModule();

        // 全局格式
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // LocalDateTime
        javaTimeModule.addSerializer(LocalDateTime.class,
                new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer(dateTimeFormatter));
        javaTimeModule.addDeserializer(LocalDateTime.class,
                new com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer(dateTimeFormatter));

        // LocalDate
        javaTimeModule.addSerializer(LocalDate.class,
                new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer(dateFormatter));
        javaTimeModule.addDeserializer(LocalDate.class,
                new com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer(dateFormatter));

        // LocalTime
        javaTimeModule.addSerializer(LocalTime.class,
                new com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer(timeFormatter));
        javaTimeModule.addDeserializer(LocalTime.class,
                new com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer(timeFormatter));

        // ====== 3. long 序列化为字符串（前端不丢失精度） ======
        javaTimeModule.addSerializer(Long.class, ToStringSerializer.instance);
        javaTimeModule.addSerializer(Long.TYPE, ToStringSerializer.instance);

        mapper.registerModule(javaTimeModule);

        // ====== 5. 大数字转字符串（可选：BigInteger/BigDecimal） ======
        SimpleModule bigNumberModule = new SimpleModule();
        bigNumberModule.addSerializer(BigInteger.class, ToStringSerializer.instance);
        bigNumberModule.addSerializer(BigDecimal.class, ToStringSerializer.instance);
        mapper.registerModule(bigNumberModule);

        return mapper;
    }
}
