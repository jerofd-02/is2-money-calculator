package software.ulpgc.moneycalculator.application.windows;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.io.CurrencyLoader;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;

public class WebCurrencyLoader implements CurrencyLoader {
    private final WebService api;

    public WebCurrencyLoader(WebService api) {
        this.api = api;
    }

    @Override
    public List<Currency> loadAll() {
        try {
            return readCurrencies();
        } catch (IOException e) {
            return List.of();
        }
    }

    private List<Currency> readCurrencies() throws IOException {
        try (InputStream is = openInputStream(createConnection())) {
            return readCurrenciesWith(jsonIn(is));
        }
    }

    private List<Currency> readCurrenciesWith(String json) {
        return readCurrenciesWith(jsonObjectIn(json));
    }

    private List<Currency> readCurrenciesWith(JsonObject jsonObject) {
        return readCurrenciesWith(jsonObject.get("supported_codes").getAsJsonArray());
    }

    private List<Currency> readCurrenciesWith(JsonArray jsonArray) {
        List<Currency> list = new ArrayList<>();
        for (JsonElement item : jsonArray) {
            list.add(readCurrencyWith(item.getAsJsonArray()));
        }
        return list;
    }

    private Currency readCurrencyWith(JsonArray tuple) {
        return new Currency(
                tuple.get(0).getAsString(),
                tuple.get(1).getAsString()
        );
    }

    private static String jsonIn(InputStream is) throws IOException {
        return new String(is.readAllBytes());
    }

    private static JsonObject jsonObjectIn(String json) {
        return new Gson().fromJson(json, JsonObject.class);
    }

    private InputStream openInputStream(URLConnection connection) throws IOException {
        return connection.getInputStream();
    }

    private URLConnection createConnection() throws IOException {
        URI uri = URI.create(api.url() + "codes");
        return uri.toURL().openConnection();
    }
}
