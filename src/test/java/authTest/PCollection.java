package authTest;

import java.util.ArrayList;
import java.util.Collection;

public class PCollection {
public static void main(String[] args) {
	
	Collection L=new ArrayList<>();
	L.add(10);
	L.add(true);
	L.add(null);
	L.add("jb");
	//System.out.println(L);
	
	L.remove(null);
	//System.out.println(L);
//L.retainAll(L);	
System.out.println(L.size());
System.out.println(L.retainAll(L));
for (Object ob:L)
{
	System.out.println(ob);
}
}
}
