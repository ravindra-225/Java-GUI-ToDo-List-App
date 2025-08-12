package com.example.todolist;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ToDoApp extends JFrame {
	private DefaultListModel<String> taskListModel;
	private static JList<String> tasklist;
	private JTextField taskField;
	private static final String file_name = "ToDo-list.txt";
	
	public ToDoApp() {
        setTitle("ToDo App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Task input field
        taskField = new JTextField("Write the task here...");
        taskField.setForeground(Color.GRAY);
        taskField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (taskField.getText().equals("Write the task here...")) {
                    taskField.setText("");
                    taskField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (taskField.getText().isEmpty()) {
                    taskField.setForeground(Color.GRAY);
                    taskField.setText("Write the task here...");
                }
            }
        });
        add(taskField, BorderLayout.NORTH);

        // Task list
        taskListModel = new DefaultListModel<>();
        tasklist = new JList<>(taskListModel);
        
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");
        JButton editButton = new JButton("Edit Task");
        
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(editButton);
        add(new JScrollPane(tasklist), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load saved tasks
        loadTasksFromFile();

        // Button actions
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());
        editButton.addActionListener(e -> editTask());
        // Save tasks when window closes
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveTasksToFile();
            }
        });
        
        SwingUtilities.invokeLater(() -> tasklist.requestFocusInWindow());
        setVisible(true);
    }

    private void addTask() {
        String task = taskField.getText().trim();
        if (!task.isEmpty() && !task.equals("Write the task here...")) {
            taskListModel.addElement(task);
            taskField.setText("Write the task here...");
            taskField.setForeground(Color.GRAY);
        } else {
            JOptionPane.showMessageDialog(this, "Enter a task before adding");
        }
    }

    private void deleteTask() {
        int selectedIndex = tasklist.getSelectedIndex();
        if (selectedIndex != -1) {
            taskListModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to delete.");
        }
    }
    
    private void editTask() {
        int selectedIndex = tasklist.getSelectedIndex();
        if (selectedIndex != -1) {
            String currentTask = taskListModel.getElementAt(selectedIndex);
            String newTask = JOptionPane.showInputDialog(this, "Edit task:", currentTask);
            if (newTask != null && !newTask.trim().isEmpty()) {
                taskListModel.set(selectedIndex, newTask.trim());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to edit.");
        }
    }

    private void loadTasksFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(file_name))) {
            String line;
            while ((line = reader.readLine()) != null) {
                taskListModel.addElement(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No previous tasks found.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_name))) {
            for (int i = 0; i < taskListModel.size(); i++) {
                writer.write(taskListModel.get(i));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Main method
    public static void main(String[] args) {
    	SwingUtilities.invokeLater(ToDoApp::new);
    }
}
