package com.guxing.common;

import lombok.Getter;

/**
 * 通用返回码枚举
 */
@Getter
public enum ResultCode {

    // 成功
    SUCCESS(200, "操作成功"),

    // 客户端错误
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权访问"),
    FORBIDDEN(403, "访问被禁止"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不允许"),

    // 服务器错误
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务不可用"),

    // 业务错误
    BUSINESS_ERROR(1000, "业务处理异常"),
    DATA_NOT_EXIST(1001, "数据不存在"),
    DATA_EXISTED(1002, "数据已存在"),
    PARAM_VALIDATE_FAILED(1003, "参数校验失败"),
    OPERATION_FAILED(1004, "操作失败"),

    // 认证授权错误
    TOKEN_INVALID(2001, "Token无效或已过期"),
    TOKEN_ACCESS_FORBIDDEN(2002, "Token已被禁止访问"),
    LOGIN_FAILED(2003, "登录失败"),
    ACCESS_DENIED(2004, "访问权限不足"),

    // 系统错误
    SYSTEM_ERROR(3000, "系统异常"),
    DATABASE_ERROR(3001, "数据库异常"),
    CACHE_ERROR(3002, "缓存异常"),
    RPC_ERROR(3003, "远程调用异常"),
    ;

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取枚举
     */
    public static ResultCode getByCode(Integer code) {
        for (ResultCode resultCode : values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }
}