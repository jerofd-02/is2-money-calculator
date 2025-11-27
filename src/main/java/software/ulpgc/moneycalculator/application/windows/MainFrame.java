package software.ulpgc.moneycalculator.application.windows;

import software.ulpgc.moneycalculator.application.windows.view.SwingCurrencyDialog;
import software.ulpgc.moneycalculator.application.windows.view.SwingMoneyDialog;
import software.ulpgc.moneycalculator.application.windows.view.SwingMoneyDisplay;
import software.ulpgc.moneycalculator.architecture.control.Command;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.view.CurrencyDialog;
import software.ulpgc.moneycalculator.architecture.view.MoneyDialog;
import software.ulpgc.moneycalculator.architecture.view.MoneyDisplay;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainFrame extends JFrame {
    private final List<Currency> currencies;
    private final SwingMoneyDialog moneyDialog;
    private final SwingCurrencyDialog currencyDialog;
    private final SwingMoneyDisplay moneyDisplay;
    private final Map<String, Command> commands;

    public MainFrame(List<Currency> currencies) {
        this.currencies = currencies;
        this.setTitle("MoneyCalculator");
        this.setSize(550, 100);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new FlowLayout());
        this.getContentPane().setBackground(Color.DARK_GRAY);

        this.add(moneyDialog = createMoneyDialog());
        this.add(currencyDialog = createCurrencyDialog());
        this.add(moneyDisplay = createMoneyDisplay());
        this.add(createCalculateButton());

        this.commands = new HashMap<>();
    }

    private SwingMoneyDialog createMoneyDialog() {
        SwingMoneyDialog dialog = new SwingMoneyDialog(currencies);
        dialog.setBackground(Color.DARK_GRAY);
        dialog.setForeground(Color.BLACK);
        return dialog;
    }

    private SwingCurrencyDialog createCurrencyDialog() {
        SwingCurrencyDialog dialog = new SwingCurrencyDialog(currencies);
        dialog.setBackground(Color.DARK_GRAY);
        dialog.setForeground(Color.WHITE);
        return dialog;
    }

    private SwingMoneyDisplay createMoneyDisplay() {
        SwingMoneyDisplay display = new SwingMoneyDisplay();
        display.setBackground(Color.DARK_GRAY);
        display.setForeground(Color.WHITE);
        return display;
    }

    private Component createCalculateButton() {
        JButton button = new JButton("Calculate");
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.addActionListener(e -> commands.get("exchange").execute());
        return button;
    }

    public MoneyDialog moneyDialog() {
        return moneyDialog;
    }

    public CurrencyDialog currencyDialog() {
        return currencyDialog;
    }

    public MoneyDisplay moneyDisplay() {
        return moneyDisplay;
    }

    public void add(String operation, Command command) {
        commands.put(operation, command);
    }
}
