class As5 
{
	public static void main(String[] args) 
	{
		int space=4,star=1;
		for(int r=1;r<=5;r++)
		{
			int num=1;
			for(int i=1;i<=space;i++)
			{
			System.out.print("   ");	
			}
			
			for(int j=1;j<=star;j++)
			{
				
			System.out.print(" "+num+" ");
			
			
			if(j>=(star/2 +1))
				{
					num--;
				}
			else
				{
					num++;
				}
			}

		System.out.println();
		star = star+2;
		space--;
		
		}
	}
}
