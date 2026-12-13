package ir.farawebyar.gapane.data.api;

import android.util.Base64;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ApiClient {
    public JSONObject request(String base, String user, String pass, String method, String path, JSONObject data) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(base + path).openConnection();
        try {
            c.setRequestMethod(method);
            c.setConnectTimeout(15000);
            c.setReadTimeout(20000);
            c.setRequestProperty("Authorization", "Basic " + Base64.encodeToString((user + ":" + pass).getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP));
            c.setRequestProperty("Accept", "application/json");
            c.setRequestProperty("Cache-Control", "no-cache");
            if (data != null) {
                c.setDoOutput(true);
                c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                try (OutputStream out = c.getOutputStream()) {
                    out.write(data.toString().getBytes(StandardCharsets.UTF_8));
                }
            }
            int code = c.getResponseCode();
            InputStream stream = code < 400 ? c.getInputStream() : c.getErrorStream();
            String body = "";
            if (stream != null) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] buffer = new byte[4096]; int n;
                while ((n = stream.read(buffer)) != -1) out.write(buffer, 0, n);
                stream.close();
                body = out.toString("UTF-8");
            }
            JSONObject json;
            try { json = new JSONObject(body); }
            catch (Exception ex) { throw new Exception("پاسخ سرور JSON معتبر نیست (HTTP " + code + ")."); }
            if (code >= 400) {
                String message = json.optString("message", "HTTP " + code);
                String apiCode = json.optString("code", "");
                throw new Exception(message + (apiCode.isEmpty() ? "" : " [" + apiCode + "]"));
            }
            return json;
        } finally { c.disconnect(); }
    }
}
