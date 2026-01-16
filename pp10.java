class pp10 
{
	public static void main(String[] args) 
	{
		int num = 1;
		for(int r=1; r<=5;r++)
		{
			for(int c = 1;c<=5;c++)
			{
				if(num>9)
				{
					num=1;
					
				}
				
					System.out.print(" "+(num++)+" ");
				
				
			}
			System.out.println();
			
		}
	}
}