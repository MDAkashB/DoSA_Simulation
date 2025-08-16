package cse.dosasimulation;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class ViewClubarrangementsController
{
    @javafx.fxml.FXML
    private TableColumn<acceptedClub,String> toCol;
    @javafx.fxml.FXML
    private TableColumn<acceptedClub, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<acceptedClub,String> clubnameCol;
    @javafx.fxml.FXML
    private TableColumn<acceptedClub,String> clubDetailsCol;
    @javafx.fxml.FXML
    private TableView<acceptedClub> tableview;

    @javafx.fxml.FXML
    public void initialize() {

        // String clubname;
        //    String to;
        //    LocalDate date;
        //    String clubdetails;


        clubnameCol.setCellValueFactory(new PropertyValueFactory<>("clubname"));
        toCol.setCellValueFactory(new PropertyValueFactory<>("to"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        clubDetailsCol.setCellValueFactory(new PropertyValueFactory<>("clubdetails"));


    }




    @javafx.fxml.FXML
    public void viewClubArrangementsOnAction(ActionEvent actionEvent) {



        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try{
            File f = new File("acceptedclub.bin");
            if(f.exists()) {
                fis = new FileInputStream(f);
            }
            else {

            }
            if (fis != null) ois =new ObjectInputStream(fis);

            tableview.getItems().clear();

            while (true) {
                tableview.getItems().add((acceptedClub) ois.readObject());

            }


        }
        catch (Exception e) {
            try {
                if (ois != null) ois.close();
            }catch (Exception e2){

            }
        }





    }


}