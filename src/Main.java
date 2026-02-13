import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Estudiante> estudiantes = new ArrayList<>();

        estudiantes.add(new Estudiante("Carlos", 22));
        estudiantes.add(new Estudiante("Ana", 20));
        estudiantes.add(new Estudiante("Luis", 25));

        estudiantes.sort(Comparator.comparing(Estudiante::getNombre));
        System.out.println("Ordenados por nombre:");
        estudiantes.forEach(System.out::println);

        estudiantes.sort(Comparator.comparingInt(Estudiante::getEdad));
        System.out.println("\nOrdenados por edad:");
        estudiantes.forEach(System.out::println);
    }
}
