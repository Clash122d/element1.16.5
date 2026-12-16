// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.web;

import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import java.security.MessageDigest;
import java.io.IOException;
import java.util.logging.Level;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.DataOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import me.jet315.antiafkpro.reflection.ReflectionUtils;
import org.bukkit.plugin.Plugin;
import com.google.gson.JsonObject;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class Metrics
{
    private final String URL;
    private final String user = "%%__USER__%%";
    private final String nonce = "%%__NONCE__%%";
    private String version;
    private final String uuid;
    private JetsAntiAFKPro antiAFKPro;
    
    public Metrics(final JetsAntiAFKPro antiAFKPro) {
        this.version = "unkown";
        this.uuid = this.generateUUID();
        this.version = antiAFKPro.getDescription().getVersion();
        this.URL = "https://JetsPlugins.com/jetsplugins?plugin=" + antiAFKPro.getDescription().getName();
        this.antiAFKPro = antiAFKPro;
        Bukkit.getScheduler().runTaskTimer((Plugin)antiAFKPro, (Runnable)new Runnable() {
            @Override
            public void run() {
                new Thread(() -> {
                    Metrics.this.gatherData();
                    Metrics.this.sumbitData(jsonObject);
                }).start();
            }
        }, 20L, 12000L);
    }
    
    private JsonObject gatherData() {
        final int length = Bukkit.getOnlinePlayers().toArray().length;
        final JsonObject jsonObject = new JsonObject();
        final String property = System.getProperty("java.version");
        final String property2 = System.getProperty("os.name");
        final String property3 = System.getProperty("os.arch");
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        jsonObject.addProperty("players", (Number)length);
        jsonObject.addProperty("user", "1132902");
        jsonObject.addProperty("server_uuid", this.uuid.toString());
        jsonObject.addProperty("p_version", this.version);
        jsonObject.addProperty("s_version", ReflectionUtils.serverVersion);
        jsonObject.addProperty("javaVersion", property);
        jsonObject.addProperty("osName", property2);
        jsonObject.addProperty("osArch", property3);
        jsonObject.addProperty("onlineMode", Boolean.valueOf(Bukkit.getOnlineMode()));
        jsonObject.addProperty("coreCount", (Number)availableProcessors);
        jsonObject.addProperty("pluginNonce", "1765604387");
        return jsonObject;
    }
    
    private void sumbitData(final JsonObject jsonObject) {
        if (Bukkit.isPrimaryThread()) {
            return;
        }
        try {
            final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(this.URL).openConnection();
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.addRequestProperty("Accept", "application/utf-8");
            httpsURLConnection.addRequestProperty("Connection", "close");
            httpsURLConnection.addRequestProperty("Content-Type", "application/utf-8");
            httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(jsonObject.toString().length()));
            httpsURLConnection.addRequestProperty("User-Agent", "MCServer");
            httpsURLConnection.setDoOutput(true);
            try (final DataOutputStream out = new DataOutputStream(httpsURLConnection.getOutputStream())) {
                final PrintWriter printWriter = new PrintWriter(out);
                printWriter.println(jsonObject.toString());
                printWriter.flush();
                printWriter.close();
            }
            final StringBuilder sb = new StringBuilder();
            try (final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    sb.append(line);
                }
            }
            if (sb.toString().contains("FAIL")) {
                Bukkit.getScheduler().runTask((Plugin)this.antiAFKPro, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        Bukkit.getPluginManager().disablePlugin((Plugin)Metrics.this.antiAFKPro);
                        for (int i = 0; i < 4; ++i) {
                            Bukkit.getLogger().log(Level.INFO, " ");
                        }
                        Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > Plugin disabled.. Reason:");
                        Bukkit.getLogger().log(Level.INFO, sb.toString().replaceAll("FAIL", ""));
                        for (int j = 0; j < 4; ++j) {
                            Bukkit.getLogger().log(Level.INFO, " ");
                        }
                    }
                });
            }
            if (sb.toString().contains("MESSAGE")) {
                for (int i = 0; i < 4; ++i) {
                    Bukkit.getLogger().log(Level.INFO, " ");
                }
                Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > " + sb.toString().replaceAll("MESSAGE", ""));
            }
        }
        catch (final IOException ex) {}
    }
    
    private String generateUUID() {
        final String string = Bukkit.getServer().getIp() + "|" + Bukkit.getServer().getPort() + "|" + Bukkit.getServer().getName() + "|" + Bukkit.getServer().getShutdownMessage() + "|" + Bukkit.getServer().getVersion();
        MessageDigest instance;
        try {
            instance = MessageDigest.getInstance("MD5");
        }
        catch (final NoSuchAlgorithmException ex) {
            return UUID.randomUUID().toString();
        }
        instance.reset();
        instance.update(string.getBytes());
        String str;
        for (str = new BigInteger(1, instance.digest()).toString(16); str.length() < 32; str = "0" + str) {}
        return str;
    }
}
