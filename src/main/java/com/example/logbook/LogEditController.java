package com.example.logbook;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.LinkedHashMap;

public class LogEditController
{
    @FXML
    private TextField first;
    @FXML
    private TextField last;
    @FXML
    private TextField meetingMonth;
    @FXML
    private TextField meetingDay;
    @FXML
    private TextField meetingYear;
    @FXML
    private TextField birthMonth;
    @FXML
    private TextField birthDay;
    @FXML
    private TextField birthYear;
    @FXML
    private TextField note;

    @FXML
    private Label error;

    @FXML
    private Button addCategory;

    private LogController log;
    private LogBookController logbook;
    private Stage stage;
    private Person person;

    public void loadEditing()
    {
        first.setText(person.getFirst());
        last.setText(person.getLast());

        meetingYear.setText(person.getMeetDate().substring(0,4));
        meetingMonth.setText(person.getMeetDate().substring(5,7));
        meetingDay.setText(person.getMeetDate().substring(8,10));

        birthYear.setText(person.getBirthday().substring(0,4));
        birthMonth.setText(person.getBirthday().substring(5,7));
        birthDay.setText(person.getBirthday().substring(8,10));

        note.setText(person.getNote());
    }

    public void passPerson(Person person) { this.person = person; }
    public void passLogController(LogController controller) { log = controller; }
    public void passLogBookController(LogBookController controller) { logbook = controller; }
    public void openEditCategory()
    {
        Stage stage = new Stage();
        stage.setTitle("Add Category");

        final Label error = new Label();

        final TextField categoryName = new TextField();
        categoryName.setMaxWidth(300);
        categoryName.setPromptText("Category");

        final TextField categoryValue = new TextField();
        categoryValue.setMaxWidth(300);
        categoryValue.setPromptText("Value");

        final TextField categoryRemove = new TextField();
        categoryRemove.setMaxWidth(300);
        categoryRemove.setPromptText("Enter category to remove");

        final Label error1 = new Label();
        error1.setTextFill(Color.RED);
        error.setAlignment(Pos.CENTER);

        final Button save = new Button("Save");
        save.requestFocus();

        final Button cancel = new Button("Cancel");

        final StackPane root = new StackPane();
        final VBox box = new VBox();
        box.setAlignment(Pos.CENTER);

        box.getChildren().addAll(categoryName, categoryValue, categoryRemove, error1, save, cancel);
        root.getChildren().add(box);

        stage.setScene(new Scene(root, 580, 240));
        stage.show();

        save.setOnAction(event -> {
            String category = categoryName.getText().trim();
            String value = categoryValue.getText().trim();
            String remove = categoryRemove.getText().trim();

            String result = person.removeCategory(remove);

            if ((!category.isEmpty() && value.isEmpty()) || (category.isEmpty() && !value.isEmpty()))
            { error1.setText("Please fill in missing fields."); }
            else if (!remove.isEmpty() && result == null) { error1.setText("Category to be removed does not exist."); }
            else
            {
                if (!category.isEmpty()) { person.addCategory(category, value); }
                stage.close();
                System.out.println(person.getCategories());
            }
        });
        cancel.setOnAction(event -> { stage.close(); });
    }
    public void viewCategories()
    {
        Stage stage = new Stage();
        stage.setTitle("Previewing Categories");

        final Label categories = new Label();
        categories.setAlignment(Pos.CENTER);

        LinkedHashMap<String, String> catList = person.getCategories();
        String cats = "";
        for (String category: catList.keySet()) { cats += (category + ": " + catList.get(category) + "\n"); }
        cats = cats.trim();

        categories.setText(cats);

        final Button close = new Button("Close");
        close.setAlignment(Pos.CENTER);

        final ScrollPane scroll = new ScrollPane();
        scroll.setPrefHeight(250);
        scroll.setMaxWidth(200);

        final VBox box = new VBox();
        box.setAlignment(Pos.CENTER);

        final StackPane root = new StackPane();

        scroll.setContent(categories);
        box.getChildren().addAll(scroll, close);
        root.getChildren().add(box);

        stage.setScene(new Scene(root, 300, 300));
        stage.show();

        close.requestFocus();

        close.setOnAction(event -> { stage.close(); });
    }
    public void save() throws IOException, ClassNotFoundException
    {
        stage = (Stage) first.getScene().getWindow();

        String firstN = first.getText().trim();
        String lastN = last.getText().trim();

        System.out.println("First: " + firstN + "\nLast: " + lastN);

        LocalDate date = LocalDate.now();
        person.setLogDate(date.toString());

        int birthY, birthM, birthD;
        if (!(birthYear.getText().isEmpty() && birthMonth.getText().isEmpty() && birthDay.getText().isEmpty()))
        {
            try
            {
                birthY = Integer.parseInt(birthYear.getText().trim());
                birthM = Integer.parseInt(birthMonth.getText().trim());
                birthD = Integer.parseInt(birthDay.getText().trim());
                if (birthY < 0 || birthM <= 0 || birthM >= 13 || birthD <= 0 || birthD > 31 || (birthM == 2 && birthD > 29))
                {
                    throw new NumberFormatException();
                }
                else
                {
                    String birthday = String.format("%04d", birthY) + "-" + String.format("%02d", birthM) + "-" + String.format("%02d", birthD);
                    LocalDate birthdate = LocalDate.parse(birthday);
                    person.setBirthday(birthdate.toString());

                    int age = birthdate.until(date).getYears();
                    person.setAge(age);
                }
            }
            catch (NumberFormatException e)
            {
                error.setText("Invalid birthday");
                throw new NumberFormatException();
            }
        }

        int year; int month; int day;
        if (!(meetingYear.getText().isEmpty() && meetingMonth.getText().isEmpty() && meetingDay.getText().isEmpty()))
        {
            try
            {
                year = Integer.parseInt(meetingYear.getText().trim());
                month = Integer.parseInt(meetingMonth.getText().trim());
                day = Integer.parseInt(meetingDay.getText().trim());
                if (year < 0 || month <= 0 || month >= 13 || day <= 0 || day > 31 || (month == 2 && day > 29))
                { throw new NumberFormatException(); }
                else
                {
                    String meetingDate = String.format("%04d", year) + "-" + String.format("%02d", month) + "-" + String.format("%02d", day);
                    LocalDate metDate = LocalDate.parse(meetingDate);
                    person.setMeetDate(metDate.toString());

                    int known = metDate.until(date).getYears();
                    person.setKnown(known);
                }
            }
            catch (NumberFormatException e)
            {
                error.setText("Invalid meeting date");
                throw new NumberFormatException();
            }
        }

        person.setNote(note.getText().trim());

        System.out.println(LogData.getList().indexOf(person) + ": " + person.getFirst());

        if (firstN.isEmpty() && lastN.isEmpty()) { error.setText("Please set a first or last Name"); }
        else
        {
            person.setFirst(firstN);
            person.setLast(lastN);
            try { LogData.saveList(); }
            catch(IOException e) { throw new RuntimeException(e); }

            stage.close();

            logbook.reload();
            log.loadLog();
        }
    }
    public void cancel()
    {
        stage = (Stage) first.getScene().getWindow();
        stage.close();
    }
}
