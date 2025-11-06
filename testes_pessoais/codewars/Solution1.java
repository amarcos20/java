public class Solution {
    public static String replace(final String s) {
        // Usa um StringBuilder para permitir modificações eficientes
        StringBuilder sb = new StringBuilder(s); 
        char[] vogais = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};

        // Percorre cada caractere da palavra (usando o StringBuilder)
        for (int i = 0; i < sb.length(); i++) {
            char charAtual = sb.charAt(i);
            
            for (char vogal : vogais) {
                if (charAtual == vogal) { 
                    sb.setCharAt(i, '!'); 
                }
            } 
        }
        return sb.toString(); 
    }
}