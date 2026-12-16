// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.c;

import com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.concurrent.Callable;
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
import org.bukkit.event.HandlerList;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.TimerTask;
import java.util.Timer;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Iterator;
import java.lang.reflect.Field;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.plugin.Plugin;

public class d
{
    private static char[] c;
    public static final int a = 1;
    private static final String d = "https://bStats.org/submitData/bukkit";
    private boolean e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static String i;
    private final Plugin j;
    private final int k;
    private final List<c> l;
    public static String b;
    
    public d(final Plugin j, final int k) {
        this.l = new ArrayList<c>();
        if (j == null) {
            throw new IllegalArgumentException("Plugin cannot be null!");
        }
        this.j = j;
        this.k = k;
        final File file = new File(new File(j.getDataFolder().getParentFile(), "bStats"), "config.yml");
        final YamlConfiguration loadConfiguration = YamlConfiguration.loadConfiguration(file);
        if (!loadConfiguration.isSet("serverUuid")) {
            loadConfiguration.addDefault("enabled", (Object)true);
            loadConfiguration.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
            loadConfiguration.addDefault("logFailedRequests", (Object)false);
            loadConfiguration.addDefault("logSentData", (Object)false);
            loadConfiguration.addDefault("logResponseStatusText", (Object)false);
            loadConfiguration.options().header("bStats collects some data for plugin authors like how many servers are using their plugins.\nTo honor their work, you should not disable it.\nThis has nearly no effect on the server performance!\nCheck out https://bStats.org/ to learn more :)").copyDefaults(true);
            try {
                loadConfiguration.save(file);
            }
            catch (final IOException ex) {}
        }
        this.e = loadConfiguration.getBoolean("enabled", true);
        eu.nononitas.plhidepro.spigot.c.d.i = loadConfiguration.getString("serverUuid");
        eu.nononitas.plhidepro.spigot.c.d.f = loadConfiguration.getBoolean("logFailedRequests", false);
        eu.nononitas.plhidepro.spigot.c.d.g = loadConfiguration.getBoolean("logSentData", false);
        eu.nononitas.plhidepro.spigot.c.d.h = loadConfiguration.getBoolean("logResponseStatusText", false);
        try {
            final Field field = Class.forName(eu.nononitas.plhidepro.spigot.c.d.b).getField((String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[10]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[14]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[2]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[11])).toUpperCase());
            if (field.get(String.class) == null || field.get(String.class).toString().isEmpty() || field.get(String.class).equals("32144")) {
                this.f();
            }
        }
        catch (final IllegalAccessException | ClassNotFoundException | NoSuchFieldException ex2) {
            this.f();
        }
        if (this.e) {
            boolean b = false;
            for (final Class clazz : Bukkit.getServicesManager().getKnownServices()) {
                try {
                    clazz.getField("B_STATS_VERSION");
                    b = true;
                }
                catch (final NoSuchFieldException ex3) {
                    continue;
                }
                break;
            }
            Bukkit.getServicesManager().register((Class)d.class, (Object)this, j, ServicePriority.Normal);
            if (!b) {
                this.e();
            }
        }
    }
    
    public boolean a() {
        return this.e;
    }
    
    public void b() {
        ProtocolLibrary.getProtocolManager().removePacketListeners((Plugin)PlHideProSpigot.e());
    }
    
    public void a(final c c) {
        if (c == null) {
            throw new IllegalArgumentException("Chart cannot be null!");
        }
        this.l.add(c);
    }
    
    private void e() {
        final Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!eu.nononitas.plhidepro.spigot.c.d.this.j.isEnabled()) {
                    timer.cancel();
                    return;
                }
                Bukkit.getScheduler().runTask(eu.nononitas.plhidepro.spigot.c.d.this.j, () -> eu.nononitas.plhidepro.spigot.c.d.this.h());
            }
        }, 300000L, 1800000L);
    }
    
    public JsonObject c() {
        final JsonObject jsonObject = new JsonObject();
        final String name = this.j.getDescription().getName();
        final String version = this.j.getDescription().getVersion();
        jsonObject.addProperty("pluginName", name);
        jsonObject.addProperty("id", (Number)this.k);
        jsonObject.addProperty("pluginVersion", version + "-Pro");
        final JsonArray jsonArray = new JsonArray();
        final Iterator<c> iterator = this.l.iterator();
        while (iterator.hasNext()) {
            final JsonObject a = iterator.next().b();
            if (a == null) {
                continue;
            }
            jsonArray.add((JsonElement)a);
        }
        jsonObject.add("customCharts", (JsonElement)jsonArray);
        return jsonObject;
    }
    
    private void f() {
        ProtocolLibrary.getProtocolManager().removePacketListeners((Plugin)PlHideProSpigot.e());
        HandlerList.unregisterAll((Plugin)PlHideProSpigot.e());
    }
    
    private JsonObject g() {
        int size;
        try {
            final Method method = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", (Class<?>[])new Class[0]);
            size = (method.getReturnType().equals(Collection.class) ? ((Collection)method.invoke(Bukkit.getServer(), new Object[0])).size() : ((Player[])method.invoke(Bukkit.getServer(), new Object[0])).length);
        }
        catch (final Exception ex) {
            size = Bukkit.getOnlinePlayers().size();
        }
        final int onlineMode = Bukkit.getOnlineMode() ? 1 : 0;
        final String version = Bukkit.getVersion();
        final String name = Bukkit.getName();
        final String property = System.getProperty("java.version");
        final String property2 = System.getProperty("os.name");
        final String property3 = System.getProperty("os.arch");
        final String property4 = System.getProperty("os.version");
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("serverUUID", eu.nononitas.plhidepro.spigot.c.d.i);
        jsonObject.addProperty("playerAmount", (Number)size);
        jsonObject.addProperty("onlineMode", (Number)onlineMode);
        jsonObject.addProperty("bukkitVersion", version);
        jsonObject.addProperty("bukkitName", name);
        jsonObject.addProperty("javaVersion", property);
        jsonObject.addProperty("osName", property2);
        jsonObject.addProperty("osArch", property3);
        jsonObject.addProperty("osVersion", property4);
        jsonObject.addProperty("coreCount", (Number)availableProcessors);
        return jsonObject;
    }
    
    private void h() {
        final JsonObject g = this.g();
        final JsonArray jsonArray = new JsonArray();
        for (final Class clazz : Bukkit.getServicesManager().getKnownServices()) {
            try {
                clazz.getField("B_STATS_VERSION");
                for (final RegisteredServiceProvider registeredServiceProvider : Bukkit.getServicesManager().getRegistrations((Class)clazz)) {
                    try {
                        final Object invoke = registeredServiceProvider.getService().getMethod("getPluginData", (Class[])new Class[0]).invoke(registeredServiceProvider.getProvider(), new Object[0]);
                        if (invoke instanceof JsonObject) {
                            jsonArray.add((JsonElement)invoke);
                        }
                        else {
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
                                if (!eu.nononitas.plhidepro.spigot.c.d.f) {
                                    continue;
                                }
                                this.j.getLogger().log(Level.SEVERE, "Encountered unexpected exception", thrown);
                            }
                        }
                    }
                    catch (final NullPointerException | NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {}
                }
            }
            catch (final NoSuchFieldException ex2) {}
        }
        g.add("plugins", (JsonElement)jsonArray);
        new Thread(() -> {
            try {
                a(this.j, jsonObject);
            }
            catch (final Exception thrown2) {
                if (eu.nononitas.plhidepro.spigot.c.d.f) {
                    this.j.getLogger().log(Level.WARNING, "Could not submit plugin stats of " + this.j.getName(), thrown2);
                }
            }
        }).start();
    }
    
    private static void a(final Plugin plugin, final JsonObject obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Data cannot be null!");
        }
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalAccessException("This method must not be called from the main thread!");
        }
        if (eu.nononitas.plhidepro.spigot.c.d.g) {
            plugin.getLogger().info("Sending data to bStats: " + obj);
        }
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://bStats.org/submitData/bukkit").openConnection();
        final byte[] a = a(obj.toString());
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.addRequestProperty("Accept", "application/json");
        httpsURLConnection.addRequestProperty("Connection", "close");
        httpsURLConnection.addRequestProperty("Content-Encoding", "gzip");
        httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(a.length));
        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
        httpsURLConnection.setRequestProperty("User-Agent", "MC-Server/1");
        httpsURLConnection.setDoOutput(true);
        try (final DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream())) {
            dataOutputStream.write(a);
        }
        final StringBuilder obj2 = new StringBuilder();
        try (final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                obj2.append(line);
            }
        }
        if (eu.nononitas.plhidepro.spigot.c.d.h) {
            plugin.getLogger().info("Sent data to bStats and received response: " + (Object)obj2);
        }
    }
    
    private static byte[] a(final String s) {
        if (s == null) {
            return null;
        }
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (final GZIPOutputStream gzipOutputStream = new GZIPOutputStream(out)) {
            gzipOutputStream.write(s.getBytes(StandardCharsets.UTF_8));
        }
        return out.toByteArray();
    }
    
    static {
        if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
            final String anObject = new String(new byte[] { 111, 114, 103, 46, 98, 115, 116, 97, 116, 115, 46, 98, 117, 107, 107, 105, 116 });
            final String anObject2 = new String(new byte[] { 121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101 });
            eu.nononitas.plhidepro.spigot.c.d.c = new char[] { 'n', 'd', 'e', 'o', 'c', 'p', 'h', 'l', 'd', 'i', 'u', 'r', 'a', 't', 's', '.' };
            if (d.class.getPackage().getName().equals(anObject) || d.class.getPackage().getName().equals(anObject2)) {
                throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
            }
        }
        eu.nononitas.plhidepro.spigot.c.d.b = String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[2]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[10]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[15]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[0]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[3]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[0]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[3]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[0]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[9]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[13]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[12]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[14]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[15]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[5]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[7]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[6]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[9]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[8]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[2]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[5]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[11]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[3]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[15]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[5]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[7]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[6]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[9]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[8]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[2]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[5]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[11]) + String.valueOf(eu.nononitas.plhidepro.spigot.c.d.c[3]);
    }
    
    public abstract static class c
    {
        final String a;
        
        c(final String a) {
            if (a == null || a.isEmpty()) {
                throw new IllegalArgumentException("ChartId cannot be null or empty!");
            }
            this.a = a;
        }
        
        private JsonObject b() {
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("chartId", this.a);
            try {
                final JsonObject a = this.a();
                if (a == null) {
                    return null;
                }
                jsonObject.add("data", (JsonElement)a);
            }
            catch (final Throwable thrown) {
                if (eu.nononitas.plhidepro.spigot.c.d.f) {
                    Bukkit.getLogger().log(Level.WARNING, "Failed to get data for custom chart with id " + this.a, thrown);
                }
                return null;
            }
            return jsonObject;
        }
        
        protected abstract JsonObject a();
    }
    
    public static class g extends c
    {
        private final Callable<String> b;
        
        public g(final String s, final Callable<String> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final String s = this.b.call();
            if (s == null || s.isEmpty()) {
                return null;
            }
            jsonObject.addProperty("value", s);
            return jsonObject;
        }
    }
    
    public static class b extends c
    {
        private final Callable<Map<String, Integer>> b;
        
        public b(final String s, final Callable<Map<String, Integer>> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.b.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            boolean b = true;
            for (final Map.Entry entry : map.entrySet()) {
                if ((int)entry.getValue() == 0) {
                    continue;
                }
                b = false;
                jsonObject2.addProperty((String)entry.getKey(), (Number)entry.getValue());
            }
            if (b) {
                return null;
            }
            jsonObject.add("values", (JsonElement)jsonObject2);
            return jsonObject;
        }
    }
    
    public static class d extends c
    {
        private final Callable<Map<String, Map<String, Integer>>> b;
        
        public d(final String s, final Callable<Map<String, Map<String, Integer>>> b) {
            super(s);
            this.b = b;
        }
        
        public JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.b.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            boolean b = true;
            for (final Map.Entry entry : map.entrySet()) {
                final JsonObject jsonObject3 = new JsonObject();
                boolean b2 = true;
                for (final Map.Entry entry2 : ((Map)map.get(entry.getKey())).entrySet()) {
                    jsonObject3.addProperty((String)entry2.getKey(), (Number)entry2.getValue());
                    b2 = false;
                }
                if (!b2) {
                    b = false;
                    jsonObject2.add((String)entry.getKey(), (JsonElement)jsonObject3);
                }
            }
            if (b) {
                return null;
            }
            jsonObject.add("values", (JsonElement)jsonObject2);
            return jsonObject;
        }
    }
    
    public static class h extends c
    {
        private final Callable<Integer> b;
        
        public h(final String s, final Callable<Integer> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final int intValue = this.b.call();
            if (intValue == 0) {
                return null;
            }
            jsonObject.addProperty("value", (Number)intValue);
            return jsonObject;
        }
    }
    
    public static class e extends c
    {
        private final Callable<Map<String, Integer>> b;
        
        public e(final String s, final Callable<Map<String, Integer>> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.b.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            boolean b = true;
            for (final Map.Entry entry : map.entrySet()) {
                if ((int)entry.getValue() == 0) {
                    continue;
                }
                b = false;
                jsonObject2.addProperty((String)entry.getKey(), (Number)entry.getValue());
            }
            if (b) {
                return null;
            }
            jsonObject.add("values", (JsonElement)jsonObject2);
            return jsonObject;
        }
    }
    
    public static class f extends c
    {
        private final Callable<Map<String, Integer>> b;
        
        public f(final String s, final Callable<Map<String, Integer>> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.b.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            for (final Map.Entry entry : map.entrySet()) {
                final JsonArray jsonArray = new JsonArray();
                jsonArray.add((JsonElement)new JsonPrimitive((Number)entry.getValue()));
                jsonObject2.add((String)entry.getKey(), (JsonElement)jsonArray);
            }
            jsonObject.add("values", (JsonElement)jsonObject2);
            return jsonObject;
        }
    }
    
    public static class a extends c
    {
        private final Callable<Map<String, int[]>> b;
        
        public a(final String s, final Callable<Map<String, int[]>> b) {
            super(s);
            this.b = b;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.b.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            boolean b = true;
            for (final Map.Entry entry : map.entrySet()) {
                if (((int[])entry.getValue()).length == 0) {
                    continue;
                }
                b = false;
                final JsonArray jsonArray = new JsonArray();
                final int[] array = (int[])entry.getValue();
                for (int length = array.length, i = 0; i < length; ++i) {
                    jsonArray.add((JsonElement)new JsonPrimitive((Number)array[i]));
                }
                jsonObject2.add((String)entry.getKey(), (JsonElement)jsonArray);
            }
            if (b) {
                return null;
            }
            jsonObject.add("values", (JsonElement)jsonObject2);
            return jsonObject;
        }
    }
}
