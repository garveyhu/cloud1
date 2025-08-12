package com.archer.cloud1.common.exception;

import com.archer.cloud1.common.enums.ResultCode;
import lombok.Getter;

import java.text.MessageFormat;

/**
 * 自定义异常
 *
 * @author Archer
 */
@Getter
public class CustomException extends RuntimeException {

    /**
     * 状态码类
     */
    private final ResultCode resultCode;

    public CustomException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.resultCode = resultCode;
    }

    public CustomException(String customMessage) {
        super(customMessage);
        this.resultCode = ResultCode.FAIL;
    }

    public CustomException(ResultCode resultCode, Object... args) {
        super(MessageFormat.format(resultCode.getMessage(), args));
        this.resultCode = resultCode;
    }

    public CustomException(ResultCode resultCode, String customMessage) {
        super(customMessage);
        this.resultCode = resultCode;
    }

}
