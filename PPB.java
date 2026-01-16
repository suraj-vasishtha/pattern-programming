/*

					*
				*		*	
			*				*	
		*						*
	*								*
		*						*
			*				*
				*		*
					*
*/

class  PPB
{
	public static void main(String[] args) 
	{
		int a=5,b=5;
		for(int r=1;r<=9;r++)
		{
			for(int i=1;i<=9;i++)
			{
				if(i==a||i==b)
				System.out.print(" * ");
				else
				System.out.print("   ");	
			}
		System.out.println();
		if(r<5)
			{
				a--;
				b++;
			}
			else
			{
				a++;
				b--;
			}
		}
	}
}
