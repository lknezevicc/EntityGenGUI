package hr.lknezevic.entitygengui.controller;

import hr.lknezevic.entitygen.core.model.Schema;
import hr.lknezevic.entitygen.core.model.Table;
import hr.lknezevic.entitygengui.enums.DatabaseDriver;
import hr.lknezevic.entitygengui.service.impl.ExtractionServiceImpl;
import hr.lknezevic.entitygengui.service.impl.TemplateServiceImpl;
import hr.lknezevic.entitygengui.viewmodel.MainViewModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.util.StringConverter;

public class MainController {
    @FXML private TextField urlField;
    @FXML private ComboBox<DatabaseDriver> driverComboBox;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField basePackageField;
    @FXML private Button connectButton;

    @FXML private ListView<Schema> schemasListView;
    @FXML private ListView<Table> tablesListView;

    @FXML private TabPane tabPane;

    private final MainViewModel viewModel;

    public MainController() {
        this.viewModel = new MainViewModel(new ExtractionServiceImpl(), new TemplateServiceImpl());
    }

    @FXML
    public void initialize() {
        urlField.textProperty().bindBidirectional(viewModel.urlProperty());
        driverComboBox.valueProperty().bindBidirectional(viewModel.driverProperty());
        usernameField.textProperty().bindBidirectional(viewModel.usernameProperty());
        passwordField.textProperty().bindBidirectional(viewModel.passwordProperty());
        basePackageField.textProperty().bindBidirectional(viewModel.basePackageProperty());

        configureComboBox();
        configureListView();
        connectButton.setOnAction(this::connect);

        schemasListView.setItems(viewModel.getSchemas());
        schemasListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && event.getButton().equals(MouseButton.PRIMARY)) {
                Schema selected = schemasListView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    viewModel.setSelectedSchema(selected);
                }
            }
        });

        tablesListView.setItems(viewModel.getTables());
        tablesListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && event.getButton().equals(MouseButton.PRIMARY)) {
                Table selected = tablesListView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    viewModel.setSelectedTable(selected);
                    setTabContent(tabPane.getSelectionModel().getSelectedItem());
                }
            }
        });

        tabPane.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (oldValue != null) {
                clearTabContent(oldValue);
            }
            if (newValue != null) {
                viewModel.setActiveTab(newValue);
                refreshTabContent(newValue);
            }
        });
    }

    private void connect(ActionEvent event) {
        viewModel.connectToDatabase();
    }

    private void configureListView() {
        schemasListView.setCellFactory(lc -> new ListCell<>() {

            @Override
            protected void updateItem(Schema item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });

        tablesListView.setCellFactory(lc -> new ListCell<>() {

            @Override
            protected void updateItem(Table item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });
    }

    private void configureComboBox() {
        driverComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(DatabaseDriver object) {
                return object.getDisplayName();
            }

            @Override
            public DatabaseDriver fromString(String string) {
                for (DatabaseDriver d : DatabaseDriver.values()) {
                    if (d.getDisplayName().equals(string)) return d;
                }
                return null;
            }
        });

        driverComboBox.getItems().addAll(DatabaseDriver.values());
        driverComboBox.getSelectionModel().selectFirst();
    }

    private void setTabContent(Tab tab) {
        if (tab == null) return;

        TextArea textArea = getTabTextArea(tab);
        if (textArea == null) return;

        String generatedCode = viewModel.generateCodeForTab(tab);
        if (generatedCode != null) {
            textArea.setText(generatedCode);
        } else {
            textArea.clear();
        }
    }

    private void clearTabContent(Tab tab) {
        TextArea textArea = getTabTextArea(tab);
        if (textArea != null) {
            textArea.clear();
        }
    }

    private void refreshTabContent(Tab tab) {
        setTabContent(tab);
    }

    private TextArea getTabTextArea(Tab tab) {
        if (tab.getContent().lookup(".text-area") != null) {
            return (TextArea) tab.getContent().lookup(".text-area");
        }

        return null;
    }
}
