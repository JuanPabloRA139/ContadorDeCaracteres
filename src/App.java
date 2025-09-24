public class App {
    public static class ContarChar{
        public static int contar(String texto, char objetivo){
            if(texto.isEmpty()){
                return 0;
            }
            if(texto.charAt(0) == objetivo){
                return 1 + contar(texto.substring(1), objetivo);
            }else{
                return contar(texto.substring(1), objetivo);
            }

        }
    }
    
    public static void main(String[] args) throws Exception {
        int resultado = ContarChar.contar("Pepe no se acuerda de donde vivia", 'e');
        System.out.println("Número de veces que se conto: " +resultado);
    }
 }
