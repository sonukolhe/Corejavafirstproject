package ConsumerinterfaceusingIambdaExpression;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Example2 {
	public static void main(String[] args) {
//		Consumer c =(n)-> System.out.println(n);
//		c.accept("exponent");
		
List<Integer>	list=	Arrays.asList(1,2,3,4);
Consumer<Integer> con=(n)->
System.out.println("sqaure is :"+(n*n));
for( Integer eachvalue :list) {
	con.accept(eachvalue);
}
};


		
	}


