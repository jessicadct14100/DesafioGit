public class RegistroEstudiante {
    private String nombre;
    private int edad;
    private String matricula;
    private String carrera;
    private int  Semestre;

    public RegistroEstudiante() {
    }
    public RegistroEstudiante(String nombre,int edad,String matricula,String carrera,int Semestre){
        this.nombre =nombre;
        this.edad=edad;
        this.matricula=matricula;
        this.carrera=carrera;
        this.Semestre=Semestre;
    }
    public  String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;

    }
    public int getSemestre(){
        return Semestre;
    }

    public void setSemestre(int semestre) {
        Semestre = semestre;
    }
}
