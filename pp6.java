class pp6 
{
	public static void main(String[] args) 
	{
		
		rows:
			for(int r =1 ;r<=5;r++)
		{
			columns:
				for(int c=5 ; c>=1;c--)
			{
				if(r == c)
				System.out.print(" * ");
				else
				System.out.print("   ");	
			}
			System.out.println();
		}
	}
}