class PP123 
{
	public static void main(String[] args) 
	{
		
		for(int r=1;r<=5;r++)
		{
			for(int c=1;c<=5;c++)
			{
				if(r==1 || r==5)
				{
				
					System.out.print(" "+c+" ");

				}
				else if ((c==1 || c==5) && (r<=4 || r>=2))
				{
					System.out.print(" "+c+" ");
				}
				else
				{
					System.out.print("   ");
				}
				
			}
			System.out.println();
		}
		
	}
}
