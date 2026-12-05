package ExceptionHandeling;

public class VerifyMockRating {

	public void verifyMockRating(int rating) {
		
		
		if(rating>2) {
			System.out.println("Good Rating");
		}
		else{
			 throw new MockRatingException();
			
		}
	}
}
