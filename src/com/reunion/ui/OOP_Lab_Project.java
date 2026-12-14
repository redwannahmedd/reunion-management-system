package com.reunion.ui;

import com.reunion.model.*;
import com.reunion.service.DataManager;
import com.reunion.service.GenericService;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class MainFrame extends JFrame {
    DataManager data = new DataManager();
    CardLayout cardLayout = new CardLayout();
    JPanel contentPanel = new JPanel(cardLayout);
    DashboardPanel dashboardPanel;

    public MainFrame() {
        setTitle("Reunion Management System");
        setSize(1100, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(11, 1, 0, 5));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(new Color(44, 62, 80));

        String[] modules = {"Dashboard", "Batches", "Alumni", "Events", "Guests", 
                            "Payments", "Participants", "Expenses", "ID Cards", "Certificates"};

        dashboardPanel = new DashboardPanel(data);
        contentPanel.add(dashboardPanel, "Dashboard");

        addModule(sidebar, "Batches", data.batchService, getBatchAccessor(), null);
        addModule(sidebar, "Alumni", data.alumniService, getAlumniAccessor(), null);
        addModule(sidebar, "Events", data.eventService, getEventAccessor(), null);
        addModule(sidebar, "Guests", data.guestService, getGuestAccessor(), null);
        addModule(sidebar, "Payments", data.paymentService, getPaymentAccessor(), null);
        addModule(sidebar, "Participants", data.participantService, getParticipantAccessor(), null);
        addModule(sidebar, "Expenses", data.expenseService, getExpenseAccessor(), null);
        
        addModule(sidebar, "ID Cards", data.idCardService, getIDCardAccessor(), () -> {
            JOptionPane.showMessageDialog(this, "Printing ID Card...\n(Simulated Print Preview)", "Print ID Card", JOptionPane.INFORMATION_MESSAGE);
        });
        addModule(sidebar, "Certificates", data.certificateService, getCertificateAccessor(), () -> {
            JOptionPane.showMessageDialog(this, "Printing Certificate...\n(Simulated Print Preview)", "Print Certificate", JOptionPane.INFORMATION_MESSAGE);
        });

        Component[] comps = sidebar.getComponents();
        for (int i = 0; i < comps.length; i++) {
            JButton btn = (JButton) comps[i];
            String moduleName = modules[i];
            btn.addActionListener(e -> {
                cardLayout.show(contentPanel, moduleName);
                if (moduleName.equals("Dashboard")) dashboardPanel.refresh();
            });
        }

        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private <T extends BaseEntity> void addModule(JPanel sidebar, String name, GenericService<T> service, DataAccessor<T> accessor, Runnable printAction) {
        JButton btn = new JButton(name);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(52, 73, 94));
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sidebar.add(btn);
        contentPanel.add(new ModulePanel<>(name, service, accessor, printAction), name);
    }

    // --- Data Accessors Implementation ---
    private DataAccessor<Batch> getBatchAccessor() {
        return new DataAccessor<Batch>() {
            public String[] getColumns() { return new String[]{"ID", "Name", "Passing Year", "Department", "Description"}; }
            public Object[] toRow(Batch b) { return new Object[]{b.id, b.name, b.passingYear, b.department, b.description}; }
            public Batch createFromFields(Map<String, String> f, String id) { return new Batch(id, f.get("Name"), f.get("Passing Year"), f.get("Department"), f.get("Description")); }
            public void updateFromFields(Batch b, Map<String, String> f) { b.name = f.get("Name"); b.passingYear = f.get("Passing Year"); b.department = f.get("Department"); b.description = f.get("Description"); }
        };
    }

    private DataAccessor<Alumni> getAlumniAccessor() {
        return new DataAccessor<Alumni>() {
            public String[] getColumns() { return new String[]{"ID", "Name", "Phone", "Email", "Department", "Passing Year", "Address", "Batch ID"}; }
            public Object[] toRow(Alumni a) { return new Object[]{a.id, a.name, a.phone, a.email, a.department, a.passingYear, a.address, a.batchId}; }
            public Alumni createFromFields(Map<String, String> f, String id) { return new Alumni(id, f.get("Name"), f.get("Phone"), f.get("Email"), f.get("Department"), f.get("Passing Year"), f.get("Address"), f.get("Batch ID")); }
            public void updateFromFields(Alumni a, Map<String, String> f) { a.name = f.get("Name"); a.phone = f.get("Phone"); a.email = f.get("Email"); a.department = f.get("Department"); a.passingYear = f.get("Passing Year"); a.address = f.get("Address"); a.batchId = f.get("Batch ID"); }
        };
    }

    private DataAccessor<com.reunion.model.Event> getEventAccessor() {
        return new DataAccessor<com.reunion.model.Event>() {
            public String[] getColumns() { return new String[]{"ID", "Name", "Date", "Time", "Venue", "Description", "Status", "Reg. Fee"}; }
            public Object[] toRow(com.reunion.model.Event e) { return new Object[]{e.id, e.name, e.date, e.time, e.venue, e.description, e.status, e.fee}; }
            public com.reunion.model.Event createFromFields(Map<String, String> f, String id) { return new com.reunion.model.Event(id, f.get("Name"), f.get("Date"), f.get("Time"), f.get("Venue"), f.get("Description"), f.get("Status"), parseDouble(f.get("Reg. Fee"))); }
            public void updateFromFields(com.reunion.model.Event e, Map<String, String> f) { e.name = f.get("Name"); e.date = f.get("Date"); e.time = f.get("Time"); e.venue = f.get("Venue"); e.description = f.get("Description"); e.status = f.get("Status"); e.fee = parseDouble(f.get("Reg. Fee")); }
        };
    }

    private DataAccessor<Guest> getGuestAccessor() {
        return new DataAccessor<Guest>() {
            public String[] getColumns() { return new String[]{"ID", "Name", "Phone", "Email", "Designation", "Event ID", "Invite Status"}; }
            public Object[] toRow(Guest g) { return new Object[]{g.id, g.name, g.phone, g.email, g.designation, g.eventId, g.inviteStatus}; }
            public Guest createFromFields(Map<String, String> f, String id) { return new Guest(id, f.get("Name"), f.get("Phone"), f.get("Email"), f.get("Designation"), f.get("Event ID"), f.get("Invite Status")); }
            public void updateFromFields(Guest g, Map<String, String> f) { g.name = f.get("Name"); g.phone = f.get("Phone"); g.email = f.get("Email"); g.designation = f.get("Designation"); g.eventId = f.get("Event ID"); g.inviteStatus = f.get("Invite Status"); }
        };
    }

    private DataAccessor<Payment> getPaymentAccessor() {
        return new DataAccessor<Payment>() {
            public String[] getColumns() { return new String[]{"ID", "Alumni ID", "Date", "Method", "Status", "Amount"}; }
            public Object[] toRow(Payment p) { return new Object[]{p.id, p.alumniId, p.date, p.method, p.status, p.amount}; }
            public Payment createFromFields(Map<String, String> f, String id) { return new Payment(id, f.get("Alumni ID"), f.get("Date"), f.get("Method"), f.get("Status"), parseDouble(f.get("Amount"))); }
            public void updateFromFields(Payment p, Map<String, String> f) { p.alumniId = f.get("Alumni ID"); p.date = f.get("Date"); p.method = f.get("Method"); p.status = f.get("Status"); p.amount = parseDouble(f.get("Amount")); }
        };
    }

    private DataAccessor<Participant> getParticipantAccessor() {
        return new DataAccessor<Participant>() {
            public String[] getColumns() { return new String[]{"ID", "Alumni ID", "Event ID", "Reg. Date", "Status"}; }
            public Object[] toRow(Participant p) { return new Object[]{p.id, p.alumniId, p.eventId, p.regDate, p.status}; }
            public Participant createFromFields(Map<String, String> f, String id) { return new Participant(id, f.get("Alumni ID"), f.get("Event ID"), f.get("Reg. Date"), f.get("Status")); }
            public void updateFromFields(Participant p, Map<String, String> f) { p.alumniId = f.get("Alumni ID"); p.eventId = f.get("Event ID"); p.regDate = f.get("Reg. Date"); p.status = f.get("Status"); }
        };
    }

    private DataAccessor<Expense> getExpenseAccessor() {
        return new DataAccessor<Expense>() {
            public String[] getColumns() { return new String[]{"ID", "Category", "Description", "Event ID", "Date", "Amount"}; }
            public Object[] toRow(Expense e) { return new Object[]{e.id, e.category, e.description, e.eventId, e.date, e.amount}; }
            public Expense createFromFields(Map<String, String> f, String id) { return new Expense(id, f.get("Category"), f.get("Description"), f.get("Event ID"), f.get("Date"), parseDouble(f.get("Amount"))); }
            public void updateFromFields(Expense e, Map<String, String> f) { e.category = f.get("Category"); e.description = f.get("Description"); e.eventId = f.get("Event ID"); e.date = f.get("Date"); e.amount = parseDouble(f.get("Amount")); }
        };
    }

    private DataAccessor<IDCard> getIDCardAccessor() {
        return new DataAccessor<IDCard>() {
            public String[] getColumns() { return new String[]{"ID", "Participant ID", "Card Number"}; }
            public Object[] toRow(IDCard c) { return new Object[]{c.id, c.participantId, c.cardNumber}; }
            public IDCard createFromFields(Map<String, String> f, String id) { 
                String cardNum = f.get("Card Number").isEmpty() ? "CARD-" + System.currentTimeMillis() : f.get("Card Number");
                return new IDCard(id, f.get("Participant ID"), cardNum); 
            }
            public void updateFromFields(IDCard c, Map<String, String> f) { c.participantId = f.get("Participant ID"); c.cardNumber = f.get("Card Number"); }
        };
    }

    private DataAccessor<Certificate> getCertificateAccessor() {
        return new DataAccessor<Certificate>() {
            public String[] getColumns() { return new String[]{"ID", "Recipient ID", "Recipient Type", "Event Type", "Issue Date"}; }
            public Object[] toRow(Certificate c) { return new Object[]{c.id, c.recipientId, c.recipientType, c.eventType, c.issueDate}; }
            public Certificate createFromFields(Map<String, String> f, String id) { return new Certificate(id, f.get("Recipient ID"), f.get("Recipient Type"), f.get("Event Type"), f.get("Issue Date")); }
            public void updateFromFields(Certificate c, Map<String, String> f) { c.recipientId = f.get("Recipient ID"); c.recipientType = f.get("Recipient Type"); c.eventType = f.get("Event Type"); c.issueDate = f.get("Issue Date"); }
        };
    }

    private double parseDouble(String val) {
        try { return val == null || val.trim().isEmpty() ? 0.0 : Double.parseDouble(val); } 
        catch (Exception e) { return 0.0; }
    }
}