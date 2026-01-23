package com.esosa.financemanager;

import com.esosa.financemanager.models.Transaction;
import com.esosa.financemanager.services.TransactionManager;
import com.esosa.financemanager.ui.ConsoleMenu;

import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        TransactionManager manager = new TransactionManager();
        ConsoleMenu menu = new ConsoleMenu(manager);
        menu.start();
    }
}


