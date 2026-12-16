// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils;

import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.DataOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import com.google.gson.JsonParser;
import org.bukkit.plugin.RegisteredServiceProvider;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import java.util.Collection;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.TimerTask;
import java.util.Timer;
import java.util.Iterator;
import org.bukkit.plugin.ServicePriority;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class ApiMetricsLite
{
    private static final String PLUGINNAME = "ItemNBTAPI";
    public static final int B_STATS_VERSION = 1;
    public static final int NBT_BSTATS_VERSION = 1;
    private static final String URL = "https://bStats.org/submitData/bukkit";
    private boolean enabled;
    private static boolean logFailedRequests;
    private static boolean logSentData;
    private static boolean logResponseStatusText;
    private static String serverUUID;
    private Plugin plugin;
    
    public ApiMetricsLite() {
        for (final Plugin plug : Bukkit.getPluginManager().getPlugins()) {
            this.plugin = plug;
            if (this.plugin != null) {
                break;
            }
        }
        if (this.plugin == null) {
            return;
        }
        final File bStatsFolder = new File(this.plugin.getDataFolder().getParentFile(), "bStats");
        final File configFile = new File(bStatsFolder, "config.yml");
        final YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        if (!config.isSet("serverUuid")) {
            config.addDefault("enabled", (Object)true);
            config.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
            config.addDefault("logFailedRequests", (Object)false);
            config.addDefault("logSentData", (Object)false);
            config.addDefault("logResponseStatusText", (Object)false);
            config.options().header("bStats collects some data for plugin authors like how many servers are using their plugins.\nTo honor their work, you should not disable it.\nThis has nearly no effect on the server performance!\nCheck out https://bStats.org/ to learn more :)").copyDefaults(true);
            try {
                config.save(configFile);
            }
            catch (final IOException ex) {}
        }
        ApiMetricsLite.serverUUID = config.getString("serverUuid");
        ApiMetricsLite.logFailedRequests = config.getBoolean("logFailedRequests", false);
        this.enabled = config.getBoolean("enabled", true);
        ApiMetricsLite.logSentData = config.getBoolean("logSentData", false);
        ApiMetricsLite.logResponseStatusText = config.getBoolean("logResponseStatusText", false);
        if (this.enabled) {
            boolean found = false;
            for (final Class<?> service : Bukkit.getServicesManager().getKnownServices()) {
                try {
                    service.getField("NBT_BSTATS_VERSION");
                    return;
                }
                catch (final NoSuchFieldException ex2) {
                    try {
                        service.getField("B_STATS_VERSION");
                        found = true;
                    }
                    catch (final NoSuchFieldException ex3) {}
                }
                break;
            }
            final boolean fFound = found;
            if (Bukkit.isPrimaryThread()) {
                Bukkit.getServicesManager().register((Class)ApiMetricsLite.class, (Object)this, this.plugin, ServicePriority.Normal);
                if (!fFound) {
                    MinecraftVersion.getLogger().info("[NBTAPI] Using the plugin '" + this.plugin.getName() + "' to create a bStats instance!");
                    this.startSubmitting();
                }
            }
            else {
                Bukkit.getScheduler().runTask(this.plugin, () -> {
                    Bukkit.getServicesManager().register((Class)ApiMetricsLite.class, (Object)this, this.plugin, ServicePriority.Normal);
                    if (!fFound) {
                        MinecraftVersion.getLogger().info("[NBTAPI] Using the plugin '" + this.plugin.getName() + "' to create a bStats instance!");
                        this.startSubmitting();
                    }
                });
            }
        }
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    private void startSubmitting() {
        final Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!ApiMetricsLite.this.plugin.isEnabled()) {
                    timer.cancel();
                    return;
                }
                Bukkit.getScheduler().runTask(ApiMetricsLite.this.plugin, () -> ApiMetricsLite.this.submitData());
            }
        }, 300000L, 1800000L);
    }
    
    public JsonObject getPluginData() {
        final JsonObject data = new JsonObject();
        data.addProperty("pluginName", "ItemNBTAPI");
        data.addProperty("pluginVersion", "2.11.1");
        data.add("customCharts", (JsonElement)new JsonArray());
        return data;
    }
    
    private JsonObject getServerData() {
        int playerAmount;
        try {
            final Method onlinePlayersMethod = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", (Class<?>[])new Class[0]);
            playerAmount = (onlinePlayersMethod.getReturnType().equals(Collection.class) ? ((Collection)onlinePlayersMethod.invoke(Bukkit.getServer(), new Object[0])).size() : ((Player[])onlinePlayersMethod.invoke(Bukkit.getServer(), new Object[0])).length);
        }
        catch (final Exception e) {
            playerAmount = Bukkit.getOnlinePlayers().size();
        }
        final int onlineMode = Bukkit.getOnlineMode() ? 1 : 0;
        final String bukkitVersion = Bukkit.getVersion();
        final String bukkitName = Bukkit.getName();
        final String javaVersion = System.getProperty("java.version");
        final String osName = System.getProperty("os.name");
        final String osArch = System.getProperty("os.arch");
        final String osVersion = System.getProperty("os.version");
        final int coreCount = Runtime.getRuntime().availableProcessors();
        final JsonObject data = new JsonObject();
        data.addProperty("serverUUID", ApiMetricsLite.serverUUID);
        data.addProperty("playerAmount", (Number)playerAmount);
        data.addProperty("onlineMode", (Number)onlineMode);
        data.addProperty("bukkitVersion", bukkitVersion);
        data.addProperty("bukkitName", bukkitName);
        data.addProperty("javaVersion", javaVersion);
        data.addProperty("osName", osName);
        data.addProperty("osArch", osArch);
        data.addProperty("osVersion", osVersion);
        data.addProperty("coreCount", (Number)coreCount);
        return data;
    }
    
    private void submitData() {
        final JsonObject data = this.getServerData();
        final JsonArray pluginData = new JsonArray();
        for (final Class<?> service : Bukkit.getServicesManager().getKnownServices()) {
            try {
                service.getField("B_STATS_VERSION");
                for (final RegisteredServiceProvider<?> provider : Bukkit.getServicesManager().getRegistrations((Class)service)) {
                    try {
                        final Object plugin = provider.getService().getMethod("getPluginData", (Class[])new Class[0]).invoke(provider.getProvider(), new Object[0]);
                        if (plugin instanceof JsonObject) {
                            pluginData.add((JsonElement)plugin);
                        }
                        else {
                            try {
                                final Class<?> jsonObjectJsonSimple = Class.forName("org.json.simple.JSONObject");
                                if (!plugin.getClass().isAssignableFrom(jsonObjectJsonSimple)) {
                                    continue;
                                }
                                final Method jsonStringGetter = jsonObjectJsonSimple.getDeclaredMethod("toJSONString", (Class<?>[])new Class[0]);
                                jsonStringGetter.setAccessible(true);
                                final String jsonString = (String)jsonStringGetter.invoke(plugin, new Object[0]);
                                final JsonObject object = new JsonParser().parse(jsonString).getAsJsonObject();
                                pluginData.add((JsonElement)object);
                            }
                            catch (final ClassNotFoundException e) {
                                if (!ApiMetricsLite.logFailedRequests) {
                                    continue;
                                }
                                MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI][BSTATS] Encountered exception while posting request!", e);
                            }
                        }
                    }
                    catch (final NullPointerException | NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {}
                }
            }
            catch (final NoSuchFieldException ex2) {}
        }
        data.add("plugins", (JsonElement)pluginData);
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    sendData(ApiMetricsLite.this.plugin, data);
                }
                catch (final Exception e) {
                    if (ApiMetricsLite.logFailedRequests) {
                        MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI][BSTATS] Could not submit plugin stats of " + ApiMetricsLite.this.plugin.getName(), e);
                    }
                }
            }
        }).start();
    }
    
    private static void sendData(final Plugin plugin, final JsonObject data) throws Exception {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null!");
        }
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalAccessException("This method must not be called from the main thread!");
        }
        if (ApiMetricsLite.logSentData) {
            MinecraftVersion.getLogger().info("[NBTAPI][BSTATS] Sending data to bStats: " + data.toString());
        }
        final HttpsURLConnection connection = (HttpsURLConnection)new URL("https://bStats.org/submitData/bukkit").openConnection();
        final byte[] compressedData = compress(data.toString());
        connection.setRequestMethod("POST");
        connection.addRequestProperty("Accept", "application/json");
        connection.addRequestProperty("Connection", "close");
        connection.addRequestProperty("Content-Encoding", "gzip");
        connection.addRequestProperty("Content-Length", String.valueOf(compressedData.length));
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("User-Agent", "MC-Server/1");
        connection.setDoOutput(true);
        final DataOutputStream outputStream = new DataOutputStream(connection.getOutputStream());
        outputStream.write(compressedData);
        outputStream.flush();
        outputStream.close();
        final InputStream inputStream = connection.getInputStream();
        final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        final StringBuilder builder = new StringBuilder();
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            builder.append(line);
        }
        bufferedReader.close();
        if (ApiMetricsLite.logResponseStatusText) {
            MinecraftVersion.getLogger().info("[NBTAPI][BSTATS] Sent data to bStats and received response: " + builder.toString());
        }
    }
    
    private static byte[] compress(final String str) throws IOException {
        if (str == null) {
            return new byte[0];
        }
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final GZIPOutputStream gzip = new GZIPOutputStream(outputStream);
        gzip.write(str.getBytes(StandardCharsets.UTF_8));
        gzip.close();
        return outputStream.toByteArray();
    }
}
