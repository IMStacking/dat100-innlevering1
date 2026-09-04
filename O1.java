import java.util.Scanner;

public class O1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Skriv inn bruttoinntekt: ");
        double bruttoinntekt = scanner.nextDouble();
        
        double trinnskatt = beregnTrinnskatt(bruttoinntekt);
        
        System.out.println("Trinnskatt: " + trinnskatt + " kr");
        
        scanner.close();
    }
    
    public static double beregnTrinnskatt(double inntekt) {
        double skatt = 0;
        
        // Trinn 1: 0 - 226 100 kr (0%)
        if (inntekt > 226100) {
            skatt += (226100) * 0.0;
        } else if (inntekt > 0) {
            skatt += inntekt * 0.0;
            return skatt;
        } else {
            return 0;
        }
        
        // Trinn 2: 226 100 - 318 300 kr (1,7%)
        if (inntekt > 318300) {
            skatt += (318300 - 226100) * 0.017;
        } else if (inntekt > 226100) {
            skatt += (inntekt - 226100) * 0.017;
            return skatt;
        }
        
        // Trinn 3: 318 301 - 725 050 kr (4%)
        if (inntekt > 725050) {
            skatt += (725050 - 318300) * 0.04;
        } else if (inntekt > 318300) {
            skatt += (inntekt - 318300) * 0.04;
            return skatt;
        }
        
        // Trinn 4: 725 051 - 980 100 (13.7%)
        if (inntekt > 980100) {
            skatt += (980100 - 725050) * 0.137;
        } else if (inntekt > 725050) {
            skatt += (inntekt - 725050) * 0.137;
            return skatt;
        }

        // Trinn 5: 980 101 - 1 467 200 (16.8%)
        if (inntekt > 1467200) {
            skatt += (1467200 - 980100) * 0.168;
        } else if (inntekt > 980100) {
            skatt += (inntekt - 980100) * 0.168;
            return skatt;
        }
        
        // Trinn 6: Over 1 467 201 kr (17.8%)
        if (inntekt > 1467201) {
            skatt += (inntekt - 1467201) * 0.178;
        }
        
        return skatt;
    }
}
