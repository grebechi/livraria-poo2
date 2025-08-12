package model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;


/**
 *
 * @author 2024020316
 */
public class Livro extends Publicacao {

    private final int paginas;
    private ArrayList<String> autores;

    public Livro(String titulo, LocalDate data, int paginas, String... autores) {
        super(titulo, data);
        this.paginas = paginas;
        this.autores = new ArrayList<>();
        for(String autor : autores){
            this.autores.add(autor);
        }
    }

    public int getPaginas() {
        return paginas;
    }

    public ArrayList<String> getAutores() {
        return autores;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Livro other = (Livro) obj;
        if (this.paginas != other.paginas) {
            return false;
        }
        return Objects.equals(this.autores, other.autores);
    }



    @Override
    public String toString() {
        return String.format("Livro: %s (%d) - %d paginas - %s",
                this.getTitulo(),
                this.getData().getYear(),
                this.getPaginas(),
                this.getAutores().toString());
    }

}
