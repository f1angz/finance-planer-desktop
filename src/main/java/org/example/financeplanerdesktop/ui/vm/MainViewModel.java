package org.example.financeplanerdesktop.ui.vm;

import org.example.financeplanerdesktop.app.Navigator;

public class MainViewModel {
    private final Navigator navigator;

    public MainViewModel(Navigator navigator) {
        this.navigator = navigator;
    }

    public void goDashboard() {
        navigator.show("dashboard");
    }

    public void goOperations() {
        navigator.show("operations");
    }
}
