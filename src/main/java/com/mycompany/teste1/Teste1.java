/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.teste1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Teste1 extends JFrame {

    private JTextField txtIdade;
    private JLabel lblResultado;

    public Teste1() {

        // Configuração da janela
        setTitle("Sistema de Acesso");
        setSize(320, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza
        setResizable(false);

        // Painel principal com cor
        JPanel painel = new JPanel();
        painel.setBackground(new Color(30, 30, 30)); // fundo escuro
        painel.setLayout(null);
        add(painel);

        // Título
        JLabel titulo = new JLabel("SISTEMA DE ACESSO");
        titulo.setBounds(80, 10, 200, 30);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        painel.add(titulo);

        // Label idade
        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(40, 60, 100, 20);
        lblIdade.setForeground(Color.WHITE);
        painel.add(lblIdade);

        // Campo idade
        txtIdade = new JTextField();
        txtIdade.setBounds(100, 60, 180, 25);
        painel.add(txtIdade);

        // Botão
        JButton btnVerificar = new JButton("VERIFICAR");
        btnVerificar.setBounds(100, 100, 150, 30);
        btnVerificar.setBackground(new Color(0, 153, 255));
        btnVerificar.setForeground(Color.WHITE);
        btnVerificar.setFocusPainted(false);
        painel.add(btnVerificar);

        // Resultado
        lblResultado = new JLabel("");
        lblResultado.setBounds(40, 150, 300, 25);
        lblResultado.setForeground(Color.WHITE);
        painel.add(lblResultado);

        // ação do botão
        btnVerificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                verificarAcesso();
            }
        });
    }

    private void verificarAcesso() {

        try {
            int idade = Integer.parseInt(txtIdade.getText());

            if (idade < 16) {
                lblResultado.setText("❌ Acesso negado!");
                lblResultado.setForeground(Color.RED);
            }

            else if (idade < 18) {

                int op = JOptionPane.showConfirmDialog(
                        this,
                        "Está acompanhado por maior de 18 anos?",
                        "Verificação",
                        JOptionPane.YES_NO_OPTION
                );

                if (op == JOptionPane.YES_OPTION) {
                    lblResultado.setText("✔ Acesso liberado!");
                    lblResultado.setForeground(new Color(0, 255, 0));
                } else {

                    int op2 = JOptionPane.showConfirmDialog(
                            this,
                            "Possui autorização?",
                            "Verificação",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (op2 == JOptionPane.YES_OPTION) {
                        lblResultado.setText("✔ Acesso liberado!");
                        lblResultado.setForeground(new Color(0, 255, 0));
                    } else {
                        lblResultado.setText("❌ Acesso negado!");
                        lblResultado.setForeground(Color.RED);
                    }
                }
            }

            else {
                lblResultado.setText("✔ Acesso liberado!");
                lblResultado.setForeground(new Color(0, 255, 0));
            }

        } catch (NumberFormatException e) {
            lblResultado.setText("⚠ Digite uma idade válida!");
            lblResultado.setForeground(Color.YELLOW);
        }
    }

    public static void main(String[] args) {
        new Teste1().setVisible(true);
    }
}
