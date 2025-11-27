package software.ulpgc.moneycalculator.application.windows;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.ExchangeRate;
import software.ulpgc.moneycalculator.architecture.io.ExchangeRateLoader;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;

public class WebExchangeRateLoader implements ExchangeRateLoader {
    private final WebService api;

    public WebExchangeRateLoader(WebService api) {
        this.api = api;
    }

    @Override
    public ExchangeRate load(Currency from, Currency to) {
        var uri = URI.create(api.url() + "pair/" + from.code() + "/" + to.code());
        try {
            return new ExchangeRate(
                    from,
                    to,
                    readConversionRate(uri.toURL()),
                    LocalDate.now()
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private double readConversionRate(URL url) throws IOException {
        return readConversionRate(url.openConnection());
    }

    private double readConversionRate(URLConnection connection) throws IOException {
        try (InputStream inputStream = connection.getInputStream()) {
            return readConversionRate(new String(new BufferedInputStream(inputStream).readAllBytes()));
        }
    }

    private double readConversionRate(String json) {
        return readConversionRate(new Gson().fromJson(json, JsonObject.class));
    }

    private double readConversionRate(JsonObject object) {
        return object.get("conversion_rate").getAsDouble();
    }
}
