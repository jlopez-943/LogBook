package com.example.logbook;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

public class LogBookController
{
    @FXML
    private TableView<Person> table;
    @FXML
    private TableColumn<Person, String> firstNameCol;
    @FXML
    private TableColumn<Person, String> lastNameCol;
    @FXML
    private TableColumn<Person, String> logDateCol;
    @FXML
    private TableColumn<Person, String> meetDateCol;
    @FXML
    private TableColumn<Person, String> birthdayCol;
    @FXML
    private TableColumn<Person, String> noteCol;
    @FXML
    private TableColumn<Person, Button> logButtonCol;

    @FXML
    private Button addLog;

    public void initialize() throws IOException, ClassNotFoundException
    {
        LogData.loadList();
        reload();
    }
    public void reload() throws IOException, ClassNotFoundException
    {
        // Hardcode test
        // LogData.test();

        table.getItems().clear();

        for (Person p : LogData.getList()) { table.getItems().add(p); }

        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("first"));
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("last"));
        logDateCol.setCellValueFactory(new PropertyValueFactory<>("logDate"));
        meetDateCol.setCellValueFactory(new PropertyValueFactory<>("meetDate"));
        birthdayCol.setCellValueFactory(new PropertyValueFactory<>("birthday"));
        noteCol.setCellValueFactory(new PropertyValueFactory<>("note"));

        createButtonColumn();
    }
    public void createButtonColumn()
    {
        logButtonCol.setCellFactory(param -> new TableCell<Person, Button>()
        {
            private final Button view = new Button("View");
            {
                view.setOnAction(event -> {
                    Person person = table.getItems().get(getIndex());
                    try { viewPerson(person); }
                    catch (IOException e) { throw new RuntimeException(e); }
                });
            }
            protected void updateItem(Button item, boolean empty)
            {
                super.updateItem(item, empty);
                if (empty) { setGraphic(null); }
                else { setGraphic(view); }
            }
        });
    }

    public void addPerson() throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(LogBookApplication.class.getResource("logcreate.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 520);

        LogCreateController logCreateController = fxmlLoader.getController();
        logCreateController.passLogBookController(this);

        Stage s = new Stage();
        s.setTitle("Add Log");
        s.setScene(scene);
        s.setResizable(false);
        s.show();
    }
    public void viewPerson(Person person) throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(LogBookApplication.class.getResource("log.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 520);

        LogController logController = fxmlLoader.getController();
        logController.passPerson(person);
        logController.passLogBookController(this);
        logController.loadLog();

        Stage s = new Stage();
        s.setTitle("Add Log");
        s.setScene(scene);
        s.setResizable(false);
        s.show();
    }
}
