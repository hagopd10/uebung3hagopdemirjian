package h1;

public class H1_main {
	public static void main(String[] args) { 
		
		double guthaben = 1; // verfügbares Guthaben
	    double monEingang = 2.0; // monatlicher Eingang
	    int    rating    = 3; // Rating des Kontos
	    boolean warnhinweis = false; // Warnhinweis
	    boolean negativ =true; // negativ
	    
	    // Untersuchen, ob das Guthaben negativ ist
	    if (guthaben < 0) {
	    	negativ = true;}
	    else { negativ = false; }
	    
	    //Bewertung des Ratings anhand des Guthabens und des monatlichen Eingangs
	    if ( guthaben > 0) {
	    	rating += 3; }
	    	
	   else if ( guthaben == 0) {
		rating += 2; }
	    
	   else if ( guthaben < 0) {
		   if (  Math.abs( monEingang ) >= Math.abs( guthaben )) {
			   rating += 1; 
			   } else { 
				   rating -= 1;
			   }
	   }

	    //möglichen Warnhinweis ermitteln
	    if (guthaben < 0 || monEingang < Math.abs(guthaben)) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }
		  
		  

	System.out.println( "Guthaben:" + guthaben );
	System.out.println("Monatlicher Eingang:" + monEingang );
	System.out.println("Rating:" + rating);
	System.out.println("Negativ:" + negativ );
	System.out.println("Warnhinweis:" + warnhinweis );

	} 
}
