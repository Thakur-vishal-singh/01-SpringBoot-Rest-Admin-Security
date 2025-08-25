package tech.vishal.excetpion;

public class EmployeeNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public EmployeeNotFoundException(String messgae) {
	super(messgae);
	}

}
