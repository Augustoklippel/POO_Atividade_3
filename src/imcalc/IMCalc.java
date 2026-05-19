/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package imcalc;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Augusto Klippel Barbosa Gomes
 * @version 1.0.0
 */
public class IMCalc extends JFrame {

    /**
     * Método construtor de criação da Janela da aplicação
     */
    public IMCalc() {
        // Configurações básicas da janela
        setTitle("Calculadora de IMC");
        setSize(400, 140);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a janela na tela

        // Define o gerenciador de layout
         setLayout(new BorderLayout(10, 10));
         JPanel painelFormulario = new JPanel(new GridLayout(2, 3, 5, 10));
         
        // Cria os componentes
        JLabel lblPeso = new JLabel("Digite seu peso:");
        painelFormulario.add(lblPeso);
        JTextField txtPeso = new JTextField(8);
        painelFormulario.add(txtPeso);
        painelFormulario.add(new JLabel("Kg"));
        JLabel lblAltura = new JLabel("Digite sua altura:");
        painelFormulario.add(lblAltura);
        JTextField txtAltura = new JTextField(8);
        painelFormulario.add(txtAltura);
        painelFormulario.add(new JLabel("Cm"));
        JButton btnCalcula = new JButton("Calcular o IMC");
        // Adiciona um evento ao botão
        btnCalcula.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double peso = Double.parseDouble(txtPeso.getText()); // Aceita inteiros e decimais
                    try {
                        double altura = Double.parseDouble(txtAltura.getText());
                        double resultIMC = (peso * 10000) / (altura * altura);
                        String resultado = "";
                        if(resultIMC < 18.5){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nATENÇÃO: Você está abaixo do peso!";
                        }else if(resultIMC > 18.5 & resultIMC <= 24.9){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nPARABÉNS: Você está no peso ideal!";
                        }else if(resultIMC > 24.9 & resultIMC <= 29.9){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nATENÇÃO: Você está com sobrepeso!";
                        }else if(resultIMC > 29.9 & resultIMC <= 34.9){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nCUIDADO: Você está com Obesidade Nível 1!";
                        }else if(resultIMC > 34.9 & resultIMC <= 39.9){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nALERTA: Você está com Obesidade Nível 2!";
                        }else if(resultIMC >= 40){
                            resultado = "Resultado: O Seu IMC é " + String.format("%.2f", resultIMC) + ".\nSOCORRO: Você está com Obesidade Nível 3!";
                        }
                        JOptionPane.showMessageDialog(null, resultado);
                    }catch (NumberFormatException n) {
                        JOptionPane.showMessageDialog(null, "O valor da altura é inválido!\nInforme um valor válido.\nExemplo: 170 ou 169.70");
                        txtAltura.setText("");
                        txtAltura.requestFocus();
                    }
                }catch (NumberFormatException n) {
                    JOptionPane.showMessageDialog(null, "O valor do peso é inválido!\nInforme um valor válido.\nExemplo: 74 ou 73.70");
                    txtPeso.setText("");
                    txtPeso.requestFocus();
                }
            }
        });
        // Adiciona as margens
         painelFormulario.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        // Adiciona os layouts à janela
        add(painelFormulario, BorderLayout.NORTH);
        add(btnCalcula, BorderLayout.SOUTH);
  
    } 
    public static boolean isNumeric(String str) {
        if (str == null) {
            return false;
        }
        try {
            Double.parseDouble(str); // Aceita inteiros e decimais
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Garante que a interface gráfica seja criada na Thread de despacho de eventos
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                    new IMCalc().setVisible(true);
            }
        });
    }
    
}
