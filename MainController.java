package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Student;

public class MainController {

    @FXML private TextField nameField;
    @FXML private TextField idField;
    @FXML private TextField deptField;
    @FXML private TextField emailField;
    @FXML private TextField cgpaField;
    @FXML private TextField searchField;

    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> idColumn;
    @FXML private TableColumn<Student, String> deptColumn;
    @FXML private TableColumn<Student, String> emailColumn;
    @FXML private TableColumn<Student, Double> cgpaColumn;

    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        nameColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        deptColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDepartment()));
        emailColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        cgpaColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCgpa()));

        studentTable.setItems(studentList);

        studentTable.setOnMouseClicked(e -> {
            Student selected = studentTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                nameField.setText(selected.getName());
                idField.setText(selected.getId());
                deptField.setText(selected.getDepartment());
                emailField.setText(selected.getEmail());
                cgpaField.setText(String.valueOf(selected.getCgpa()));
            }
        });
    }

    @FXML
    private void handleAddStudent() {
        try {
            Student s = new Student(
                    nameField.getText(),
                    idField.getText(),
                    deptField.getText(),
                    emailField.getText(),
                    Double.parseDouble(cgpaField.getText())
            );
            studentList.add(s);
            clearFields();
        } catch (Exception e) {
            showAlert("Error", "Invalid input! Please check values.");
        }
    }

    @FXML
    private void handleUpdateStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.setName(nameField.getText());
                selected.setId(idField.getText());
                selected.setDepartment(deptField.getText());
                selected.setEmail(emailField.getText());
                selected.setCgpa(Double.parseDouble(cgpaField.getText()));
                studentTable.refresh();
                clearFields();
            } catch (Exception e) {
                showAlert("Error", "Invalid input while updating!");
            }
        } else {
            showAlert("Warning", "No student selected to update!");
        }
    }

    @FXML
    private void handleDeleteStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            studentList.remove(selected);
            clearFields();
        } else {
            showAlert("Warning", "No student selected to delete!");
        }
    }

    @FXML
    private void handleSearchStudent() {
        String keyword = searchField.getText().toLowerCase();
        if (keyword.isEmpty()) {
            studentTable.setItems(studentList);
            return;
        }
        ObservableList<Student> filtered = FXCollections.observableArrayList();
        for (Student s : studentList) {
            if (s.getName().toLowerCase().contains(keyword) ||
                s.getId().toLowerCase().contains(keyword) ||
                s.getDepartment().toLowerCase().contains(keyword)) {
                filtered.add(s);
            }
        }
        studentTable.setItems(filtered);
    }

    @FXML
    private void handleClearSearch() {
        searchField.clear();
        studentTable.setItems(studentList);
    }

    private void clearFields() {
        nameField.clear();
        idField.clear();
        deptField.clear();
        emailField.clear();
        cgpaField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
