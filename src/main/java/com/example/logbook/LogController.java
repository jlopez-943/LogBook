package com.example.logbook;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.LinkedHashMap;

public class LogController
{
    @FXML
    private Label name;
    @FXML
    private Label age;
    @FXML
    private Label birthday;
    @FXML
    private Label met;
    @FXML
    private Label known;
    @FXML
    private Label logged;
    @FXML
    private Label note;
    @FXML
    private Label categories;

    @FXML
    private Button cancel;

    private LogBookController logbook;
    private Person person;

    public void passLogBookController(LogBookController controller) { logbook = controller; }
    public void passPerson(Person p) { person = p; }

    public void loadLog()
    {
        if (person.getFirst().isEmpty()) { name.setText(person.getLast()); }
        else if (person.getLast().isEmpty()) { name.setText(person.getFirst()); }
        else { name.setText(person.getFirst() + " " + person.getLast()); }

        age.setText("Age: " + person.getAge());
        birthday.setText("Birthday: " + person.getBirthday());
        met.setText("Met: " + person.getMeetDate());

        if (person.getKnown() == 1) { known.setText("Known: " + person.getKnown() + " year"); }
        else { known.setText("Known: " + person.getKnown() + " years");}

        logged.setText("Logged: " + person.getLogDate());
        note.setText("Note: " + person.getNote());

        LinkedHashMap<String, String> catList = person.getCategories();
        String cats = "";
        for (String category: catList.keySet()) { cats += (category + ": " + catList.get(category) + "\n"); }
        cats = cats.trim();

        categories.setText(cats);
        cancel.requestFocus();
    }
    public void editLog() throws IOException
    {
        FXMLLoader fxmlLoader = new FXMLLoader(LogBookApplication.class.getResource("logedit.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 520);

        LogEditController logEditController = fxmlLoader.getController();
        logEditController.passPerson(person);
        logEditController.passLogController(this);
        logEditController.passLogBookController(logbook);
        logEditController.loadEditing();

        Stage s = new Stage();
        s.setTitle("Edit Log");
        s.setScene(scene);
        s.setResizable(false);
        s.show();
    }
    public void deleteLog() throws RuntimeException
    {
        Stage stage = new Stage();
        stage.setTitle("Delete Category");

        final Label delete = new Label("Delete Log?");

        final Button confirm = new Button("Yes");
        confirm.setPrefWidth(100);

        final Button cancel = new Button("Cancel");
        cancel.setPrefWidth(100);

        final StackPane root = new StackPane();
        final VBox box = new VBox();
        box.setAlignment(Pos.CENTER);

        box.getChildren().addAll(delete, confirm, cancel);
        root.getChildren().add(box);

        stage.setScene(new Scene(root, 150, 100));
        cancel.requestFocus();
        stage.show();

        confirm.setOnAction(event ->
        {
            try { LogData.delete(person); }
            catch (IOException e) { throw new RuntimeException(e); }

            try { logbook.reload(); }
            catch (IOException | ClassNotFoundException e) { throw new RuntimeException(e); }
            closeLog();
            stage.close();
        });
        cancel.setOnAction(event ->
        {
            stage.close();
        });
    }
    public void closeLog()
    {
        ((Stage) name.getScene().getWindow()).close();
    }
}
