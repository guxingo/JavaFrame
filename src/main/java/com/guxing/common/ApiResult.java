package com.guxing.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一响应结果类
 *
 * @author guxing
 * &#064;date  2025-12-01
 */
@Data
public class ApiResult<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 状态码
     */

    @Schema(description = "响应码", example = "200")
    private Integer code = 200;

    /**
     * 消息
     */
    @Schema(description = "响应信息", example = "success")
    private String message = "success";

    /**
     * 数据
     */
    @Schema(description = "响应数据")
    private T data;

    /**
     * 时间戳
     */
    @Schema(description = "响应时间戳", example = "1648291200000")
    private long timestamp;

    /**
     * 请求ID（用于链路追踪）
     */
    @Schema(description = "请求ID", example = "1234567890")
    private String requestId;

    /**
     * 构造方法
     */
    public ApiResult() {
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> ApiResult<T> success() {
        ApiResult<T> result = new ApiResult<>();
        result.setData(null);
        return result;
    }

    /**
     * 成功返回结果
     *
     * @param data 数据
     * @param <T>  数据类型
     * @return 响应结果
     */
    public static <T> ApiResult<T> success(T data) {
        ApiResult<T> result = new ApiResult<>();
        result.setData(data);
        return result;
    }

    /**
     * 成功返回结果
     *
     * @param data    数据
     * @param message 消息
     * @param <T>     数据类型
     * @return 响应结果
     */
    public static <T> ApiResult<T> success(T data, String message) {
        ApiResult<T> result = new ApiResult<>();
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 失败返回结果
     *
     * @param errorCode 错误码
     * @param message   错误消息
     * @param <T>       数据类型
     * @return 响应结果
     */
    public static <T> ApiResult<T> error(Integer errorCode, String message) {
        ApiResult<T> result = new ApiResult<>();
        result.setCode(errorCode);
        result.setMessage(message);
        return result;
    }

    /**
     * 失败返回结果
     *
     * @param message 错误消息
     * @param <T>     数据类型
     * @return 响应结果
     */
    public static <T> ApiResult<T> error(String message) {
        return error(500, message);
    }

    /**
     * 失败返回结果
     *
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ApiResult<T> error() {
        return error(500, "系统错误");
    }
}
