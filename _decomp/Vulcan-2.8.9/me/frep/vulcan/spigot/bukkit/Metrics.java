// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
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
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import org.bukkit.plugin.ServicePriority;
import me.frep.vulcan.spigot.Vulcan_u;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.List;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

public class Metrics
{
    private final ThreadFactory threadFactory;
    private final ScheduledExecutorService scheduler;
    public static final int B_STATS_VERSION = 1;
    private static final String URL = "https://bStats.org/submitData/bukkit";
    private boolean enabled;
    private static boolean logFailedRequests;
    private static boolean logSentData;
    private static boolean logResponseStatusText;
    private static String serverUUID;
    private final Plugin plugin;
    private final int pluginId;
    private final List charts;
    private static final long a;
    
    public Metrics(final Plugin plugin, final int pluginId) {
        this.threadFactory = Metrics::lambda$new$0;
        this.scheduler = Executors.newScheduledThreadPool(1, this.threadFactory);
        this.charts = new ArrayList();
        if (plugin == null) {
            throw new IllegalArgumentException("Plugin cannot be null!");
        }
        this.plugin = plugin;
        this.pluginId = pluginId;
        final File file = new File(new File(plugin.getDataFolder().getParentFile(), "bStats"), "config.yml");
        final YamlConfiguration loadConfiguration = YamlConfiguration.loadConfiguration(file);
        Label_0196: {
            try {
                if (!loadConfiguration.isSet("serverUuid")) {
                    loadConfiguration.addDefault("enabled", (Object)true);
                    loadConfiguration.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
                    loadConfiguration.addDefault("logFailedRequests", (Object)false);
                    loadConfiguration.addDefault("logSentData", (Object)false);
                    loadConfiguration.addDefault("logResponseStatusText", (Object)false);
                    loadConfiguration.options().header("bStats collects some data for plugin authors like how many servers are using their plugins.\nTo honor their work, you should not disable it.\nThis has nearly no effect on the server performance!\nCheck out https://bStats.org/ to learn more :)").copyDefaults(true);
                    final YamlConfiguration yamlConfiguration = loadConfiguration;
                    final File file2 = file;
                    yamlConfiguration.save(file2);
                }
                break Label_0196;
            }
            catch (final NoSuchFieldException ex) {
                throw a(ex);
            }
            try {
                final YamlConfiguration yamlConfiguration = loadConfiguration;
                final File file2 = file;
                yamlConfiguration.save(file2);
            }
            catch (final IOException ex2) {}
        }
        this.enabled = loadConfiguration.getBoolean("enabled", true);
        Metrics.serverUUID = loadConfiguration.getString("serverUuid");
        Metrics.logFailedRequests = loadConfiguration.getBoolean("logFailedRequests", false);
        Metrics.logSentData = loadConfiguration.getBoolean("logSentData", false);
        Metrics.logResponseStatusText = loadConfiguration.getBoolean("logResponseStatusText", false);
        if (this.enabled) {
            boolean b = false;
            for (final Class clazz : Bukkit.getServicesManager().getKnownServices()) {
                try {
                    final Class clazz2 = clazz;
                    clazz2.getField(Vulcan_u.c(clazz2, "B_STATS_VERSION"));
                    b = true;
                }
                catch (final NoSuchFieldException ex3) {
                    continue;
                }
                break;
            }
            try {
                Bukkit.getServicesManager().register((Class)Metrics.class, (Object)this, plugin, ServicePriority.Normal);
                if (!b) {
                    this.startSubmitting();
                }
            }
            catch (final IOException ex4) {
                throw a(ex4);
            }
        }
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void addCustomChart(final Vulcan_eK vulcan_eK) {
        try {
            if (vulcan_eK == null) {
                throw new IllegalArgumentException("Chart cannot be null!");
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        this.charts.add(vulcan_eK);
    }
    
    private void startSubmitting() {
        final Runnable runnable = this::lambda$startSubmitting$1;
        final long n = (long)(60000.0 * (3.0 + Math.random() * 3.0));
        final long n2 = (long)(60000.0 * (Math.random() * 30.0));
        this.scheduler.schedule(runnable, n, TimeUnit.MILLISECONDS);
        this.scheduler.scheduleAtFixedRate(runnable, n + n2, 1800000L, TimeUnit.MILLISECONDS);
    }
    
    public JsonObject getPluginData() {
        final long l = Metrics.a ^ 0x2BE4CC039574L ^ 0x5BD6BD516DADL;
        final JsonObject jsonObject = new JsonObject();
        final String name = this.plugin.getDescription().getName();
        final String version = this.plugin.getDescription().getVersion();
        jsonObject.addProperty("pluginName", name);
        jsonObject.addProperty("id", (Number)this.pluginId);
        jsonObject.addProperty("pluginVersion", version);
        final JsonArray jsonArray = new JsonArray();
        final Iterator iterator = this.charts.iterator();
        while (iterator.hasNext()) {
            final JsonObject vulcan_F = Vulcan_eK.Vulcan_F(new Object[] { iterator.next(), l });
            try {
                if (vulcan_F == null) {
                    continue;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            jsonArray.add((JsonElement)vulcan_F);
        }
        jsonObject.add("customCharts", (JsonElement)jsonArray);
        return jsonObject;
    }
    
    private JsonObject getServerData() {
        int size;
        try {
            final Method method = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", (Class<?>[])new Class[0]);
            int n = 0;
            Label_0073: {
                try {
                    if (method.getReturnType().equals(Collection.class)) {
                        n = ((Collection)method.invoke(Bukkit.getServer(), new Object[0])).size();
                        break Label_0073;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                n = ((Player[])method.invoke(Bukkit.getServer(), new Object[0])).length;
            }
            size = n;
        }
        catch (final Exception ex2) {
            size = Bukkit.getOnlinePlayers().size();
        }
        int n2 = 0;
        Label_0102: {
            try {
                if (Bukkit.getOnlineMode()) {
                    n2 = 1;
                    break Label_0102;
                }
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
            n2 = 0;
        }
        final int i = n2;
        final String version = Bukkit.getVersion();
        final String name = Bukkit.getName();
        final String property = System.getProperty("java.version");
        final String property2 = System.getProperty("os.name");
        final String property3 = System.getProperty("os.arch");
        final String property4 = System.getProperty("os.version");
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("serverUUID", Metrics.serverUUID);
        jsonObject.addProperty("playerAmount", (Number)size);
        jsonObject.addProperty("onlineMode", (Number)i);
        jsonObject.addProperty("bukkitVersion", version);
        jsonObject.addProperty("bukkitName", name);
        jsonObject.addProperty("javaVersion", property);
        jsonObject.addProperty("osName", property2);
        jsonObject.addProperty("osArch", property3);
        jsonObject.addProperty("osVersion", property4);
        jsonObject.addProperty("coreCount", (Number)availableProcessors);
        return jsonObject;
    }
    
    private void submitData() {
        final JsonObject serverData = this.getServerData();
        final JsonArray jsonArray = new JsonArray();
        for (final Class clazz : Bukkit.getServicesManager().getKnownServices()) {
            try {
                final Class clazz2 = clazz;
                clazz2.getField(Vulcan_u.c(clazz2, "B_STATS_VERSION"));
                for (final RegisteredServiceProvider registeredServiceProvider : Bukkit.getServicesManager().getRegistrations((Class)clazz)) {
                    try {
                        final Class service = registeredServiceProvider.getService();
                        final String s = "getPluginData";
                        final Class[] parameterTypes = new Class[0];
                        final Object invoke = service.getMethod(Vulcan_u.b(s, service, parameterTypes), (Class[])parameterTypes).invoke(registeredServiceProvider.getProvider(), new Object[0]);
                        try {
                            if (invoke instanceof JsonObject) {
                                jsonArray.add((JsonElement)invoke);
                                continue;
                            }
                        }
                        catch (final ClassNotFoundException ex) {
                            throw a(ex);
                        }
                        try {
                            final Class<?> forName = Class.forName("org.json.simple.JSONObject");
                            if (!((JsonObject)invoke).getClass().isAssignableFrom(forName)) {
                                continue;
                            }
                            final Method declaredMethod = forName.getDeclaredMethod("toJSONString", (Class[])new Class[0]);
                            declaredMethod.setAccessible(true);
                            jsonArray.add((JsonElement)new JsonParser().parse((String)declaredMethod.invoke(invoke, new Object[0])).getAsJsonObject());
                        }
                        catch (final ClassNotFoundException thrown) {
                            try {
                                if (Metrics.logFailedRequests) {
                                    this.plugin.getLogger().log(Level.SEVERE, "Encountered unexpected exception", thrown);
                                    continue;
                                }
                                continue;
                            }
                            catch (final ClassNotFoundException ex2) {
                                throw a(ex2);
                            }
                        }
                    }
                    catch (final NullPointerException | NoSuchMethodException | IllegalAccessException | InvocationTargetException ex3) {}
                }
            }
            catch (final NoSuchFieldException ex4) {}
        }
        serverData.add("plugins", (JsonElement)jsonArray);
        new Thread(this::lambda$submitData$2).start();
    }
    
    private static void sendData(final Plugin plugin, final JsonObject obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("Data cannot be null!");
            }
        }
        catch (final Throwable t) {
            throw a(t);
        }
        try {
            if (Bukkit.isPrimaryThread()) {
                throw new IllegalAccessException("This method must not be called from the main thread!");
            }
        }
        catch (final Throwable t2) {
            throw a(t2);
        }
        try {
            if (Metrics.logSentData) {
                plugin.getLogger().info("Sending data to bStats: " + obj);
            }
        }
        catch (final Throwable t3) {
            throw a(t3);
        }
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://bStats.org/submitData/bukkit").openConnection();
        final byte[] compress = compress(obj.toString());
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.addRequestProperty("Accept", "application/json");
        httpsURLConnection.addRequestProperty("Connection", "close");
        httpsURLConnection.addRequestProperty("Content-Encoding", "gzip");
        httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(compress.length));
        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
        httpsURLConnection.setRequestProperty("User-Agent", "MC-Server/1");
        httpsURLConnection.setDoOutput(true);
        final DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
        Throwable t4 = null;
        try {
            dataOutputStream.write(compress);
            if (dataOutputStream != null) {
                if (t4 != null) {
                    try {
                        dataOutputStream.close();
                    }
                    catch (final Throwable exception) {
                        t4.addSuppressed(exception);
                    }
                }
                else {
                    dataOutputStream.close();
                }
            }
        }
        catch (final Throwable t5) {
            t4 = t5;
            throw t5;
        }
        finally {
            Label_0293: {
                Label_0288: {
                    try {
                        if (dataOutputStream == null) {
                            break Label_0293;
                        }
                        if (t4 == null) {
                            break Label_0288;
                        }
                    }
                    catch (final Throwable t6) {
                        throw a(t6);
                    }
                    try {
                        dataOutputStream.close();
                    }
                    catch (final Throwable exception2) {
                        t4.addSuppressed(exception2);
                    }
                    break Label_0293;
                }
                dataOutputStream.close();
            }
        }
        final StringBuilder obj2 = new StringBuilder();
        final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
        Throwable t7 = null;
        try {
            while (true) {
                final String line = bufferedReader.readLine();
                try {
                    if (line != null) {
                        obj2.append(line);
                        continue;
                    }
                }
                catch (final Throwable t8) {
                    throw a(t8);
                }
                break;
            }
        }
        catch (final Throwable t9) {
            t7 = t9;
            throw t9;
        }
        finally {
            Label_0452: {
                Label_0447: {
                    try {
                        if (bufferedReader == null) {
                            break Label_0452;
                        }
                        if (t7 == null) {
                            break Label_0447;
                        }
                    }
                    catch (final Throwable t10) {
                        throw a(t10);
                    }
                    try {
                        bufferedReader.close();
                    }
                    catch (final Throwable exception3) {
                        t7.addSuppressed(exception3);
                    }
                    break Label_0452;
                }
                bufferedReader.close();
            }
        }
        try {
            if (Metrics.logResponseStatusText) {
                plugin.getLogger().info("Sent data to bStats and received response: " + (Object)obj2);
            }
        }
        catch (final Throwable t11) {
            throw a(t11);
        }
    }
    
    private static byte[] compress(final String s) {
        try {
            if (s == null) {
                return null;
            }
        }
        catch (final Throwable t) {
            throw a(t);
        }
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final GZIPOutputStream gzipOutputStream = new GZIPOutputStream(out);
        Throwable t2 = null;
        try {
            gzipOutputStream.write(s.getBytes(StandardCharsets.UTF_8));
            if (gzipOutputStream != null) {
                if (t2 != null) {
                    try {
                        gzipOutputStream.close();
                    }
                    catch (final Throwable exception) {
                        t2.addSuppressed(exception);
                    }
                }
                else {
                    gzipOutputStream.close();
                }
            }
        }
        catch (final Throwable t3) {
            t2 = t3;
            throw t3;
        }
        finally {
            Label_0116: {
                try {
                    if (gzipOutputStream == null) {
                        return out.toByteArray();
                    }
                    if (t2 == null) {
                        break Label_0116;
                    }
                }
                catch (final Throwable t4) {
                    throw a(t4);
                }
                try {
                    gzipOutputStream.close();
                }
                catch (final Throwable exception2) {
                    t2.addSuppressed(exception2);
                }
                return out.toByteArray();
            }
            gzipOutputStream.close();
        }
        return out.toByteArray();
    }
    
    private void lambda$submitData$2(final JsonObject jsonObject) {
        try {
            sendData(this.plugin, jsonObject);
        }
        catch (final Exception thrown) {
            try {
                if (Metrics.logFailedRequests) {
                    this.plugin.getLogger().log(Level.WARNING, "Could not submit plugin stats of " + this.plugin.getName(), thrown);
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
        }
    }
    
    private void lambda$startSubmitting$1() {
        try {
            if (!this.plugin.isEnabled()) {
                this.scheduler.shutdown();
                return;
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        Bukkit.getScheduler().runTask(this.plugin, this::submitData);
    }
    
    private static Thread lambda$new$0(final Runnable task) {
        return new Thread(task, "bStats-Metrics");
    }
    
    static boolean access$100() {
        return Metrics.logFailedRequests;
    }
    
    static {
        a = Vulcan_a.a(-3072046192402956687L, -6078772127713472755L, MethodHandles.lookup().lookupClass()).a(5275607005858L);
        try {
            if (System.getProperty("bstats.relocatecheck") != null) {
                if (System.getProperty("bstats.relocatecheck").equals("false")) {
                    return;
                }
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        final String anObject = new String(new byte[] { 111, 114, 103, 46, 98, 115, 116, 97, 116, 115, 46, 98, 117, 107, 107, 105, 116 });
        final String s = new String(new byte[] { 121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101 });
        Label_0280: {
            try {
                if (Metrics.class.getPackage().getName().equals(anObject)) {
                    break Label_0280;
                }
                final Class<Metrics> clazz = Metrics.class;
                final Package package1 = clazz.getPackage();
                final String s2 = package1.getName();
                final String s3 = s;
                final boolean b = s2.equals(s3);
                if (b) {
                    break Label_0280;
                }
                return;
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
            try {
                final Class<Metrics> clazz = Metrics.class;
                final Package package1 = clazz.getPackage();
                final String s2 = package1.getName();
                final String s3 = s;
                final boolean b = s2.equals(s3);
                if (b) {
                    throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
                }
            }
            catch (final IllegalArgumentException ex3) {
                throw a(ex3);
            }
        }
    }
    
    private static Throwable a(final Throwable t) {
        return t;
    }
}
