package com.sky.handler;

import static com.sky.constant.MessageConstant.ACCOUNT_EXITS;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import java.sql.SQLIntegrityConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器，处理项目中抛出的业务异常
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param ex
     * @return
     */
    @ExceptionHandler
    public Result exceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage());
        return Result.error(ex.getMessage());
    }
    /**
     * 捕获sql异常：重复添加相同用户名
     * java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'zhangsan' for key 'employee.idx_username'
     */
    @ExceptionHandler
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex){
        log.error("sql异常信息：{}", ex.getMessage());
        String msg = ex.getMessage();
        if (msg.contains("Duplicate entry")){
            // 取出用户填写的username 进行空格分割
            String[] split = msg.split(" ");
            String userName = split[2];
            String errMsg = userName + ACCOUNT_EXITS;
            return Result.error(errMsg);
        }
        return Result.error("未知错误（SQLIntegrityConstraintViolationException）");
    }
}
