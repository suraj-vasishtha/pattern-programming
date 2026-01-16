class Rombus 
{
	public static void main(String[] args) 
	{
		int star=1;
		int space=4;
		for(int r=1;r<=9;r++)
		{
			for(int i=1;i<=space;i++)
			{
				System.out.print("   ");
			}
			for(int j=1;j<=star;j++)
			{
				System.out.print(" * ");
			}	
			System.out.println();
			if(r<5)
			{
				star=star+2;
				space = space-1;
			}
			else
			{
				star=star-2;
				space = space+1;
			}
		}
	}
}
