package animales;

public class Perro extends Animal{
    String raza;

    public Perro() {
    }

    public Perro(String raza) {
        this.raza = raza;
    }

    public Perro(String raza, String nombre, int edad) {
        super(nombre, edad);
        this.raza = raza;
    }
        
    public void ladrar(){
        System.out.println("El perro está ladrando");
    }
    
    
    
}
