package hr.lknezevic.entitygengui.viewmodel;

import hr.lknezevic.entitygen.core.config.UserConfig;
import hr.lknezevic.entitygen.core.enums.ComponentType;
import hr.lknezevic.entitygen.core.model.Schema;
import hr.lknezevic.entitygen.core.model.Table;
import hr.lknezevic.entitygen.core.model.domain.Entity;
import hr.lknezevic.entitygen.core.utils.LoggingUtility;
import hr.lknezevic.entitygen.core.wrapper.ConnectionProviderObject;
import hr.lknezevic.entitygengui.enums.DatabaseDriver;
import hr.lknezevic.entitygengui.service.ExtractionService;
import hr.lknezevic.entitygengui.service.TemplateService;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Tab;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class MainViewModel {
    private static final UserConfig CONFIG = UserConfig.defaultConfig();

    // --- DB Connection ---
    private final StringProperty url = new SimpleStringProperty();
    private final ObjectProperty<DatabaseDriver> driver = new SimpleObjectProperty<>();
    private final StringProperty username = new SimpleStringProperty();
    private final StringProperty password = new SimpleStringProperty();
    private final StringProperty basePackage = new SimpleStringProperty();

    // --- Schemas & Tables ---
    private final ObservableList<Schema> schemasList = FXCollections.observableArrayList();
    private final ObservableList<Table> tablesList = FXCollections.observableArrayList();
    private final ObjectProperty<Schema> selectedSchema = new SimpleObjectProperty<>();
    private final ObjectProperty<Table> selectedTable = new SimpleObjectProperty<>();

    // --- Active Tab ---
    private final ObjectProperty<Tab> activeTab = new SimpleObjectProperty<>();

    private final ExtractionService extractionService;
    private final TemplateService templateService;

    private List<Entity> allEntities = List.of();

    public MainViewModel(ExtractionService extractionService, TemplateService templateService) {
        this.extractionService = extractionService;
        this.templateService = templateService;

        selectedSchema.addListener((obs, oldSchema, newSchema) -> loadTablesForSchema(newSchema));
        basePackage.addListener((obs, oldVal, newVal) -> {
            if (StringUtils.isNotEmpty(newVal) && !newVal.equals(oldVal))
                configureConfig(newVal);
        });
    }

    // --- Actions ---
    public void connectToDatabase() {
        resetObservables();

        if (StringUtils.isAnyEmpty(url.get(), username.get(), password.get(), basePackage.get()) || driver.get() == null) {
            LoggingUtility.warn("Connection details are incomplete.");
            return;
        }

        ConnectionProviderObject cpo = new ConnectionProviderObject(
                url.get(),
                username.get(),
                password.get(),
                driver.get().getDriverClass()
        );

        List<Schema> fetchedSchemas = extractionService.extractSchemas(cpo, CONFIG, driver.get().getDisplayName().toLowerCase());
        schemasList.setAll(fetchedSchemas);
    }

    public void loadTablesForSchema(Schema schema) {
        if (schema != null) {
            tablesList.setAll(schema.getTables());
            allEntities = extractionService.convertToEntities(CONFIG, List.copyOf(tablesList));
        } else {
            tablesList.clear();
            allEntities = List.of();
        }

        selectedTable.set(null);
    }

    public String generateCodeForTab(Tab tab) {
        if (tab == null || selectedTable.get() == null) {
            return null;
        }

        ComponentType componentType = getComponentTypeForTab(tab);
        if (componentType == null) {
            return null;
        }

        Entity targetEntity = extractionService.convertToEntity(CONFIG, selectedTable.get());
        return templateService.generateComponentForTable(componentType, CONFIG, targetEntity, allEntities);
    }

    private ComponentType getComponentTypeForTab(Tab tab) {
        String tabText = tab.getText();
        LoggingUtility.debug("Generating code for tab: " + tabText);

        try {
            return switch (tabText) {
                case "Entity" -> ComponentType.ENTITY;
                case "EmbeddedId" -> ComponentType.EMBEDDABLE;
                case "DTO" -> ComponentType.DTO;
                case "Repository" -> ComponentType.REPOSITORY;
                case "Service" -> ComponentType.SERVICE;
                case "Service Impl" -> ComponentType.SERVICE_IMPL;
                case "Controller" -> ComponentType.CONTROLLER;
                default -> throw new IllegalArgumentException("Unknown tab: " + tabText);
            };
        } catch (IllegalArgumentException e) {
            LoggingUtility.debug("Unknown tab: " + tabText);
            return null;
        }
    }

    private void resetObservables() {
        schemasList.clear();
        tablesList.clear();
        selectedSchema.set(null);
        selectedTable.set(null);
        allEntities = List.of();
    }

    private void configureConfig(String basePackage) {
        CONFIG.setEntityPackage(basePackage + ".entity");
        CONFIG.setEmbeddablePackage(basePackage + ".embeddable");
        CONFIG.setDtoPackage(basePackage + ".dto");
        CONFIG.setServicePackage(basePackage + ".service");
        CONFIG.setServiceImplPackage(basePackage + ".service.impl");
        CONFIG.setControllerPackage(basePackage + ".controller");
        CONFIG.setRepositoryPackage(basePackage + ".repository");
    }

    // --- DB Connection getters/setters ---
    public StringProperty urlProperty() { return url; }
    public ObjectProperty<DatabaseDriver> driverProperty() { return driver; }
    public StringProperty usernameProperty() { return username; }
    public StringProperty passwordProperty() { return password; }
    public StringProperty basePackageProperty() { return basePackage; }

    public String getUrl() { return url.get(); }
    public DatabaseDriver getDriver() { return driver.get(); }
    public String getUsername() { return username.get(); }
    public String getPassword() { return password.get(); }
    public String getBasePackage() { return basePackage.get(); }

    public void setUrl(String url) { this.url.set(url); }
    public void setDriver(DatabaseDriver driver) { this.driver.set(driver); }
    public void setUsername(String username) { this.username.set(username); }
    public void setPassword(String password) { this.password.set(password); }
    public void setBasePackage(String basePackage) { this.basePackage.set(basePackage); }

    // --- Schemas & Tables ---
    public ObservableList<Schema> getSchemas() { return schemasList; }
    public ObservableList<Table> getTables() { return tablesList; }

    public ObjectProperty<Schema> selectedSchemaProperty() { return selectedSchema; }
    public Schema getSelectedSchema() { return selectedSchema.get(); }
    public void setSelectedSchema(Schema schema) { selectedSchema.set(schema); }

    public ObjectProperty<Table> selectedTableProperty() { return selectedTable; }
    public Table getSelectedTable() { return selectedTable.get(); }
    public void setSelectedTable(Table table) { selectedTable.set(table); }

    // --- Active Tab ---
    public ObjectProperty<Tab> activeTabProperty() { return activeTab; }
    public Tab getActiveTab() { return activeTab.get(); }
    public void setActiveTab(Tab tab) { activeTab.set(tab); }
}
