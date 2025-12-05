package com.guxing.model.Dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Schema(description = "用户信息响应实体类")
public class AccountDto {
    @Schema(description = "id")
    private Integer id;

    @Schema(description = "登录名", example = "admin")
    private String loginName;

    @JsonIgnore
    @Schema(description = "密码")
    private String password;

    @Schema(description = "身份(0:普通用户，999:管理员)", example = "999")
    private Integer identity;

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "性别(0:女,1:男)")
    private Integer sex;

    @Schema(description = "状态(0:禁用,1:正常)")
    private Integer status;

    @Schema(description = "删除标志(0:未删除,1:已删除)")
    private Integer delFlag;

    @Schema(description = "生日")
    private LocalDate birthday;

    @Schema(description = "创建人id")
    private Integer createId;

    @Schema(description = "修改人id")
    private Integer updateId;

    @Schema(description = "最后登录时间")
    private LocalDateTime lastLoginTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
}
