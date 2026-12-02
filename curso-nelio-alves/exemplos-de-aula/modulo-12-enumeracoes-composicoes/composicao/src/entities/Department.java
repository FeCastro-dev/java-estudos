package entities;

public class Department {
    
    private String name;

    // Construtor padrão(Vazio)
    public Department () {

    }

    // Construtor com argumentos
    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
