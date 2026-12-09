package com.devtalles.project;

import com.devtalles.project.task.controller.TaskController;
import com.devtalles.project.task.model.TaskRepository;
import com.devtalles.project.task.view.TaskView;

public class Main {
    static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskController controller = new TaskController(repository);
        TaskView view = new TaskView(controller);

        view.showMenu();
    }
}
