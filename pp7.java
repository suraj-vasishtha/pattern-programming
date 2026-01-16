class pp7 
{
	public static void main(String[] args) 
	{
		int a=1,b=9;
		rows:
			for(int r =1 ;r<=5;r++)
		{
			columns:
				for(int c=1 ; c<=9;c++)
			{
				if(a==c || b==c)
				System.out.print(" * ");
				else
				System.out.print("   ");	
			}
			System.out.println();
			a++;
			b--;
		}
	}
}