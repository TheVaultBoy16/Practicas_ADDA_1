package addaRecursion;

public record Tuple2(Integer n,Integer k) {
	
		public static Tuple2 of(Integer n,Integer k) {
			return new Tuple2 (n,k);
		}
		

}