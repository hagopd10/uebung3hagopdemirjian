package h3;

public class H3_main {
	public static void main(String[] args) {
        
        int max = 5;      // maximale Anzahl an Plätzen
        int fix = 2;      // bereits vergebene Plätze
        int wartend = 12; // wartende Personen
        boolean istVoll = false; // Anfangswert 

        // Freie Plätze berechnen
        int freiePlaetze = max - fix;

     // Untersuchen ob noch Plätze vergeben werden können
        if (freiePlaetze > 0) {
            // Wenn es mehr Wartende als freie Plätze gibt
            if (wartend > freiePlaetze) {
                fix += freiePlaetze;       // so viele neue Plätze werden vergeben
                wartend -= freiePlaetze;   // diese Leute sind jetzt nicht mehr wartend
                istVoll = true;            // alle Plätze sind nun voll
            } 
            // Wenn es gleich viele oder weniger Wartende als freie Plätze gibt
            else {
                fix += wartend;            // Jeder Wartende erhält einen Platz
                wartend = 0;               // niemand wartet mehr
                istVoll = false;           // es sind eventuell noch Plätze frei
            }
        } else {
            // Keine freien Plätze am Anfang
            istVoll = true;
        }

        
        System.out.println("Maximale Plätze: " + max);
        System.out.println("Belegte Plätze (fix): " + fix);
        System.out.println("Wartende Personen: " + wartend);
        System.out.println("Veranstaltung voll: " + istVoll);
    }
}