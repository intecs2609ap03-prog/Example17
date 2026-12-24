package models;

public class JishoException extends RuntimeException {
	public JishoException(String msg) {
		super(msg);
	}
	
	public String toString() {
		return "JishoException : " + super.getMessage();
	}
}
