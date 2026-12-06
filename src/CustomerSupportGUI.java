
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class CustomerSupportGUI extends JFrame {

    // Data structures
    Node head = null;
    Queue q = new Queue();
    PriorityQueue pq = new PriorityQueue();
    Stack history = new Stack();

    int nextID = 101;

    // Theme colors
    Color NAVY = new Color(23, 37, 84);
    Color BLUE = new Color(37, 99, 235);
    Color GREEN = new Color(5, 150, 105);
    Color ORANGE = new Color(217, 119, 6);
    Color RED = new Color(220, 38, 38);
    Color PURPLE = new Color(124, 58, 237);
    Color BACKGROUND = new Color(241, 245, 249);
    Color DARK = new Color(51, 65, 85);

    JTextField nameField = new JTextField();
    JTextField issueField = new JTextField();

    JComboBox<String> priorityBox = new JComboBox<>(
            new String[]{"High", "Medium", "Low"});

    JLabel totalLabel = new JLabel("0");
    JLabel pendingLabel = new JLabel("0");
    JLabel resolvedLabel = new JLabel("0");

    JLabel viewTitle = new JLabel("All Customer Tickets");
    JLabel activityLabel = new JLabel("Ready to receive tickets.");

    DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Customer", "Issue",
                    "Priority", "Status"}, 0) {

        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable table = new JTable(model);

    public CustomerSupportGUI() {

        setTitle("SupportDesk | Customer Support System");
        setSize(1200, 780);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);
        setContentPane(root);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(
                20, 25, 20, 25));

        JPanel branding = new JPanel(new GridLayout(2, 1));
        branding.setOpaque(false);

        JLabel title = new JLabel("SupportDesk");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Customer Support Ticket Management System");

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(191, 219, 254));

        branding.add(title);
        branding.add(subtitle);

        JLabel online = new JLabel("● SYSTEM READY");
        online.setForeground(new Color(110, 231, 183));
        online.setFont(new Font("Segoe UI", Font.BOLD, 13));

        header.add(branding, BorderLayout.WEST);
        header.add(online, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(
                20, 25, 15, 25));

        root.add(content, BorderLayout.CENTER);

        // DASHBOARD COUNTERS
        JPanel dashboard = new JPanel(new GridLayout(1, 3, 15, 0));
        dashboard.setOpaque(false);

        dashboard.add(createCard("TOTAL TICKETS",
                totalLabel, BLUE));

        dashboard.add(createCard("PENDING TICKETS",
                pendingLabel, ORANGE));

        dashboard.add(createCard("RESOLVED TICKETS",
                resolvedLabel, GREEN));

        content.add(dashboard, BorderLayout.NORTH);

        // CENTER SECTION
        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setOpaque(false);

        content.add(center, BorderLayout.CENTER);

        // CREATE TICKET FORM
        JPanel form = new JPanel(new BorderLayout(10, 15));
        form.setBackground(Color.WHITE);
        form.setPreferredSize(new Dimension(260, 350));
        form.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel formTitle = new JLabel("Create New Ticket");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(NAVY);

        form.add(formTitle, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridLayout(7, 1, 8, 8));
        fields.setOpaque(false);

        styleField(nameField);
        styleField(issueField);

        priorityBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        priorityBox.setBackground(Color.WHITE);

        fields.add(fieldLabel("Customer Name"));
        fields.add(nameField);

        fields.add(fieldLabel("Customer Issue"));
        fields.add(issueField);

        fields.add(fieldLabel("Priority Level"));
        fields.add(priorityBox);

        JButton create = makeButton("+ Create Ticket", BLUE);
        fields.add(create);

        form.add(fields, BorderLayout.CENTER);

        JLabel formNote = new JLabel(
                "<html>Tickets are automatically assigned "
                        + "a unique ID and added to the appropriate queue.</html>");

        formNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formNote.setForeground(Color.GRAY);

        form.add(formNote, BorderLayout.SOUTH);

        center.add(form, BorderLayout.WEST);

        // TICKET TABLE
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        viewTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        viewTitle.setForeground(NAVY);

        tablePanel.add(viewTitle, BorderLayout.NORTH);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(38);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));

        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(NAVY);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 38));

        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(1).setPreferredWidth(110);
        table.getColumnModel().getColumn(2).setPreferredWidth(220);
        table.getColumnModel().getColumn(3).setPreferredWidth(80);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);

        // Color-coded table rows
        table.setDefaultRenderer(Object.class,
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value,
                            boolean selected, boolean focus,
                            int row, int column) {

                        super.getTableCellRendererComponent(
                                table, value, selected,
                                focus, row, column);

                        setFont(new Font("Segoe UI", Font.PLAIN, 14));
                        setForeground(DARK);

                        if (!selected) {
                            setBackground(row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(248, 250, 252));
                        }

                        String text = String.valueOf(value);

                        if (column == 3) {

                            setFont(getFont().deriveFont(Font.BOLD));

                            if (text.equals("High")) {
                                setForeground(RED);
                            } else if (text.equals("Medium")) {
                                setForeground(ORANGE);
                            } else {
                                setForeground(GREEN);
                            }
                        }

                        if (column == 4) {

                            setFont(getFont().deriveFont(Font.BOLD));

                            if (text.equals("Resolved")) {
                                setForeground(GREEN);
                            } else {
                                setForeground(ORANGE);
                            }
                        }

                        setBorder(BorderFactory.createEmptyBorder(
                                0, 8, 0, 8));

                        return this;
                    }
                });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);

        tablePanel.add(scroll, BorderLayout.CENTER);

        center.add(tablePanel, BorderLayout.CENTER);

        // ACTION BUTTONS
        JPanel actions = new JPanel(new GridLayout(2, 5, 10, 10));
        actions.setOpaque(false);

        JButton all = makeButton("All Tickets", DARK);
        JButton search = makeButton("Search Ticket", BLUE);
        JButton delete = makeButton("Delete Ticket", RED);
        JButton resolve = makeButton("Resolve Selected", GREEN);
        JButton reopen = makeButton("Reopen Selected", ORANGE);

        JButton normal = makeButton("Normal Queue", DARK);
        JButton priority = makeButton("Priority Queue", PURPLE);
        JButton process = makeButton("Process Next", GREEN);
        JButton undo = makeButton("Undo Resolution", PURPLE);
        JButton resolved = makeButton("Resolved History", DARK);

        actions.add(all);
        actions.add(search);
        actions.add(delete);
        actions.add(resolve);
        actions.add(reopen);
        actions.add(normal);
        actions.add(priority);
        actions.add(process);
        actions.add(undo);
        actions.add(resolved);

        content.add(actions, BorderLayout.SOUTH);

        // FOOTER
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createEmptyBorder(
                12, 25, 12, 25));

        activityLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        activityLabel.setForeground(GREEN);

        JLabel structures = new JLabel(
                "Linked List  |  Circular Queue  |  Priority Queue  |  Stack");

        structures.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        structures.setForeground(DARK);

        footer.add(activityLabel, BorderLayout.WEST);
        footer.add(structures, BorderLayout.EAST);

        root.add(footer, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        create.addActionListener(e -> createTicket());

        all.addActionListener(e -> refreshTable());

        search.addActionListener(e -> searchTicket());

        delete.addActionListener(e -> deleteTicket());

        resolve.addActionListener(e -> changeStatus("Resolved"));

        reopen.addActionListener(e -> changeStatus("Pending"));

        normal.addActionListener(e -> {

            viewTitle.setText("Normal Queue — FIFO");
            model.setRowCount(0);

            for (int i = 0; i < q.count; i++) {

                int index = (q.front + i) % q.tickets.length;
                addRow(q.tickets[index]);
            }

            activityLabel.setText("Viewing normal queue.");
        });

        priority.addActionListener(e -> {

            viewTitle.setText("Priority Queue — Highest Priority First");
            model.setRowCount(0);

            for (int i = 0; i < pq.count; i++) {
                addRow(pq.tickets[i]);
            }

            activityLabel.setText("Viewing priority queue.");
        });

        process.addActionListener(e -> {

            if (q.isEmpty() && pq.count == 0) {
                message("No pending tickets.");
                return;
            }

            if (history.isFull()) {
                message("Resolved history is full.");
                return;
            }

            Main.processTicket(q, pq, history);

            refreshTable();

            activityLabel.setText(
                    "Next ticket resolved successfully.");

            message("Next ticket resolved successfully.");
        });

        undo.addActionListener(e -> {

            if (history.isEmpty()) {
                message("No resolutions to undo.");
                return;
            }

            int oldTop = history.top;

            Main.undoTicket(q, pq, history);

            refreshTable();

            if (history.top < oldTop) {

                activityLabel.setText("Last resolution undone.");
                message("Last resolution undone.");

            } else {
                message("Cannot undo: queue is full.");
            }
        });

        resolved.addActionListener(e -> {

            viewTitle.setText("Resolved Ticket History — LIFO");
            model.setRowCount(0);

            for (int i = history.top; i >= 0; i--) {
                addRow(history.tickets[i]);
            }

            activityLabel.setText("Viewing resolved history.");
        });

        refreshTable();
    }

    // DASHBOARD CARD
    JPanel createCard(String title, JLabel value, Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        4, 0, 0, 0, color),
                BorderFactory.createEmptyBorder(
                        15, 20, 15, 20)));

        JLabel label = new JLabel(title);

        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(DARK);

        value.setFont(new Font("Segoe UI", Font.BOLD, 36));
        value.setForeground(color);

        card.add(label);
        card.add(value);

        return card;
    }

    // STYLE BUTTONS
    JButton makeButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(new Font("Segoe UI", Font.BOLD, 12));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(150, 42));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // STYLE INPUT FIELDS
    void styleField(JTextField field) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(203, 213, 225)),
                BorderFactory.createEmptyBorder(
                        5, 10, 5, 10)));
    }

    JLabel fieldLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(DARK);

        return label;
    }

    // CREATE TICKET
    void createTicket() {

        String name = nameField.getText().trim();
        String issue = issueField.getText().trim();

        if (name.isEmpty() || issue.isEmpty()) {
            message("Please fill in all fields.");
            return;
        }

        int priority = priorityBox.getSelectedIndex() + 1;

        Node ticket = new Node(nextID, name, issue, priority);

        if (Main.addToQueue(ticket, q, pq)) {

            head = Main.insertAtFront(head, ticket);

            activityLabel.setText(
                    "Ticket #" + nextID + " created successfully.");

            message("Ticket created successfully!\nTicket ID: "
                    + nextID);

            nextID++;

            nameField.setText("");
            issueField.setText("");

            refreshTable();

        } else {
            message("Queue is full.");
        }
    }

    // ADD TICKET TO TABLE
    void addRow(Node ticket) {

        String priority;

        if (ticket.priority == 1) {
            priority = "High";
        } else if (ticket.priority == 2) {
            priority = "Medium";
        } else {
            priority = "Low";
        }

        model.addRow(new Object[]{
                ticket.ticketID,
                ticket.customerName,
                ticket.issue,
                priority,
                ticket.status
        });
    }

    // REFRESH TABLE AND COUNTERS
    void refreshTable() {

        viewTitle.setText("All Customer Tickets");
        model.setRowCount(0);

        Node curr = head;

        int total = 0;
        int pending = 0;
        int resolved = 0;

        while (curr != null) {

            addRow(curr);
            total++;

            if (curr.status.equals("Pending")) {
                pending++;
            } else {
                resolved++;
            }

            curr = curr.next;
        }

        totalLabel.setText(String.valueOf(total));
        pendingLabel.setText(String.valueOf(pending));
        resolvedLabel.setText(String.valueOf(resolved));
    }

    // SEARCH TICKET
    void searchTicket() {

        String input = JOptionPane.showInputDialog(
                this, "Enter ticket ID:");

        if (input == null) {
            return;
        }

        try {

            int id = Integer.parseInt(input.trim());

            Node ticket = Main.searchTicket(head, id);

            if (ticket == null) {

                message("Ticket not found.");

            } else {

                viewTitle.setText("Search Result — #" + id);
                model.setRowCount(0);
                addRow(ticket);

                activityLabel.setText("Ticket #" + id + " found.");
            }

        } catch (NumberFormatException e) {
            message("Enter a valid ticket ID.");
        }
    }

    // GET SELECTED TICKET
    int selectedID() {

        int row = table.getSelectedRow();

        if (row == -1) {
            message("Please select a ticket first.");
            return -1;
        }

        int modelRow = table.convertRowIndexToModel(row);

        return (int) model.getValueAt(modelRow, 0);
    }

    // DELETE TICKET
    void deleteTicket() {

        int id = selectedID();

        if (id == -1) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete ticket #" + id + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            head = Main.deleteTicket(head, id);

            q.remove(id);
            pq.remove(id);
            history.remove(id);

            refreshTable();

            activityLabel.setText("Ticket #" + id + " deleted.");

            message("Ticket deleted successfully.");
        }
    }

    // CHANGE STATUS
    void changeStatus(String status) {

        int id = selectedID();

        if (id == -1) {
            return;
        }

        Main.updateStatus(head, id, status, q, pq, history);

        refreshTable();

        Node ticket = Main.searchTicket(head, id);

        if (ticket != null && ticket.status.equals(status)) {

            activityLabel.setText(
                    "Ticket #" + id + " is now " + status);

            message("Ticket status: " + status);

        } else {
            message("Unable to update ticket status.");
        }
    }

    // POPUP MESSAGE
    void message(String text) {

        JOptionPane.showMessageDialog(
                this, text, "SupportDesk",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // RUN APPLICATION
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName());

            } catch (Exception e) {
                // Continue using default appearance
            }

            CustomerSupportGUI gui = new CustomerSupportGUI();

            gui.setVisible(true);
        });
    }
}
