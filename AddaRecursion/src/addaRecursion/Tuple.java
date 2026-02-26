package addaRecursion;

public record Tuple(Long n,Long k) {
	
		public static Tuple of(Long n,Long k) {
			return new Tuple (n,k);
		}
		

}
