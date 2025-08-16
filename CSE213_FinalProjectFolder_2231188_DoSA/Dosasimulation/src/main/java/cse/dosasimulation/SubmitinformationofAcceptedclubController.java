package cse.dosasimulation;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class SubmitinformationofAcceptedclubController
{
    @javafx.fxml.FXML
    private ComboBox<String> toComboBox;
    @javafx.fxml.FXML
    private TextField clubdetailsTextfield;
    @javafx.fxml.FXML
    private TextField clubNameTextfield;
    @javafx.fxml.FXML
    private DatePicker Datepicker;

    @javafx.fxml.FXML
    public void initialize() {
        toComboBox.getItems().addAll("Vice chancelor","General Secretory");


    }

    @javafx.fxml.FXML
    public void submitinformationofclubOnAction(ActionEvent actionEvent) {

        //    String clubname;
        //    String to;
        //    LocalDate date;
        //    String clubdetails;


        String clubname = clubNameTextfield.getText();
        String to = toComboBox.getValue();
        LocalDate date = Datepicker.getValue();
        String clubdetails = clubdetailsTextfield.getText();



        acceptedClub c = new acceptedClub(clubname,to,date,clubdetails);

        // file write



        try{
            File f = new File("acceptedclub.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);

            } else  {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }


            oos.writeObject(c);
            oos.close();


        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}