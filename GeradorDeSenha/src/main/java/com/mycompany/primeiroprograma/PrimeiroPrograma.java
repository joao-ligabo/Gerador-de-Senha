package com.mycompany.primeiroprograma;
public class PrimeiroPrograma {

    public static void main(String[] args) {
        String[] SenhaOne = {
            "1","2","3","4","5","6","7","8","9","0"
        };
        String[] SenhaTwo = {
            "1","2","3","4","5","6","7","8","9","0"
        };
        String[] SenhaThree = {
            "1","2","3","4","5","6","7","8","9","0"
        };
        
        int onelength = SenhaOne.length;
        int twolength = SenhaTwo.length;
        int threelength = SenhaThree.length;
        
        java.util.Random randomGenerator = new java.util.Random();
        int rand1 = randomGenerator.nextInt(onelength);
        int rand2 = randomGenerator.nextInt(twolength);
        int rand3 = randomGenerator.nextInt(threelength);
        int rand4 = randomGenerator.nextInt(onelength);
        int rand5 = randomGenerator.nextInt(twolength);
        int rand6 = randomGenerator.nextInt(threelength);
        
        String Senha = SenhaOne[rand1] + SenhaTwo[rand2] + SenhaThree[rand3] + SenhaOne[rand4] + SenhaTwo[rand5] + SenhaThree[rand6];
        
        System.out.println("Senha Gerada: " + Senha);
    }
}
    
        
