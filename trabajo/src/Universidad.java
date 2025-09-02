import java.util.Scanner;

public class Universidad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Universidad uni = new Universidad();
        
        String[][] estudiantes= new String[3][7];
        int opt = -1;
        do{
            opt = uni.menu(sc);
            switch (opt) {
              case 1: uni.solicitarInformacion(sc, estudiantes); break;
              case 5: uni.listarEstudiantes(estudiantes); break;
            
                default: opt = -1;
            }
        }while (opt != -1);
     
        
    }
    public int menu(Scanner sc) {
        int opt = -1;
        System.out.println("######MENU PRINNCIPAL######");
        System.out.println("1. AGREGAR ESTUDIANTE     #");
        System.out.println("2. MODIFICAR ESTUDIANTE   #");
        System.out.println("3. ELIMINAR ESTUDIANTE    #");
        System.out.println("4. CONSULTAR ESTUDIANTE   #");
        System.out.println("5. LISTAR ESTUDIANTES     #");
        System.out.println("6. SALIR                  #");
        System.out.println("###########################");
        opt = sc.nextInt();
        return opt;
    }

    public void listarEstudiantes(String[][] estudiantes){
        for(int f=0;f<estudiantes.length;f++){
            if (estudiantes[f][0] !=null) {
                this.imprimir(Long.parseLong(estudiantes[f][0]),
                estudiantes[f][1],
                estudiantes[f][2],
                Double.parseDouble(estudiantes[f][3]),
                Double.parseDouble(estudiantes[f][4]),
                Double.parseDouble(estudiantes[f][5]),
                Double.parseDouble(estudiantes[f][6])),
            }
        }
    }
    
    public static void solicitarInformacion(Scanner sc, String[][] estudiantes){
        System.out.println("Escriba el codigo del estudiante: ");
        long codigo = sc.nextLong();
        System.out.println("Escriba el nombre del estudiante: ");
        String nombre = sc.next();
        System.out.println("Escriba el programa del estudiante: ");
        String programa = sc.next();
        System.out.println("Escriba la primer nota del estudiante: ");
        double n1 = sc.nextDouble();
        System.out.println("Escriba la segunda nota del estudiante: ");
        double n2 = sc.nextDouble();
        System.out.println("Escriba la tercera nota del estudiante: ");
        double n3 = sc.nextDouble();
        System.out.println("Escriba la cuarta nota del estudiante: ");
        double n4 = sc.nextDouble();
    
        for(int f = 0; f<estudiantes.length;f++){
            if (estudiantes[f][0] == null) {
                estudiantes[f][0] = String.valueOf(codigo);
                estudiantes[f][1] = nombre;
                estudiantes[f][2] = programa;
                estudiantes[f][3] = String.valueOf(n1);
                estudiantes[f][4] = String.valueOf(n2);
                estudiantes[f][5] = String.valueOf(n3);
                estudiantes[f][6] = String.valueOf(n4);
                break;
            }
        }
    }

    public void imprimir(long codigo, String nombre, String programa, double n1, double n2, double n3, double n4){
        System.out.println("El codigo del estudiante es: " + codigo);
        System.out.println("El nombre del estudiante es: " + nombre);
        System.out.println("El programa del estudiante es: " + programa );
        double def = ((n1+n2+n3)/3)*0.7 + (n4*0.3);
        System.out.println("La calificacion final el estudiante es; " +  def);

    
    }
}

