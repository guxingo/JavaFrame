package com.guxing.controller;

import com.guxing.common.ApiResult;
import com.guxing.model.Dto.AccountDto;
import com.guxing.model.Dto.TestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/account")  // 接口基础路径
@Tag(name = "用户管理", description = "用户管理")
public class AccountController {


    @Operation(summary = "获取用户信息", description = "根据id获取用户信息")
    @GetMapping("/getAccount")
    public ApiResult<AccountDto> getAccount() {
        AccountDto account = new AccountDto();
        account.setId(1);
        account.setLoginName("admin");
        account.setPassword("<PASSWORD>");
        account.setIdentity(999);
        account.setNickName("管理员");
        account.setPhone("13888888888");
        account.setIdCard("420000000000000000");
        account.setEmail("<EMAIL>");
        account.setSex(1);
        account.setStatus(1);
        account.setDelFlag(0);
        account.setBirthday(LocalDate.now());
        account.setCreateId(1);
        account.setUpdateId(1);
        account.setLastLoginTime(LocalDateTime.now());
        account.setCreateTime(LocalDateTime.now());
        account.setUpdateTime(LocalDateTime.now());
        return ApiResult.success(account);
    }


    @GetMapping("/getTest")
    public TestDto GetTest() {
        TestDto test = new TestDto();
        test.setInterId(1);
        test.setLongId(30056445464L);
        test.setStr("test");
        test.setBool(true);
        test.setBigDecimal(new BigDecimal("123.456"));
        test.setLocalDateTime(LocalDateTime.now());
        test.setLocalDate(LocalDate.now());
        return test;
    }
}
