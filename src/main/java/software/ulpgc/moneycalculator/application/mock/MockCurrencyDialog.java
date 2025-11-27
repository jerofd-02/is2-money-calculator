package software.ulpgc.moneycalculator.application.mock;

import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.view.CurrencyDialog;

import java.util.ArrayList;
import java.util.List;

public class MockCurrencyDialog implements CurrencyDialog {
    private final List<Currency> currencies;

    public MockCurrencyDialog(List<Currency> currencies) {
        this.currencies = new ArrayList<>(currencies);
    }

    @Override
    public Currency get() {
        return currencies.getFirst();
    }
}
