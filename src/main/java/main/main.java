package main;

import login.login;

public class main {
    public static void main(String[] args) {
        Theme.install();
        // TODO code aplication LOGIN here
        login LoginFrame = new login();
        LoginFrame.setVisible(true);
        LoginFrame.pack();
        LoginFrame.setLocationRelativeTo(null);
    }
}
