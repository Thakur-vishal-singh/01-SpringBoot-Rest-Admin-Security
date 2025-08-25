package tech.vishal.exception;

public class AccessDeniedCustomException extends org.springframework.security.access.AccessDeniedException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public AccessDeniedCustomException(String msg) {
		super(msg);
	}

}
