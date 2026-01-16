class As3 
{
	public static void main(String[] args) 
	{
	int space =6;
	int star=1;
		for(int r=1;r<=7;r++)
		{
			char ch='A';
			for(int i=1;i<=space;i++)
			{
				System.out.print("   ");
			}
			
			for(int j=1;j<=star;j++)
			{
				System.out.print(" "+ch+" ");
				if(j>=(star/2 +1))
				{
					ch--;
				}
				else
				{
					ch++;
				}
			}
		System.out.println();
		if(r<4)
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
