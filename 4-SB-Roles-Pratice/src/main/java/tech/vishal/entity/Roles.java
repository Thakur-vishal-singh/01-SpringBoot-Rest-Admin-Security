package tech.vishal.entity;

public enum Roles {

	ROLE_USER("user"),
	ROLE_ADMIN("admin"),
	ROLE_MANAGER("manager"),
	ROLE_SUPER_ADMIN("super_admin");
	
private final String value;
	
	private Roles(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
	
	
	
}
