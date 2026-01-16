class pp4 
{
	public static void main(String[] args) 
	{
		char ch ='A';
		rows:
			for(int r =1 ;r<=5;r++)
		{
			columns:
				for(int c=1 ; c<=5;c++)
			{
				System.out.print(" "+(ch++)+" ");
			}
			System.out.println();
		}
	}
}
