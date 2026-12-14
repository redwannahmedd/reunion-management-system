package com.reunion.ui;

import com.reunion.service.DataManager;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    DataManager data;

    public DashboardPanel(DataManager data) {
        this.data = data;
        setLayout(new GridLayout(5, 2, 20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        refresh();
    }

    public void refresh() {
        removeAll();
        add(createStatCard("Total Batches", data.batchService.getAll().size()));
        add(createStatCard("Total Alumni", data.alumniService.getAll().size()));
        add(createStatCard("Total Events", data.eventService.getAll().size()));
        add(createStatCard("Total Guests", data.guestService.getAll().size()));
        add(createStatCard("Total Participants", data.participantService.getAll().size()));

        double totalPayments = data.paymentService.getAll().stream().mapToDouble(p -> p.amount).sum();
        add(createStatCard("Total Collected Payments", "$" + String.format("%.2f", totalPayments)));

        double totalExpenses = data.expenseService.getAll().stream().mapToDouble(e -> e.amount).sum();
        add(createStatCard("Total Expenses", "$" + String.format("%.2f", totalExpenses)));

        add(createStatCard("Total ID Cards Issued", data.idCardService.getAll().size()));
        add(createStatCard("Total Certificates Generated", data.certificateService.getAll().size()));
        add(createStatCard("Net Financial Balance", "$" + String.format("%.2f", (totalPayments - totalExpenses))));

        revalidate();
        repaint();
    }

    private JPanel createStatCard(String title, Object value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        card.setBackground(new Color(245, 247, 250));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value.toString(), SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(new Color(50, 50, 50));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }
}