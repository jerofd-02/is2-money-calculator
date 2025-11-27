package software.ulpgc.moneycalculator.application.mock;

import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.Money;
import software.ulpgc.moneycalculator.architecture.view.MoneyDialog;

import java.util.ArrayList;
import java.util.List;

public class MockMoneyDialog implements MoneyDialog {
    private final List<Currency> currencies;

    public MockMoneyDialog(List<Currency> currencies) {
        this.currencies = new ArrayList<>(currencies);
    }

    @Override
    public Money get() {
        return new Money(100, currencies.getLast());
    }
}
