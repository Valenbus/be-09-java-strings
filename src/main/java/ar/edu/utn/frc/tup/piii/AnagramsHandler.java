package ar.edu.utn.frc.tup.piii;

import java.util.Arrays;

public class AnagramsHandler {

    static Boolean isAnagram(String a, String b) {
        // Complete the function
        // IMPORTANT!: Change the return statement in order to return your result.
        //PRIMERA VALIDACION, que a sea menor a 50 caracteres
        if(a.length()>50 && b.length()>50){
            System.out.println("La palabra no deberia ser mayor a 50 caracteres");
        }
        //paso A a minuscula
        a = a.toLowerCase();

        //paso A a chararray
        char[] aChar = a.toCharArray();

        //paso A a tuchararray y que se fije cararcter por caracter si es una letra
        //si no lo es, pasa advertencia
        for(char aC : a.toCharArray()){
            if(!Character.isLetter(aC)){
                System.out.println("El string debe ser solo de letras");
            }
        }
        //paso b a minuscula
        b = b.toLowerCase();

        //paso b a char
        char[] bChar = b.toCharArray();

        //transformo b a charaarray y hago un for que diga que por cada caracter en bchar
        //si no es una letra, me de una advertencia
        for(char bC : b.toCharArray()) {
            if (!Character.isLetter(bC)) {
                System.out.println("El string debe ser solo de letras");
            }
        }

        //Ahora ordeno alfabeticamente ambos
        Arrays.sort(aChar);
        Arrays.sort(bChar);
        if(Arrays.equals(aChar, bChar))
        {
            return true;
        }
        else {return false;}

    }
}
