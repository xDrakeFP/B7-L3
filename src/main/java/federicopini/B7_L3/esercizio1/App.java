package federicopini.B7_L3.esercizio1;


import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Info info = new Info();
        info.setNome("Mario");
        info.setCognome("Rossi");
        info.setDataDiNascita(LocalDate.of(1995,3,12));

        UserData userData = new UserData();
        userData.getData(new InfoDataSourceAdapter(info));
        System.out.println(userData);
    }
}
