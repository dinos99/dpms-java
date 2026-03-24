package dpms.exception;

import dpms.comm.constants.EnumError;

public class DpmsException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int code ; 
	private String title ; 
	private String message ; 
	
	public DpmsException () {
		this.code = EnumError.BAD_REQUEST.getSttusCd() ; 
		this.message = EnumError.BAD_REQUEST.getMessage() ; 
	}

	public DpmsException(String errorMessage ) {
		EnumError sttus = EnumError.getStatusFromCode(EnumError.BAD_REQUEST.getSttusCd()) ;
		this.code = sttus.getSttusCd() ; 
		this.message = errorMessage ; 
	}
	
	public DpmsException(int code ) {
		EnumError sttus = EnumError.getStatusFromCode(code) ;
		this.code = sttus.getSttusCd() ; 
		this.message = sttus.getMessage() ; 
	}
	public DpmsException(int code, String message ) {
		this.code = code ; 
		this.message = message ; 
	}

	public DpmsException(int code, String title, String message ) {
		this.code = code ; 
		this.title = title ; 
		this.message = message ; 
	}
	
	public int getCode() {
		return this.code ; 
	}
	
	public String getTitle() {
		return this.title ;
	}
	
	public String getMessage() {
		return this.message ;  
	}
	
}
