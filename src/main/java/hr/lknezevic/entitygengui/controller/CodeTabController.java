package hr.lknezevic.entitygengui.controller;

import hr.lknezevic.entitygen.core.utils.LoggingUtility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import org.apache.commons.lang3.StringUtils;

public class CodeTabController {
    @FXML TextArea codeTextArea;
    @FXML Button copyButton;

    public CodeTabController() {}

    @FXML
    public void initialize() {
        copyButton.setOnAction(this::onCopyButtonClicked);
    }

    private void onCopyButtonClicked(ActionEvent event) {
        if (StringUtils.isEmpty(codeTextArea.getText())) {
            LoggingUtility.warn("No code to copy to clipboard!");
        }

        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(codeTextArea.getText());
        clipboard.setContent(content);
    }
}
