package h2;

import java.util.Arrays;

public class H2_main 
{
	public static void main(String[] args)
	{
	
		int[] l = {2,7,1,9};
		int[] m = {2,7,1,9};
	 change(l, m, 2, 4);
	}
	
	public static int[] change (int[] a, int[] b, int start, int end)
	{
		if(end>start && Arrays.compare(a, b)!=0)
		{
			int[] c = Arrays.copyOfRange(a, 0, a.length);
			
			return c;
		}
		else if (end>start&&Arrays.compare(a, b)==0)
		{
			Arrays.sort(a);
			int[] c = Arrays.copyOfRange(a, start, end);
			
			return c;
		}
		else if(end<=start)
		{
			int [] c = {};
			
			
			return c;
		}
			
		return a;
	}
	
}
