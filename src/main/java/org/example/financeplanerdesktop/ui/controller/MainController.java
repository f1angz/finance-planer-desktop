package org.example.financeplanerdesktop.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import org.example.financeplanerdesktop.app.Navigator;
import org.example.financeplanerdesktop.ui.vm.MainViewModel;


public class MainController {
    @FXML
    private StackPane contentPane;
    @FXML
    private Button dashboardBtn;
    @FXML
    private Button operationsBtn;

    @FXML
    private TextField searchField;
    @FXML private Button addOperationBtn;

    private final MainViewModel vm;
    private final Navigator navigator;

    public MainController(MainViewModel vm, Navigator navigator) {
        this.vm = vm;
        this.navigator = navigator;
    }

    @FXML
    private void initialize() {
        navigator.setContentHost(contentPane);

        dashboardBtn.setOnAction(e -> vm.goDashboard());
        operationsBtn.setOnAction(e -> vm.goOperations());

        addOperationBtn.setOnAction(e -> System.out.println("TODO: open add operation dialog"));
    }
}
