import java.util.ArrayList;
import java.util.List;

class Persona {
    String nome;
    String cognome;
    int eta;
    float altezza;

    public Persona(String nome, String cognome, int eta, float altezza) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.altezza = altezza;
    }

    public String getNome () {
        return this.nome;
    }

    public String getCognome () {
        return this.cognome;
    }

    public int getEta () {
        return this.eta;
    }

    public float getAltezza () {
        return this.altezza;
    }

    public void setCognome (String cognome) {
        this.cognome = cognome;
    }

    public String toString () {
        return this.nome + " " + this.cognome + " " + this.eta;
    }


}

class Studente extends Persona {
    String universita;

    public String getUniversita () {
        return this.universita;
    }

    public Studente(String nome, String cognome, int eta,float altezza, String universita) {
        super(nome, cognome, eta, altezza);
        this.universita = universita;
    }
}

class Professore extends Persona {
    String materia;

    public String getMateria () {
        return this.materia;
    }

    public Professore(String nome, String cognome, int eta,float altezza, String materia) {
        super(nome, cognome, eta, altezza);
        this.materia = materia;
    }

}

public class Main {
    public static void main(String[] args) {
        Persona mario;
        Studente daniele, gianluca, elisabetta;
        Professore simone;


        mario = new Persona("Mario", "Rossi", 58, 1.75F);
        daniele = new Studente("Daniele", "Poponesi", 17, 1.80f, "informatica");
        gianluca = new Studente("Gianluca", "amura", 16, 1.82f, "fisica");
        simone = new Professore("Simone", "Pascarosa", 40, 1.77f, "informatica");
        elisabetta = new Studente("Elisabetta", "Panci", 16, 1.61f, "Lingue");




        List<Persona> lista = new ArrayList<Persona>();
        lista.add(mario);
        lista.add(daniele);
        lista.add(gianluca);
        lista.add(simone);
        lista.add(elisabetta);

        for  (Persona p : lista) {
            System.out.println(p.getNome() + " " + p.getCognome() +  " eta': " + p.getEta() + " altezza: " + p.getAltezza());
        }


    }
}