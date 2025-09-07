module hr.lknezevic.entitygengui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;
    requires entitygen.core;
    requires org.apache.commons.lang3;
    requires java.sql;
    requires entitygen.template;

    opens hr.lknezevic.entitygengui to javafx.fxml;
    exports hr.lknezevic.entitygengui;

    exports hr.lknezevic.entitygengui.controller;
    opens hr.lknezevic.entitygengui.controller to javafx.fxml;
}