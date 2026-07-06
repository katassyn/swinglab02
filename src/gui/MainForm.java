package gui;

import io.TaskFileManager;
import logic.TaskManager;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainForm {
    public JPanel mainForm;

    private JTextField nameField;
    private JTextField descriptionField;
    private JSpinner prioritySpinner;
    private JList<Task> taskList;
    private JButton addButton;
    private JButton removeButton;
    private JButton saveButton;
    private JButton editButton;
    private JLabel infoLabel;

    private TaskManager taskManager = new TaskManager();
    private DefaultListModel<Task> listModel = new DefaultListModel<>();

    public MainForm() {
        buildUI();
        taskList.setModel(listModel);

        // Wczytywanie danych przy starcie
        try {
            List<Task> loadedTasks = TaskFileManager.loadFromFile("tasks.txt");
            for (Task task : loadedTasks) {
                taskManager.addTask(task);
                listModel.addElement(task);
            }
        } catch (Exception ignored) {}

        // Zadanie 1+3: po zaznaczeniu zadania wypełnij pola i wyświetl opis
        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Task selected = taskList.getSelectedValue();
                if (selected != null) {
                    nameField.setText(selected.getName());
                    descriptionField.setText(selected.getDescription());
                    prioritySpinner.setValue(selected.getPriority());
                    infoLabel.setText("Opis: " + selected.getDescription());
                }
            }
        });

        // Dodaj zadanie
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            int priority = (int) prioritySpinner.getValue();
            String description = descriptionField.getText();
            Task task = new Task(name, priority, description);
            try {
                taskManager.addTask(task);
                listModel.addElement(task);
                infoLabel.setText("Dodano zadanie");
            } catch (IllegalArgumentException ex) {
                infoLabel.setText("Błąd: " + ex.getMessage());
            }
        });

        // Usuń zadanie
        removeButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index >= 0) {
                taskManager.removeTask(index);
                listModel.remove(index);
                infoLabel.setText("Usunięto zadanie");
            }
        });

        // Zadanie 3: Zapisz zmiany
        editButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index < 0) {
                infoLabel.setText("Wybierz zadanie do edycji");
                return;
            }
            Task updated = new Task(nameField.getText(), (int) prioritySpinner.getValue(), descriptionField.getText());
            try {
                taskManager.updateTask(index, updated);
                listModel.set(index, updated);
                infoLabel.setText("Edytujesz zadanie");
            } catch (IllegalArgumentException ex) {
                infoLabel.setText("Błąd: " + ex.getMessage());
            }
        });

        // Zapisz do pliku
        saveButton.addActionListener(e -> {
            try {
                TaskFileManager.saveToFile(taskManager.getTasks(), "tasks.txt");
                infoLabel.setText("Zapisano do pliku");
            } catch (Exception ex) {
                infoLabel.setText("Błąd zapisu");
            }
        });
    }

    private void buildUI() {
        mainForm = new JPanel(new BorderLayout(10, 10));
        mainForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.add(new JLabel("NAZWA"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("OPIS"));
        descriptionField = new JTextField();
        formPanel.add(descriptionField);

        formPanel.add(new JLabel(""));
        prioritySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        formPanel.add(prioritySpinner);

        taskList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(taskList);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Dodaj zadanie");
        removeButton = new JButton("Usuń zadanie");
        saveButton = new JButton("Zapisz do pliku");
        editButton = new JButton("Zapisz zmiany");
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(editButton);

        infoLabel = new JLabel(" ", SwingConstants.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(infoLabel, BorderLayout.SOUTH);

        mainForm.add(formPanel, BorderLayout.NORTH);
        mainForm.add(scrollPane, BorderLayout.CENTER);
        mainForm.add(bottomPanel, BorderLayout.SOUTH);
        mainForm.setPreferredSize(new Dimension(520, 400));
    }
}
