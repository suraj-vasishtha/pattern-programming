class PDabc 
{
	public static void main(String[] args) 
	{
		int num=1;
		for(int r=1;r<=5;r++)
		{
			
			for(int c=1;c<=5;c++)
			{ 
				
				if(r+c==6 || r==c)
				{
					System.out.print(" "+num+" ");
					
				}
				else
				{
					System.out.print("   ");
				}
			}
			num++;
	
		System.out.println();
			}
	}
}
