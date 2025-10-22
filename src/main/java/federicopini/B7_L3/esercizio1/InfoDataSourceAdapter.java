package federicopini.B7_L3.esercizio1;

import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

@AllArgsConstructor
public class InfoDataSourceAdapter implements DataSource{
    private Info info;


    @Override
    public String getNomeCompleto() {
       String nome = info.getNome() == null ? "" : info.getNome().trim();
       String cognome = info.getCognome() == null ? "" : info.getCognome().trim();
       return (nome + " "+cognome);
    }

    @Override
    public int getEta() {
        LocalDate data = info.getDataDiNascita();
        return Period.between(data, LocalDate.now()).getYears();

    }
}
