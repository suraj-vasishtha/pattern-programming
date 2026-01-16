class PatternLetter 
{
	public static void main(String[] args) 
	{
		
		int ch =1;
		int spc = 4;
		for(int r =1; r<=5;r++)
		{
			char lt = 'A';
				Letter:
					for(int i=1;i<=ch;i++)
				{
					
					System.out.print(lt);
					lt++;
					
				}
				Space:
						for(int j=1;j<=spc;j++)
						System.out.print("   ");
						
			
		
		System.out.println();
		ch++;
		spc--;
		
		}
	}
}
