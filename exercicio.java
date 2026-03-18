package prj_controle_repeticao;

public class exercicio {

	public static void main(String[] args) {
		
		int x = 1;
		
		 while (x <= 5) {
			 System.out.println(x);
			 x++;
		 }
			
		 System.out.println();
		 
			for(int i=1; i <= 20; i++) {
				
				if (i == 5 || i == 12)
					continue;
				
				if (i == 18) {
					System.out.println("Laço interrompido");
					break;
				}
				
				System.out.println(i);
			
		}

	}

}
