package ExceptionHandeling;

public class MockRatingException extends RuntimeException {
	
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "bad mock rating";
	}

	
}
