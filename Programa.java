// Exercicio Casa POO
//Incluir codigo no github e enviar no grupo da disciplina

// 1. Implementar Raça 
// 2. Implementar ação de Voar e Andar


// Classe pai
class SerVivo {
    // Atributos
    String apelido;
    String especie;

    // Construtor
    public SerVivo(String apelido, String especie) {
        this.apelido = apelido;
        this.especie = especie;
    }

    // Métodos
    public void alimentar() {
        System.out.println(apelido + " está se alimentando.");
    }

    public void mover() {
        System.out.println(apelido + " está se movendo.");
    }
}

// Classe filha CachorroDomestico, que herda de SerVivo
class CachorroDomestico extends SerVivo {
    // Construtor da classe filha
    public CachorroDomestico(String apelido, String especie) {
        super(apelido, especie);
    }

    // Método específico da classe CachorroDomestico
    public void uivar() {
        System.out.println(apelido + " está uivando: Auu!!!");
    }
}

// Classe filha Passaro, que herda de SerVivo
class Passaro extends SerVivo {
    // Construtor
    public Passaro(String apelido, String especie) {
        super(apelido, especie);
    }

    // Método específico de Passaro
    public void planar() {
        System.out.println(apelido + " está planando no céu!");
    }
}

// Classe principal
public class Programa {
    public static void main(String[] args) {
        // Criando um objeto da classe CachorroDomestico
        CachorroDomestico cachorro = new CachorroDomestico("Thor", "Husky Siberiano");

        // Usando métodos da classe pai
        System.out.println("Apelido do cachorro: " + cachorro.apelido);
        System.out.println("Espécie do cachorro: " + cachorro.especie);
        cachorro.alimentar();
        cachorro.mover();

        // Usando método específico da classe filha
        cachorro.uivar();

        System.out.println();

        // Criando um objeto da classe Passaro
        Passaro passaro = new Passaro("Fênix", "Ave Lendária");

        // Usando métodos herdados
        System.out.println("Apelido do pássaro: " + passaro.apelido);
        System.out.println("Espécie do pássaro: " + passaro.especie);
        passaro.alimentar();
        passaro.mover();

        // Usando método específico de Passaro
        passaro.planar();
    }
}
