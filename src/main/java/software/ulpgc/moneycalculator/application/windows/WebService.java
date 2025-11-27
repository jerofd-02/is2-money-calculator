package software.ulpgc.moneycalculator.application.windows;

public class WebService {
    private final String ApiUrl;

    public WebService() {
        String apiKey = "09fafd2da34eda3321ee7300";
        ApiUrl = "https://v6.exchangerate-api.com/v6/API-KEY/".replace("API-KEY", apiKey);
    }

    public String url() {
        return ApiUrl;
    }
}
