package com.example.windmas;

import jade.core.Agent;

import javax.swing.*;
import java.awt.*;

public class VentGUI extends JFrame {

    private VentAgent agent;
    private JLabel lblWindValue;
    private JLabel lblResult;

    public VentGUI(VentAgent a) {
        super("VentAgent GUI");
        this.agent = a;

        lblWindValue = new JLabel("Vitesse du vent : -");
        lblWindValue.setFont(new Font("Arial", Font.BOLD, 16));

        lblResult = new JLabel("Résultat : -");
        lblResult.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton btnSend = new JButton("Envoyer mesure manuellement");
        btnSend.addActionListener(e -> agent.manualSend());

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.add(lblWindValue);
        panel.add(lblResult);
        panel.add(btnSend);

        add(panel);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void updateWind(double windSpeed) {
        lblWindValue.setText("Vitesse du vent : " + windSpeed + " m/s");
    }

    public void updateResult(String result) {
        lblResult.setText("Résultat : " + result);
    }
}
