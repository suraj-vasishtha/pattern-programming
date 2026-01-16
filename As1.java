class As1 
{
	public static void main(String[] args) 
	{
		int space=4;
		int star=1;
		int n=1;
		for(int r=1;r<=5;r++)
		{
			
			for(int i=1;i<=space;i++)
			{
				System.out.print(" ");
			}
			
			for(int j=1;j<=star;j++)
			{
				System.out.print(" "+n);
				n++;
				if(n>1)
			{
				n=0;
			}
			}
			System.out.println();
			star++;
			space--;
		}
	}
}
