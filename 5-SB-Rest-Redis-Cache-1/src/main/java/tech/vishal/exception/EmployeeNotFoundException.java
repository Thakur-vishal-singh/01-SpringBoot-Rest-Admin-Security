package tech.vishal.exception;

public class EmployeeNotFoundException extends RuntimeException {

	/**
	 *   this is message to send the exception when we not found the employee
	 */
	private static final long serialVersionUID = 1L;

	public EmployeeNotFoundException(String message) {
		super(message);
	}

	
	
	
}
