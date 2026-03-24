package dpms.exception;

import java.sql.SQLException;

import org.mybatis.spring.MyBatisSystemException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import dpms.comm.util.JsonUtil;
import dpms.comm.vo.ErrorVo;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DpmsException.class)
    public ResponseEntity<?> handleHomesException(DpmsException ex) {
    	
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage(ex.getMessage());
    	error.setSttusText(ex.getTitle());
    	error.setSttuscd(ex.getCode());
    	
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }
    
    @ExceptionHandler(MyBatisSystemException.class) 
    public ResponseEntity<?> handleMyBatisException(MyBatisSystemException ex) {
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[MBError-9999]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }
    
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<?> handleSQLException(SQLException ex) {
    	
    	ErrorVo error = new ErrorVo() ;
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-" + ex.getErrorCode() + "]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }
    
    @ExceptionHandler(NoClassDefFoundError.class)
    public ResponseEntity<?> handleException(NoClassDefFoundError ex) {
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-501]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<?> handleException(NumberFormatException ex) {
    	ex.printStackTrace();
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage("입력데이터 오류입니다.");
    	error.setSttusText("[Error-502]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }

    @ExceptionHandler(ClassCastException.class)
    public ResponseEntity<?> handleException(ClassCastException ex) {
    	ErrorVo error = new ErrorVo() ; 
    	ex.printStackTrace();
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-503]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }
    
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<?> handleException(NullPointerException ex) {
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-505]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }

    @ExceptionHandler(IndexOutOfBoundsException.class)
    public ResponseEntity<?> handleException(IndexOutOfBoundsException ex) {
    	ErrorVo error = new ErrorVo() ;
    	ex.printStackTrace(); 
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-506]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }
    @ExceptionHandler(Exception.class) 
    public ResponseEntity<?> handleException(Exception ex) {
    	ErrorVo error = new ErrorVo() ; 
    	error.setMessage("서버에서 에러가 발생하였습니다.");
    	error.setSttusText("[Error-504]");
    	error.setSttuscd(500);
        return ResponseEntity.status(HttpStatus.OK).body(JsonUtil.getErrorJson(error)) ;
        
    }

}
