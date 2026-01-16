class As6 {
    public static void main(String[] args) {
        for (int r = 1; r <= 5; r++) {
            int num = 1;
            char ch = 'B';
            for (int c = 1; c <= r; c++) 
				{
                if (c % 2 != 0)
                    System.out.print(num++);
                else
                    System.out.print(ch++);
            }
            System.out.println();
        }
    }
}
