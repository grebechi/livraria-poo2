package model;
import java.time.LocalDate;


/**
 *
 * @author 2024020316
 */
public class Impressao {
    private LocalDate data;
    private Publicacao publicacao;
    private String codigo;
    private static int instancias = 0;

    public Impressao(Publicacao publicacao) {
        this.publicacao = publicacao;
        this.data = LocalDate.now();
        this.codigo = String.format("%c%d", publicacao.getClass().getSimpleName().charAt(0), ++instancias);
    }

    public LocalDate getData() {
        return data;
    }

    public Publicacao getPublicacao() {
        return publicacao;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return String.format("Exemplar: %s | Data impressão: %d/%d/%d\n%s",
                codigo,
                data.getDayOfMonth(),
                data.getMonthValue(),
                data.getYear(),
                publicacao.toString());
    }
}
