import javax.swing.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteIntoFile {

    public void scriviDentroUnFile(String testo) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleziona il file in cui salvare la storia");

        int selezioneUtente = fileChooser.showSaveDialog(null);

        if (selezioneUtente != JFileChooser.APPROVE_OPTION) {
            System.out.println("Operazione annullata dall'utente.");
            return;
        }

        File fileSelezionato = fileChooser.getSelectedFile();
        System.out.println("File selezionato: " + fileSelezionato.getAbsolutePath());

        FileWriter scrittoreFile = null;
        try {
            scrittoreFile = new FileWriter(fileSelezionato);
            scrittoreFile.write(testo + System.lineSeparator());
            scrittoreFile.close();
            System.out.println("Storia salvata correttamente.");
        } catch (IOException e) {
            System.err.println("Errore durante la scrittura del file: " + e.getMessage());
        }
    }
}
