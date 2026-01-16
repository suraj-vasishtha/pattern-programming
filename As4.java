class As4 
{
	public static void main(String[] args) 
	{
		int space=4,star=1,num=1;
		for(int r=1;r<=5;r++)
		{
			for(int i=1;i<=space;i++)
			{
			System.out.print("   ");	
			}
			
			for(int j=1;j<=star;j++)
			{
			System.out.print(" "+num+" ");
			num++;
			
			if(num>9)
				{
					num=1;
				}
			}

		System.out.println();
		star = star+2;
		space--;
		
		}
	}
}
