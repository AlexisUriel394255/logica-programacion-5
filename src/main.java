import java.util.*;

public class main {

    public static void main(String[] args){
    //Aqui defino el valor que el primero es String español y el valor sera String ingles
        Map<String, String>diccionario = new HashMap<>();
        //Ahora agrego los valores que defini en map los dos strings que sera
        // Español e ingles en diccionario con metodo put()
        diccionario.put("pero","dog");
        diccionario.put("gato","cat");
        diccionario.put("llave","key");
        diccionario.put("sol","sun");
        diccionario.put("agua","water");
        diccionario.put("libro","book");
        diccionario.put("rojo","red");
        diccionario.put("azul","blue");
        diccionario.put("comida","food");
        diccionario.put("amigo","friend");
        diccionario.put("tiempo","time");
        diccionario.put("ciudad","city");
        diccionario.put("montaña","mountain");
        diccionario.put("coche","car");
        diccionario.put("escuela","school");
        diccionario.put("manzana","apple");
        diccionario.put("mesa","table");
        diccionario.put("computadora","computer");
        diccionario.put("trabajo","work");
        diccionario.put("noche","night");

    //estas dos líneas sirven para crear una lista aleatoria a partir de un diccionario:
        List<String> palabrasEspanol = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabrasEspanol);

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        // Ahora se imprime el mensaje para que se traduzca y empieza la logica con bucle y condicionales
        System.out.println("Bienvenido al juego de traducción Traduce las siguientes 5 palabras:");
        for (int i = 0; i < 5; i++) {
            String palabraEspanol = palabrasEspanol.get(i);
            System.out.print("Palabra " + (i + 1) + " - " + palabraEspanol + ": ");
            String respuestaUsuario = scanner.nextLine().toLowerCase().trim();

            if (respuestaUsuario.equals(diccionario.get(palabraEspanol))) {
                System.out.println("¡Correcto!");
                correctas++;
            } else {
                System.out.println("Incorrecto. La traducción es: " + diccionario.get(palabraEspanol));
                incorrectas++;
            }
        }

        System.out.println("Resultados:");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);








    }
}
