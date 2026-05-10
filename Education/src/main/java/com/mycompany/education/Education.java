package com.mycompany.education;

public  class Education {
    public static void main(String[] args) {
        try {
            com.formdev.flatlaf.FlatDarculaLaf.setup();
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}