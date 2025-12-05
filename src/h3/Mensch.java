package h3;

public class Mensch 
{
	public String name;
	public int gebJahr, alter;
	
	public void setName (String n)
	{
	name = n;	
	System.out.println(n);
	}
	
	public void setGebJahr (int j)
	{
	gebJahr = j;	
	}
	
	public void setAlter()
	{
		alter = 2025-gebJahr;
	}
	
	public String getName()
	{
		return name;
	}
	
	public int getGebJahr()
	{
		return gebJahr;
	}
	
	public int getAlter()
	{
		return alter;
	}
	
	
}
