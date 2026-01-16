class Patter101 
{
	public static void main(String[] args) 
	{
					int num=1;
		for(int r=1;r<=5;r++)
		{

			for(int c=1;c<=5;c++)
			{
				System.out.print(" "+(num++)+" ");
				if(num==1)
				{
					
					num=0;
				}
			}
			System.out.println();
		}
	}
}
