package software.ulpgc.moneycalculator.application.windows;

import software.ulpgc.moneycalculator.architecture.control.ExchangeCommand;
import software.ulpgc.moneycalculator.architecture.model.Currency;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        WebService api = new WebService();

        List<Currency> currencies = new WebCurrencyLoader(api).loadAll();
        MainFrame mainFrame = new MainFrame(currencies);
        ExchangeCommand exchangeCommand = new ExchangeCommand(
                mainFrame.moneyDialog(),
                mainFrame.currencyDialog(),
                new WebExchangeRateLoader(api),
                mainFrame.moneyDisplay()
        );
        mainFrame.add("exchange", exchangeCommand);
        mainFrame.setVisible(true);
    }
}
