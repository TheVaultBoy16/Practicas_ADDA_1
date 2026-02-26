package addaRecursion;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import us.lsi.common.Multiset;



public class ContarDivisoresRango {
	
	
    public static void main(String[] args) {
        System.out.println(contarDivisoresMapa(10L, 20L));
        System.out.println(contarDivisoresRecu(10L, 20L));
    	System.out.println(contarDivisoresTotal(5, 10));
    	System.out.println(contarDivisoresRecuTotal(5, 10));
    	System.out.println(contarDivisores(10L, 20L));
    	
    }
    
    public static Map<Long, Long> contarDivisoresMapa(Long m,Long n) {
        Map<Long, Long> res = new HashMap<>();

        for (Long num = m; num <= n; num++) {

            for (Long divisor = 2L; divisor <= num / 2; divisor++) {
                if (num % divisor == 0) {
                   res.put(divisor, res.getOrDefault(divisor, 0L) + 1L);
                }
            }
        }

    	res.entrySet().removeIf(k -> k.getValue() == 1);

        return res;
    }
    
    public static Map<Long, Long> contarDivisoresRecu(Long m, Long n) {
        Map<Long, Long> res = new HashMap<>();
        
        contarDivisoresRecu(m, n, 2L, res);
        
        res.entrySet().removeIf(k ->k.getValue() == 1);
        
        return res;
    }
    
    private static Map<Long, Long> contarDivisoresRecu(Long m, Long n,Long divisor, Map<Long, Long> res) {
        if (divisor <= n) {

            for (Long num = m; num <= n ; num++) {
            	if(divisor <= num / 2) {
                    if (num % divisor == 0) {
                    	res.put(divisor, res.getOrDefault(divisor, 0L) + 1);
                    }
            	}

            }
            
            res=contarDivisoresRecu(m, n, divisor + 1, res);
        }
        return res;
    }
    
	
	
//	public static Integer contarDivisores(Integer m,Integer n) {
//		Integer res=0;
//		for (Integer num = m; num <= n; num++) {
//			for (Integer divisor = 2; divisor <= num / 2; divisor++) {
//				if (num % divisor == 0) {
//                    res++;
//                }
//			}
//		}
//		return res;
//		
//	}
	
	
	public static Integer contarDivisoresTotal(Integer m,Integer n) {
		Integer res=0;
		Integer num = m;
		Integer divisor = 2;
		while(num <= n){
			while(divisor <= num /2) {
				if (num % divisor == 0) {
	                res++;
	            }
				divisor++;
			}
			num++;
			divisor=2;
		}
		return res;
	}
	
	public static Integer contarDivisoresRecuTotal(Integer m,Integer n) {
		Integer res=0;
		Integer num = m;
		Integer divisor = 2;
		res=contarDivisoresRecuTotal(m, n,res,num,divisor);
		return res;
		
	}
	private static Integer contarDivisoresRecuTotal(Integer m,Integer n,Integer res,Integer num,Integer divisor) {
		if(num<=n) {
			if(divisor <= num /2) {
				if (num % divisor == 0) {
	                res++;
	            }
				divisor=contarDivisoresRecuTotal(m, n, res, num, divisor+1);
			}
			divisor=contarDivisoresRecuTotal(m, n, res, num+1, 2);
		}
		return res;
	}
	
//	public static Stream<Long> contarDivisoresStream(Long n){
//		return Stream.iterate(2L, x->x<=(long)Math.sqrt(n),x->x+1).filter(x->n%x==0);
//	}
//	
//	public static Multiset<Long> rr4(Long m1,Long n1){
//		return Stream.iterate(m1, x->x<n1,x->x+1).flatMap(x-> contarDivisoresStream(x)).collect(Collectors2.toMultiSet());
//	}
	
	public static Multiset<Long> contarDivisores(Long m,Long n) {//suma uno cuando repetido
		Multiset<Long> res=Multiset.empty();
		for (Long num = m; num <= n; num++) {

            for (Long divisor = 2l; divisor <= num / 2; divisor++) {
  
                if (num % divisor == 0) {
                	res.add(divisor);   
                }                
            }
        }
		return res;
	}
	

	
	


}
