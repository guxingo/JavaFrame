package com.guxing.controller;

import com.guxing.common.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试控制器
 *
 * @author guxing
 * @date 2025-12-01
 */
@Tag(name = "测试接口", description = "用于测试项目配置的接口")
@RestController
public class TestController {

    /**
     * 测试接口
     *
     * @return 测试结果
     */
    @Operation(summary = "测试接口", description = "测试项目配置是否正常工作")
    @GetMapping("/test")
    public ApiResult<String> test() {
        return ApiResult.success("测试成功");
    }

    /**
     * 测试无包装接口
     *
     * @return 测试结果
     */
    @Operation(summary = "测试无包装接口", description = "测试不使用Result包装的接口")
    @GetMapping("/test/no-wrap")
    public String testNoWrap() {
        return "测试无包装成功";
    }
}
