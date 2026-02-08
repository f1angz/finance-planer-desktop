package org.example.financeplanerdesktop.app;

import org.example.financeplanerdesktop.ui.controller.AuthController;
import org.example.financeplanerdesktop.ui.controller.MainController;
import org.example.financeplanerdesktop.ui.vm.MainViewModel;

public class AppContext {
    private final Navigator navigator = new Navigator();


    public Object createController(Class<?> controllerClass) {

        if (controllerClass == MainController.class) {
            MainViewModel vm = new MainViewModel(navigator);
            return new MainController(vm, navigator);
        }

        if (controllerClass == AuthController.class) {
            return new AuthController(navigator);
        }

        throw new IllegalArgumentException(
                "No factory for controller: " + controllerClass.getName()
        );
    }

    public Navigator navigator() {
        return navigator;
    }
}
