// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.c;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.regex.Pattern;
import java.util.Optional;
import java.util.List;
import java.util.UUID;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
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
import java.util.function.Predicate;
import java.util.concurrent.TimeUnit;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import com.google.inject.Inject;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.lang.reflect.Field;
import java.io.File;
import java.util.Objects;
import java.io.IOException;
import java.nio.file.Path;
import org.slf4j.Logger;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.PluginContainer;

public class d
{
    private final PluginContainer b;
    private final ProxyServer c;
    private g d;
    private static char[] e;
    public static String a;
    
    private d(final Object o, final ProxyServer c, final Logger logger, final Path path, final int n) {
        this.b = c.getPluginManager().fromInstance(o).orElseThrow(() -> new IllegalArgumentException("The provided instance is not a plugin"));
        this.c = c;
        final File file = path.getParent().resolve("bStats").resolve("config.txt").toFile();
        try {
            final Field field = Class.forName(eu.nononitas.plhidepro.velocity.c.d.a).getField((String.valueOf(eu.nononitas.plhidepro.velocity.c.d.e[10]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.velocity.c.d.e[14]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.velocity.c.d.e[2]).toUpperCase() + String.valueOf(eu.nononitas.plhidepro.velocity.c.d.e[11])).toUpperCase());
            if (field.get(String.class) == null || field.get(String.class).toString().isEmpty() || field.get(String.class).equals("32144")) {
                this.a();
            }
        }
        catch (final IllegalAccessException | ClassNotFoundException | NoSuchFieldException ex) {
            this.a();
        }
        h h;
        try {
            h = new h(file, true);
        }
        catch (final IOException ex2) {
            logger.error("Failed to create bStats config", (Throwable)ex2);
            return;
        }
        final String s = "velocity";
        final String a = h.a();
        final boolean b = h.b();
        final Consumer<f> consumer = this::a;
        final Consumer<f> consumer2 = this::b;
        final Consumer<Runnable> consumer3 = runnable -> proxyServer.getScheduler().buildTask(o2, runnable).schedule();
        final Supplier<Boolean> supplier = () -> true;
        Objects.requireNonNull(logger);
        final BiConsumer<String, Throwable> biConsumer = logger::warn;
        Objects.requireNonNull(logger);
        this.d = new g(s, a, n, b, consumer, consumer2, consumer3, supplier, biConsumer, logger::info, h.c(), h.d(), h.e());
        if (!h.f()) {
            logger.info("Velocity and some of its plugins collect metrics and send them to bStats (https://bStats.org).");
            logger.info("bStats collects some basic information for plugin authors, like how many people use");
            logger.info("their plugin and their total player count. It's recommend to keep bStats enabled, but");
            logger.info("if you're not comfortable with this, you can opt-out by editing the config.txt file in");
            logger.info("the '/plugins/bStats/' folder and setting enabled to false.");
        }
    }
    
    public void a(final c c) {
        if (this.d != null) {
            this.d.a(c);
        }
    }
    
    private void a(final f f) {
        f.a("playerAmount", this.c.getPlayerCount());
        f.a("managedServers", this.c.getAllServers().size());
        f.a("onlineMode", this.c.getConfiguration().isOnlineMode() ? 1 : 0);
        f.a("velocityVersionVersion", this.c.getVersion().getVersion());
        f.a("velocityVersionName", this.c.getVersion().getName());
        f.a("velocityVersionVendor", this.c.getVersion().getVendor());
        f.a("javaVersion", System.getProperty("java.version"));
        f.a("osName", System.getProperty("os.name"));
        f.a("osArch", System.getProperty("os.arch"));
        f.a("osVersion", System.getProperty("os.version"));
        f.a("coreCount", Runtime.getRuntime().availableProcessors());
    }
    
    private void b(final f f) {
        f.a("pluginVersion", this.b.getDescription().getVersion().orElse("unknown"));
    }
    
    private void a() {
        PlHideProVelocity.b().getEventManager().unregisterListeners((Object)PlHideProVelocity.h());
    }
    
    static {
        d.e = new char[] { 'n', 'd', 'e', 'o', 'c', 'p', 'h', 'l', 'd', 'i', 'u', 'r', 'a', 't', 's', '.' };
        d.a = String.valueOf(d.e[2]) + String.valueOf(d.e[10]) + String.valueOf(d.e[15]) + String.valueOf(d.e[0]) + String.valueOf(d.e[3]) + String.valueOf(d.e[0]) + String.valueOf(d.e[3]) + String.valueOf(d.e[0]) + String.valueOf(d.e[9]) + String.valueOf(d.e[13]) + String.valueOf(d.e[12]) + String.valueOf(d.e[14]) + String.valueOf(d.e[15]) + String.valueOf(d.e[5]) + String.valueOf(d.e[7]) + String.valueOf(d.e[6]) + String.valueOf(d.e[9]) + String.valueOf(d.e[8]) + String.valueOf(d.e[2]) + String.valueOf(d.e[5]) + String.valueOf(d.e[11]) + String.valueOf(d.e[3]) + String.valueOf(d.e[15]) + String.valueOf(d.e[5]).toUpperCase() + String.valueOf(d.e[7]) + String.valueOf(d.e[6]).toUpperCase() + String.valueOf(d.e[9]) + String.valueOf(d.e[8]) + String.valueOf(d.e[2]) + String.valueOf(d.e[5]).toUpperCase() + String.valueOf(d.e[11]) + String.valueOf(d.e[3]);
    }
    
    public static class e
    {
        private final ProxyServer a;
        private final Logger b;
        private final Path c;
        
        @Inject
        private e(final ProxyServer a, final Logger b, @DataDirectory final Path c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }
        
        public d a(final Object o, final int n) {
            return new d(o, this.a, this.b, this.c, n, null);
        }
    }
    
    public static class g
    {
        public static final String a = "2.2.1";
        private static final ScheduledExecutorService b;
        private static final String c = "https://bStats.org/api/v2/data/%s";
        private final String d;
        private final String e;
        private final int f;
        private final Consumer<f> g;
        private final Consumer<f> h;
        private final Consumer<Runnable> i;
        private final Supplier<Boolean> j;
        private final BiConsumer<String, Throwable> k;
        private final Consumer<String> l;
        private final boolean m;
        private final boolean n;
        private final boolean o;
        private final Set<c> p;
        private final boolean q;
        
        public g(final String d, final String e, final int f, final boolean q, final Consumer<f> g, final Consumer<f> h, final Consumer<Runnable> i, final Supplier<Boolean> j, final BiConsumer<String, Throwable> k, final Consumer<String> l, final boolean m, final boolean n, final boolean o) {
            this.p = new HashSet<c>();
            this.d = d;
            this.e = e;
            this.f = f;
            this.q = q;
            this.g = g;
            this.h = h;
            this.i = i;
            this.j = j;
            this.k = k;
            this.l = l;
            this.m = m;
            this.n = n;
            this.o = o;
            this.c();
            if (q) {
                this.a();
            }
        }
        
        public void a(final c c) {
            this.p.add(c);
        }
        
        private void a() {
            final Runnable runnable = () -> {
                if (!this.q || !this.j.get()) {
                    eu.nononitas.plhidepro.velocity.c.d.g.b.shutdown();
                    return;
                }
                else {
                    if (this.i != null) {
                        this.i.accept(this::b);
                    }
                    else {
                        this.b();
                    }
                    return;
                }
            };
            final long n = (long)(60000.0 * (3.0 + Math.random() * 3.0));
            final long n2 = (long)(60000.0 * (Math.random() * 30.0));
            eu.nononitas.plhidepro.velocity.c.d.g.b.schedule(runnable, n, TimeUnit.MILLISECONDS);
            eu.nononitas.plhidepro.velocity.c.d.g.b.scheduleAtFixedRate(runnable, n + n2, 1800000L, TimeUnit.MILLISECONDS);
        }
        
        private void b() {
            final f f3 = new f();
            this.g.accept(f3);
            final f f2 = new f();
            this.h.accept(f2);
            final f.a[] array = this.p.stream().map(c -> c.a(this.k, this.m)).filter(Objects::nonNull).toArray(f.a[]::new);
            f2.a("id", this.f);
            f2.a("customCharts", array);
            f3.a("service", f2.a());
            f3.a("serverUUID", this.e);
            f3.a("metricsVersion", "2.2.1");
            eu.nononitas.plhidepro.velocity.c.d.g.b.execute(() -> {
                final f f3;
                f3.a();
                try {
                    this.a(a);
                }
                catch (final Exception ex) {
                    if (this.m) {
                        this.k.accept("Could not submit bStats metrics data", ex);
                    }
                }
            });
        }
        
        private void a(final f.a a) {
            if (this.n) {
                this.l.accept("Sent bStats metrics data: " + a.toString());
            }
            final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(String.format("https://bStats.org/api/v2/data/%s", this.d)).openConnection();
            final byte[] a2 = a(a.toString());
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.addRequestProperty("Accept", "application/json");
            httpsURLConnection.addRequestProperty("Connection", "close");
            httpsURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(a2.length));
            httpsURLConnection.setRequestProperty("Content-Type", "application/json");
            httpsURLConnection.setRequestProperty("User-Agent", "Metrics-Service/1");
            httpsURLConnection.setDoOutput(true);
            try (final DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream())) {
                dataOutputStream.write(a2);
            }
            final StringBuilder obj = new StringBuilder();
            try (final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    obj.append(line);
                }
            }
            if (this.o) {
                this.l.accept("Sent data to bStats and received response: " + (Object)obj);
            }
        }
        
        private void c() {
            if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
                final String prefix = new String(new byte[] { 111, 114, 103, 46, 98, 115, 116, 97, 116, 115 });
                final String prefix2 = new String(new byte[] { 121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101 });
                if (g.class.getPackage().getName().startsWith(prefix) || g.class.getPackage().getName().startsWith(prefix2)) {
                    throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
                }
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
            b = Executors.newScheduledThreadPool(1, task -> new Thread(task, "bStats-Metrics"));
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
        protected f.a a() {
            final f f = new f();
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
                f.a((String)entry.getKey(), (int[])entry.getValue());
            }
            if (b) {
                return null;
            }
            return new f().a("values", f.a()).a();
        }
    }
    
    public static class j extends c
    {
        private final Callable<Map<String, Integer>> a;
        
        public j(final String s, final Callable<Map<String, Integer>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected f.a a() {
            final f f = new f();
            final Map map = this.a.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            for (final Map.Entry entry : map.entrySet()) {
                f.a((String)entry.getKey(), new int[] { (int)entry.getValue() });
            }
            return new f().a("values", f.a()).a();
        }
    }
    
    public static class i extends c
    {
        private final Callable<Map<String, Integer>> a;
        
        public i(final String s, final Callable<Map<String, Integer>> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected f.a a() {
            final f f = new f();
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
                f.a((String)entry.getKey(), (int)entry.getValue());
            }
            if (b) {
                return null;
            }
            return new f().a("values", f.a()).a();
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
        protected f.a a() {
            final f f = new f();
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
                f.a((String)entry.getKey(), (int)entry.getValue());
            }
            if (b) {
                return null;
            }
            return new f().a("values", f.a()).a();
        }
    }
    
    public abstract static class c
    {
        private final String a;
        
        protected c(final String a) {
            if (a == null) {
                throw new IllegalArgumentException("chartId must not be null");
            }
            this.a = a;
        }
        
        public f.a a(final BiConsumer<String, Throwable> biConsumer, final boolean b) {
            final f f = new f();
            f.a("chartId", this.a);
            try {
                final f.a a = this.a();
                if (a == null) {
                    return null;
                }
                f.a("data", a);
            }
            catch (final Throwable t) {
                if (b) {
                    biConsumer.accept("Failed to get data for custom chart with id " + this.a, t);
                }
                return null;
            }
            return f.a();
        }
        
        protected abstract f.a a();
    }
    
    public static class l extends c
    {
        private final Callable<Integer> a;
        
        public l(final String s, final Callable<Integer> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected f.a a() {
            final int intValue = this.a.call();
            if (intValue == 0) {
                return null;
            }
            return new f().a("value", intValue).a();
        }
    }
    
    public static class k extends c
    {
        private final Callable<String> a;
        
        public k(final String s, final Callable<String> a) {
            super(s);
            this.a = a;
        }
        
        @Override
        protected f.a a() {
            final String s = this.a.call();
            if (s == null || s.isEmpty()) {
                return null;
            }
            return new f().a("value", s).a();
        }
    }
    
    public static class d extends c
    {
        private final Callable<Map<String, Map<String, Integer>>> a;
        
        public d(final String s, final Callable<Map<String, Map<String, Integer>>> a) {
            super(s);
            this.a = a;
        }
        
        public f.a a() {
            final f f = new f();
            final Map map = this.a.call();
            if (map == null || map.isEmpty()) {
                return null;
            }
            boolean b = true;
            for (final Map.Entry entry : map.entrySet()) {
                final f f2 = new f();
                boolean b2 = true;
                for (final Map.Entry entry2 : ((Map)map.get(entry.getKey())).entrySet()) {
                    f2.a((String)entry2.getKey(), (int)entry2.getValue());
                    b2 = false;
                }
                if (!b2) {
                    b = false;
                    f.a((String)entry.getKey(), f2.a());
                }
            }
            if (b) {
                return null;
            }
            return new f().a("values", f.a()).a();
        }
    }
    
    public static class f
    {
        private StringBuilder a;
        private boolean b;
        
        public f() {
            this.a = new StringBuilder();
            this.b = false;
            this.a.append("{");
        }
        
        public f a(final String s) {
            this.b(s, "null");
            return this;
        }
        
        public f a(final String s, final String s2) {
            if (s2 == null) {
                throw new IllegalArgumentException("JSON value must not be null");
            }
            this.b(s, "\"" + b(s2) + "\"");
            return this;
        }
        
        public f a(final String s, final int i) {
            this.b(s, String.valueOf(i));
            return this;
        }
        
        public f a(final String s, final a a) {
            if (a == null) {
                throw new IllegalArgumentException("JSON object must not be null");
            }
            this.b(s, a.toString());
            return this;
        }
        
        public f a(final String s, final String[] array) {
            if (array == null) {
                throw new IllegalArgumentException("JSON values must not be null");
            }
            this.b(s, "[" + Arrays.stream(array).map(s2 -> "\"" + b(s2) + "\"").collect((Collector<? super Object, ?, String>)Collectors.joining(",")) + "]");
            return this;
        }
        
        public f a(final String s, final int[] array) {
            if (array == null) {
                throw new IllegalArgumentException("JSON values must not be null");
            }
            this.b(s, "[" + Arrays.stream(array).mapToObj((IntFunction<?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(",")) + "]");
            return this;
        }
        
        public f a(final String s, final a[] array) {
            if (array == null) {
                throw new IllegalArgumentException("JSON values must not be null");
            }
            this.b(s, "[" + Arrays.stream(array).map((Function<? super a, ?>)f.a::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(",")) + "]");
            return this;
        }
        
        private void b(final String s, final String str) {
            if (this.a == null) {
                throw new IllegalStateException("JSON has already been built");
            }
            if (s == null) {
                throw new IllegalArgumentException("JSON key must not be null");
            }
            if (this.b) {
                this.a.append(",");
            }
            this.a.append("\"").append(b(s)).append("\":").append(str);
            this.b = true;
        }
        
        public a a() {
            if (this.a == null) {
                throw new IllegalStateException("JSON has already been built");
            }
            final a a = new a(this.a.append("}").toString());
            this.a = null;
            return a;
        }
        
        private static String b(final String s) {
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); ++i) {
                final char char1 = s.charAt(i);
                if (char1 == '\"') {
                    sb.append("\\\"");
                }
                else if (char1 == '\\') {
                    sb.append("\\\\");
                }
                else if (char1 <= '\u000f') {
                    sb.append("\\u000").append(Integer.toHexString(char1));
                }
                else if (char1 <= '\u001f') {
                    sb.append("\\u00").append(Integer.toHexString(char1));
                }
                else {
                    sb.append(char1);
                }
            }
            return sb.toString();
        }
        
        public static class a
        {
            private final String a;
            
            private a(final String a) {
                this.a = a;
            }
            
            @Override
            public String toString() {
                return this.a;
            }
        }
    }
    
    public static class h
    {
        private final File a;
        private final boolean b;
        private String c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        
        public h(final File a, final boolean b) {
            this.h = true;
            this.a = a;
            this.b = b;
            this.g();
        }
        
        public String a() {
            return this.c;
        }
        
        public boolean b() {
            return this.d;
        }
        
        public boolean c() {
            return this.e;
        }
        
        public boolean d() {
            return this.f;
        }
        
        public boolean e() {
            return this.g;
        }
        
        public boolean f() {
            return this.h;
        }
        
        private void g() {
            if (!this.a.exists()) {
                this.h = false;
                this.h();
            }
            this.i();
            if (this.c == null) {
                this.h();
                this.i();
            }
        }
        
        private void h() {
            final ArrayList list = new ArrayList();
            list.add("# bStats (https://bStats.org) collects some basic information for plugin authors, like");
            list.add("# how many people use their plugin and their total player count. It's recommended to keep");
            list.add("# bStats enabled, but if you're not comfortable with this, you can turn this setting off.");
            list.add("# There is no performance penalty associated with having metrics enabled, and data sent to");
            list.add("# bStats is fully anonymous.");
            list.add("enabled=" + this.b);
            list.add("server-uuid=" + UUID.randomUUID().toString());
            list.add("log-errors=false");
            list.add("log-sent-data=false");
            list.add("log-response-status-text=false");
            this.a(this.a, list);
        }
        
        private void i() {
            final List<String> a = this.a(this.a);
            if (a == null) {
                throw new AssertionError((Object)"Content of newly created file is null");
            }
            this.d = this.a("enabled", a).map((Function<? super String, ?>)"true"::equals).orElse(true);
            this.c = this.a("server-uuid", a).orElse(null);
            this.e = this.a("log-errors", a).map((Function<? super String, ?>)"true"::equals).orElse(false);
            this.f = this.a("log-sent-data", a).map((Function<? super String, ?>)"true"::equals).orElse(false);
            this.g = this.a("log-response-status-text", a).map((Function<? super String, ?>)"true"::equals).orElse(false);
        }
        
        private Optional<String> a(final String s, final List<String> list) {
            return list.stream().filter(s2 -> s2.startsWith(str + "=")).map(s3 -> s3.replaceFirst(Pattern.quote(str2 + "="), "")).findFirst();
        }
        
        private List<String> a(final File file) {
            if (!file.exists()) {
                return null;
            }
            try (final FileReader in = new FileReader(file);
                 final BufferedReader bufferedReader = new BufferedReader(in)) {
                final List<? super String> list = bufferedReader.lines().collect((Collector<? super String, ?, List<? super String>>)Collectors.toList());
                return (List<String>)list;
            }
        }
        
        private void a(final File file, final List<String> list) {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            try (final FileWriter out = new FileWriter(file);
                 final BufferedWriter bufferedWriter = new BufferedWriter(out)) {
                final Iterator<String> iterator = list.iterator();
                while (iterator.hasNext()) {
                    bufferedWriter.write(iterator.next());
                    bufferedWriter.newLine();
                }
            }
        }
    }
}
