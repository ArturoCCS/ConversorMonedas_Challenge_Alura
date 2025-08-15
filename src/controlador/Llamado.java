package controlador;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Llamado {

    private static volatile Llamado instance = null;
    private JsonObject conversionRatesObj;
    private static final String URL_STR = "https://v6.exchangerate-api.com/v6/b807b251920098c7a16e1584/latest/";

    public static Llamado getInstance() {
        if (instance == null) {
            synchronized (Llamado.class) {
                if (instance == null) {
                    instance = new Llamado();
                }
            }
        }
        return instance;
    }

    private Llamado() {}

    public void actualizarConversionRates(String monedaBase) {
        try {
            URL url = new URL(URL_STR + monedaBase);
            HttpURLConnection request = (HttpURLConnection) url.openConnection();
            request.connect();

            JsonParser jp = new JsonParser();
            JsonElement root = jp.parse(new InputStreamReader((InputStream) request.getContent()));
            JsonObject jsonobj = root.getAsJsonObject();

            conversionRatesObj = jsonobj.getAsJsonObject("conversion_rates");
        } catch (Exception e) {
            System.out.println("Error al actualizar tasas para: " + monedaBase);
            e.printStackTrace();
            conversionRatesObj = null;
        }
    }

    public Double getValorMonetario(String pais) {
        if (conversionRatesObj != null && conversionRatesObj.has(pais)) {
            return conversionRatesObj.get(pais).getAsDouble();
        } else {
            throw new IllegalArgumentException("No existe el país: " + pais);
        }
    }
}