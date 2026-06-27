import java.util.Scanner;
//Para el desafio Git, utilice este ejercicio el cual es:
//Es el registro de datos de Estudiantes
// Datos como: nombre,Edad,Matricula,Carrera.
public class Main {
    public static void main(String[] args) {
      Scanner teclado= new Scanner(System.in);
      RegistroEstudiante estudiante =new RegistroEstudiante();
      System.out.println("===Registro de Estudiantes===");

      System.out.print("Nombre:");
      estudiante.setEdad(teclado.nextInt());
       teclado.nextLine();

       System.out.print("Edad:");
       estudiante.setEdad(teclado.nextInt());
       teclado.nextLine();

       System.out.print("Matricula: ");
       estudiante.setMatricula(teclado.nextLine());

       System.out.print("Carrera:");
       estudiante.setCarrera(teclado.nextLine());

       System.out.print("Semestre");
       estudiante.setSemestre(teclado.nextInt());

       // Se da el estatus del estudiante:
       System.out.println("====Datos del estudiantes");
       System.out.println("Nombre:" + estudiante.getNombre());
       System.out.println("Edad:"+ estudiante.getEdad());
       System.out.println("Matricula:"+ estudiante.getMatricula());
       System.out.println("Carrera:"+ estudiante.getCarrera());
       if (estudiante.getEdad() >=18){
           System.out.println("Es mayor de edad.");
       }
       else {
           System.out.println("Es menor de edad");
       }
        teclado.close();
       }
    }
