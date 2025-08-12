package model;
import java.time.LocalDate;
import java.util.Objects;


/**
 *
 * @author 2024020316
 */
public class Revista extends Publicacao {

    private final int edicao;
    private String editora;


    public Revista(String titulo, LocalDate data, int edicao, String editora) {
        super(titulo, data);
        this.edicao = edicao;
        this.editora = editora;
    }

    public int getEdicao() {
        return edicao;
    }

    public String getEditora() {
        return editora;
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
        final Revista other = (Revista) obj;
        if (this.edicao != other.edicao) {
            return false;
        }
        return Objects.equals(this.editora, other.editora);
    }

    @Override
    public String toString() {
        return String.format("Revista: %s (%d/%d) - %s - Edição n: %d",
                this.getTitulo(),
                this.getData().getMonthValue(),
                this.getData().getYear(),
                this.getEditora(),
                this.getEdicao());
    }



}
