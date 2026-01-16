class PPX 
{
	public static void main(String[] args) 
	{
		int star=9,space=1;
		for(int r=1;r<=10;r++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print("   ");
			}
			for(int i=1;i<=star;i++)
			{
				System.out.print(" * ");
			}
			
		System.out.println();
		if(r<5)
			{
				star=star-2;
				space++;
			}
		else
			{
				star=star+2;
				space--;
			}
		}
	}
}
