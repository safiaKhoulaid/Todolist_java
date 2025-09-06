import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

import java.util.*;

public class ToDoList {

    private static final Container Y_AXIS = null;
    JFrame frame = new JFrame("To do list");
    JLabel panelTitle = new JLabel();
    JButton buttonAddTask = new JButton();
    JPanel mainPanel = new JPanel(new GridLayout(1, 3));
    JPanel todoPanel = new JPanel();
    JPanel doingPanel = new JPanel();
    JPanel donePanel = new JPanel();
    JLabel todoTitle = new JLabel("TO DO ", SwingConstants.CENTER);
    JLabel doingTitle = new JLabel("DOING", SwingConstants.CENTER);
    JLabel doneTitle = new JLabel("DONE", SwingConstants.CENTER);

    // color
    Color todoBg = Color.decode("#F3F4F6"); // gris clair
    Color doingBg = Color.decode("#DBEAFE"); // bleu clair
    Color doneBg = Color.decode("#D1FAE5"); // vert clair

    public ToDoList() {
        try {
            File file = new File("tasks.txt");
            if (file.createNewFile()) {
                System.out.println("file is created :" + file.getName());
            } else {
                System.out.println("failed to create");
            }
        } catch (IOException e) {
            System.out.println(("error : "));
            e.printStackTrace();
        }

        // set frame
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0)); // Ajoute une marge top de 30px

        frame.setSize(800, 1000);
        frame.setLayout(new BorderLayout());
        frame.setBackground(Color.lightGray);

        // Créer un panneau vertical pour le bouton et le titre
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(Color.lightGray);

        // set panelTitle
        panelTitle.setBackground(Color.gray);
        panelTitle.setText("To Do List");
        panelTitle.setForeground(Color.pink);
        panelTitle.setFont(new Font("ariel", Font.PLAIN, 40));
        panelTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitle.setBorder(new LineBorder(Color.black, 5));
        panelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        topPanel.add(panelTitle);

        // set button d'ajouter une task
        buttonAddTask.setText("add a task ");
        buttonAddTask.setBackground(Color.red);
        buttonAddTask.setMaximumSize(new Dimension(200, 40));
        buttonAddTask.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonAddTask.setFocusable(false);
        topPanel.add(buttonAddTask);

        // set todoLabel
        todoTitle.setFont(new Font("Arial", Font.BOLD, 20));
        todoTitle.setForeground(Color.WHITE);
        todoTitle.setBackground(Color.decode("#EF4444")); // rouge
        todoTitle.setOpaque(true);
        // set doing title
        doingTitle.setFont(new Font("Arial", Font.BOLD, 20));
        doingTitle.setForeground(Color.BLACK);
        doingTitle.setBackground(Color.decode("#3B82F6")); // bleu
        doingTitle.setOpaque(true);
        // set done title
        doneTitle.setFont(new Font("Arial", Font.BOLD, 20));
        doneTitle.setForeground(Color.red);
        doneTitle.setBackground(Color.decode("#10B981")); // vert
        doneTitle.setOpaque(true);

        todoPanel.setBackground(todoBg);
        doingPanel.setBackground(doingBg);
        donePanel.setBackground(doneBg);

        todoPanel.add(todoTitle);
        doingPanel.add(doingTitle);
        donePanel.add(doneTitle);

        mainPanel.add(todoPanel);
        mainPanel.add(doingPanel);
        mainPanel.add(donePanel);
        frame.add(mainPanel);
        frame.add(topPanel, BorderLayout.NORTH);
        frame.setVisible(true);

        // creation de barre se task 

        // creer la formulaire d'ajouter une tache
        JFrame form = new JFrame("Nouvelle Tâche");
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        form.setSize(400, 250);
        form.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Champ titre
        JLabel lblTitre = new JLabel("Titre de la tâche:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(lblTitre, gbc);

        JTextField txtTitre = new JTextField(20);
        gbc.gridx = 1;
        form.add(txtTitre, gbc);

        // Champ description
        JLabel lblDesc = new JLabel("Description:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(lblDesc, gbc);

        JTextArea txtDesc = new JTextArea(4, 20);
        JScrollPane scroll = new JScrollPane(txtDesc);
        gbc.gridx = 1;
        form.add(scroll, gbc);

        // Bouton valider
        JButton btnValider = new JButton("Valider");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        form.add(btnValider, gbc);
        // button annuler
        JButton btnAnnuler = new JButton("annuler");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        form.add(btnAnnuler, gbc);

        // Action du bouton
        btnValider.addActionListener(e -> {
            String titre = txtTitre.getText().trim();
            String description = txtDesc.getText().trim();

            if (titre.isEmpty()) {
                JOptionPane.showMessageDialog(form, "Le titre est obligatoire !");
            } else if (description.isEmpty()) {
                JOptionPane.showMessageDialog(form, "descreption est obligatoire !");

            } else {
                JOptionPane.showMessageDialog(form,
                        "✅ Nouvelle tâche créée :\nTitre: " + titre + "\nDescription: " + description);

                        form.dispose();
            }
        });

        form.setVisible(false);

        buttonAddTask.addActionListener(e -> {
            form.setVisible(true);
        });

        btnValider.addActionListener(e->{
            String description = txtDesc.getText();
            String title = txtTitre.getText();
            Task t = new Task(title, description, "todo");
            t.saveTask();
            todoPanel.add(createTaskPanel(t));

        });

    }
    private JPanel createTaskPanel(Task task) {
    JPanel taskPanel = new JPanel(new BorderLayout());
    taskPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
    taskPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40)); // largeur auto, hauteur 40px

    // Label avec le titre
    JLabel lblTask = new JLabel(" " + task.getTitle());
    lblTask.setFont(new Font("Arial", Font.PLAIN, 14));
    taskPanel.add(lblTask, BorderLayout.WEST);

    // Panneau pour les boutons
    JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));

    JButton btnEdit = new JButton("Modifier");
    JButton btnView = new JButton("Détails");
    JButton btnDelete = new JButton("Supprimer");

    btnPanel.add(btnEdit);
    btnPanel.add(btnView);
    btnPanel.add(btnDelete);

    taskPanel.add(btnPanel, BorderLayout.EAST);

    // === Actions ===
    btnEdit.addActionListener(e -> {
        JOptionPane.showMessageDialog(frame, 
            "✏️ Modifier la tâche : " + task.getTitle());
    });

    btnView.addActionListener(e -> {
        JOptionPane.showMessageDialog(frame, 
            "📌 Détails de la tâche :\n" +
            "Titre: " + task.getTitle() + "\n" +
            "Description: " + task.getDescription() + "\n" +
            "Date: " + task.getDate() + "\n" +
            "Statut: " + task.getStatus());
    });

    btnDelete.addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(frame,
            "❌ Supprimer la tâche : " + task.getTitle() + " ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            todoPanel.remove(taskPanel);
            todoPanel.revalidate();
            todoPanel.repaint();
        }
    });

    return taskPanel;
}


    
}