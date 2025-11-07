package h2;

public class H2_main {
	public static void main(String[] args) {
		int jahr = 2024; //Jahr
		boolean schalt = false; //Schaltjahr
		
		//Untersuchung ob es ich um ein Schaltjahr handelt
		if ((jahr % 4 == 0 && jahr % 100 != 0) || (jahr % 400 == 0)) {
            schalt = true;
        } else {
            schalt = false;
        }

        System.out.println("Jahr: " + jahr);
        System.out.println("Schaltjahr: " + schalt);
    }
}
	

