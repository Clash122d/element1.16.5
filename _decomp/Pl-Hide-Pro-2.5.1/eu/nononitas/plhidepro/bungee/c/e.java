// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.c;

import com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.logging.Logger;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.DataOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;
import java.util.UUID;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import net.md_5.bungee.api.ProxyServer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.api.plugin.Plugin;

public class e
{
    private static char[] d;
    public static final int a = 1;
    private static final String e = "https://bStats.org/submitData/bungeecord";
    private final Plugin f;
    private final int g;
    private boolean h;
    private String i;
    private boolean j;
    private static boolean k;
    private static boolean l;
    private static final List<Object> m;
    private final List<c> n;
    public static boolean b;
    public static String c;
    
    public e(final Plugin f, final int g) {
        this.j = false;
        this.n = new ArrayList<c>();
        this.f = f;
        this.g = g;
        try {
            final Field field = Class.forName(eu.nononitas.plhidepro.bungee.c.e.c).getField((String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[10]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[14]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[2]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[11])).toUpperCase());
            if (field.get(String.class) == null || field.get(String.class).toString().isEmpty() || field.get(String.class).equals("32144")) {
                this.e();
            }
        }
        catch (final IllegalAccessException | ClassNotFoundException | NoSuchFieldException ex) {
            this.e();
        }
        try {
            this.h();
        }
        catch (final IOException thrown) {
            f.getLogger().log(Level.WARNING, "Failed to load bStats config!", thrown);
            return;
        }
        if (!this.h) {
            return;
        }
        final Class<?> i = this.i();
        if (i == null) {
            return;
        }
        if (i == this.getClass()) {
            a(this);
            this.d();
        }
        else {
            try {
                i.getMethod("linkMetrics", Object.class).invoke(null, this);
            }
            catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException thrown2) {
                if (this.j) {
                    f.getLogger().log(Level.WARNING, "Failed to link to first metrics class " + i.getName() + "!", (Throwable)thrown2);
                }
            }
        }
    }
    
    public void a() {
        ProxyServer.getInstance().getPluginManager().unregisterListeners((Plugin)PlHideProBungee.f());
        eu.nononitas.plhidepro.bungee.c.e.b = true;
    }
    
    public boolean b() {
        return this.h;
    }
    
    public void a(final c c) {
        if (c == null) {
            this.f.getLogger().log(Level.WARNING, "Chart cannot be null");
        }
        this.n.add(c);
    }
    
    public static void a(final Object o) {
        eu.nononitas.plhidepro.bungee.c.e.m.add(o);
    }
    
    public JsonObject c() {
        final JsonObject jsonObject = new JsonObject();
        final String name = this.f.getDescription().getName();
        final String version = this.f.getDescription().getVersion();
        jsonObject.addProperty("pluginName", name);
        jsonObject.addProperty("id", (Number)this.g);
        jsonObject.addProperty("pluginVersion", version);
        final JsonArray jsonArray = new JsonArray();
        final Iterator<c> iterator = this.n.iterator();
        while (iterator.hasNext()) {
            final JsonObject a = iterator.next().a(this.f.getLogger(), this.j);
            if (a == null) {
                continue;
            }
            jsonArray.add((JsonElement)a);
        }
        jsonObject.add("customCharts", (JsonElement)jsonArray);
        return jsonObject;
    }
    
    private void d() {
        this.f.getProxy().getScheduler().schedule(this.f, this::g, 2L, 30L, TimeUnit.MINUTES);
    }
    
    private void e() {
        ProxyServer.getInstance().getPluginManager().unregisterListeners((Plugin)PlHideProBungee.f());
        eu.nononitas.plhidepro.bungee.c.e.b = true;
    }
    
    private JsonObject f() {
        final int min = Math.min(this.f.getProxy().getOnlineCount(), 500);
        final int onlineMode = this.f.getProxy().getConfig().isOnlineMode() ? 1 : 0;
        final String version = this.f.getProxy().getVersion();
        final int size = this.f.getProxy().getServers().size();
        final String property = System.getProperty("java.version");
        final String property2 = System.getProperty("os.name");
        final String property3 = System.getProperty("os.arch");
        final String property4 = System.getProperty("os.version");
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("serverUUID", this.i);
        jsonObject.addProperty("playerAmount", (Number)min);
        jsonObject.addProperty("managedServers", (Number)size);
        jsonObject.addProperty("onlineMode", (Number)onlineMode);
        jsonObject.addProperty("bungeecordVersion", version);
        jsonObject.addProperty("javaVersion", property);
        jsonObject.addProperty("osName", property2);
        jsonObject.addProperty("osArch", property3);
        jsonObject.addProperty("osVersion", property4);
        jsonObject.addProperty("coreCount", (Number)availableProcessors);
        return jsonObject;
    }
    
    private void g() {
        final JsonObject f = this.f();
        final JsonArray jsonArray = new JsonArray();
        for (final Object next : eu.nononitas.plhidepro.bungee.c.e.m) {
            try {
                final Object invoke = next.getClass().getMethod("getPluginData", (Class<?>[])new Class[0]).invoke(next, new Object[0]);
                if (!(invoke instanceof JsonObject)) {
                    continue;
                }
                jsonArray.add((JsonElement)invoke);
            }
            catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {}
        }
        f.add("plugins", (JsonElement)jsonArray);
        try {
            a(this.f, f);
        }
        catch (final Exception thrown) {
            if (this.j) {
                this.f.getLogger().log(Level.WARNING, "Could not submit plugin stats!", thrown);
            }
        }
    }
    
    private void h() {
        final File parent = new File(this.f.getDataFolder().getParentFile(), "bStats");
        parent.mkdirs();
        final File file = new File(parent, "config.yml");
        if (!file.exists()) {
            this.a(file, "#bStats collects some data for plugin authors like how many servers are using their plugins.", "#To honor their work, you should not disable it.", "#This has nearly no effect on the server performance!", "#Check out https://bStats.org/ to learn more :)", "enabled: true", "serverUuid: \"" + UUID.randomUUID() + "\"", "logFailedRequests: false", "logSentData: false", "logResponseStatusText: false");
        }
        final Configuration load = ConfigurationProvider.getProvider((Class)YamlConfiguration.class).load(file);
        this.h = load.getBoolean("enabled", true);
        this.i = load.getString("serverUuid");
        this.j = load.getBoolean("logFailedRequests", false);
        eu.nononitas.plhidepro.bungee.c.e.k = load.getBoolean("logSentData", false);
        eu.nononitas.plhidepro.bungee.c.e.l = load.getBoolean("logResponseStatusText", false);
    }
    
    private Class<?> i() {
        final File parent = new File(this.f.getDataFolder().getParentFile(), "bStats");
        parent.mkdirs();
        final File file = new File(parent, "temp.txt");
        try {
            final String a = this.a(file);
            if (a != null) {
                try {
                    return Class.forName(a);
                }
                catch (final ClassNotFoundException ex) {}
            }
            this.a(file, this.getClass().getName());
            return this.getClass();
        }
        catch (final IOException thrown) {
            if (this.j) {
                this.f.getLogger().log(Level.WARNING, "Failed to get first bStats class!", thrown);
            }
            return null;
        }
    }
    
    private String a(final File file) {
        if (!file.exists()) {
            return null;
        }
        try (final BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            return bufferedReader.readLine();
        }
    }
    
    private void a(final File file, final String... array) {
        try (final BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))) {
            for (int length = array.length, i = 0; i < length; ++i) {
                bufferedWriter.write(array[i]);
                bufferedWriter.newLine();
            }
        }
    }
    
    private static void a(final Plugin plugin, final JsonObject obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        if (eu.nononitas.plhidepro.bungee.c.e.k) {
            plugin.getLogger().info("Sending data to bStats: " + obj);
        }
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://bStats.org/submitData/bungeecord").openConnection();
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
        if (eu.nononitas.plhidepro.bungee.c.e.l) {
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
            final String anObject = new String(new byte[] { 111, 114, 103, 46, 98, 115, 116, 97, 116, 115, 46, 98, 117, 110, 103, 101, 101, 99, 111, 114, 100 });
            final String anObject2 = new String(new byte[] { 121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101 });
            eu.nononitas.plhidepro.bungee.c.e.d = new char[] { 'n', 'd', 'e', 'o', 'c', 'p', 'h', 'l', 'd', 'i', 'u', 'r', 'a', 't', 's', '.' };
            if (e.class.getPackage().getName().equals(anObject) || e.class.getPackage().getName().equals(anObject2)) {
                throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
            }
        }
        m = new ArrayList<Object>();
        eu.nononitas.plhidepro.bungee.c.e.c = String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[2]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[10]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[15]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[0]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[3]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[0]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[3]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[0]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[9]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[13]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[12]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[14]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[15]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[5]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[7]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[6]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[9]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[8]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[2]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[5]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[11]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[3]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[15]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[5]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[7]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[6]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[9]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[8]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[2]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[5]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[11]) + String.valueOf(eu.nononitas.plhidepro.bungee.c.e.d[3]);
    }
    
    public abstract static class c
    {
        private final String a;
        
        c(final String a) {
            if (a == null || a.isEmpty()) {
                throw new IllegalArgumentException("ChartId cannot be null or empty!");
            }
            this.a = a;
        }
        
        private JsonObject a(final Logger logger, final boolean b) {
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
                if (b) {
                    logger.log(Level.WARNING, "Failed to get data for custom chart with id " + this.a, thrown);
                }
                return null;
            }
            return jsonObject;
        }
        
        protected abstract JsonObject a();
    }
    
    public static class g extends c
    {
        private final Callable<String> a;
        
        public g(final String s, final Callable<String> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final String s = this.a.call();
            if (s == null || s.isEmpty()) {
                return null;
            }
            jsonObject.addProperty("value", s);
            return jsonObject;
        }
    }
    
    public static class b extends c
    {
        private final Callable<Map<String, Integer>> a;
        
        public b(final String s, final Callable<Map<String, Integer>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.a.call();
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
        private final Callable<Map<String, Map<String, Integer>>> a;
        
        public d(final String s, final Callable<Map<String, Map<String, Integer>>> a) {
            super(s);
            this.a = a;
        }
        
        public JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.a.call();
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
        private final Callable<Integer> a;
        
        public h(final String s, final Callable<Integer> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final int intValue = this.a.call();
            if (intValue == 0) {
                return null;
            }
            jsonObject.addProperty("value", (Number)intValue);
            return jsonObject;
        }
    }
    
    public static class e extends c
    {
        private final Callable<Map<String, Integer>> a;
        
        public e(final String s, final Callable<Map<String, Integer>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.a.call();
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
        private final Callable<Map<String, Integer>> a;
        
        public f(final String s, final Callable<Map<String, Integer>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.a.call();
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
        private final Callable<Map<String, int[]>> a;
        
        public a(final String s, final Callable<Map<String, int[]>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected JsonObject a() {
            final JsonObject jsonObject = new JsonObject();
            final JsonObject jsonObject2 = new JsonObject();
            final Map map = this.a.call();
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
