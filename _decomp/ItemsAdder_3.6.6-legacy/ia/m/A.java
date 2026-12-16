// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import java.util.zip.ZipEntry;
import java.net.URL;
import java.security.CodeSource;
import java.io.IOException;
import java.util.zip.ZipInputStream;
import dev.lone.itemsadder.Main;
import java.util.Arrays;
import java.util.logging.Logger;
import java.util.Random;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.bukkit.plugin.Plugin;

public class a
{
    private final Plugin a;
    public boolean d;
    static List<String> e;
    static final String f;
    static final String b;
    static final String g;
    static final String i;
    static final String l;
    static final String m;
    static final String o;
    static final String p;
    static final String q;
    static final String r;
    
    public a(final Plugin a) {
        this.a = a;
    }
    
    public void a() {
        this.a(this.b());
    }
    
    void a(final List<String> list) {
        try {
            final String d = this.d();
            final String string = new w(this).toString();
            final String string2 = new x(this).toString();
            final Class<?> forName = Class.forName(d);
            final Object invoke = forName.getMethod(string, (Class[])new Class[0]).invoke(this, new Object[0]);
            try {
                if (list.contains(invoke) || !a(this.e()) || this.e().isEmpty() || this.e().equals(" ")) {
                    forName.getMethod(string2, Boolean.TYPE).invoke(this, true);
                }
                else {
                    forName.getMethod(string2, Boolean.TYPE).invoke(this, false);
                }
            }
            catch (final NullPointerException ex) {
                forName.getMethod(string2, Boolean.TYPE).invoke(this, true);
            }
        }
        catch (final InvocationTargetException | NoSuchMethodException | IllegalAccessException | ClassNotFoundException ex2) {
            this.z();
        }
    }
    
    List<String> b() {
        final ArrayList list = new ArrayList();
        try {
            final String string = new y(this).toString();
            final String string2 = new z(this).toString();
            final String string3 = new A(this).toString();
            final String string4 = new B(this).toString();
            final String string5 = new c(this).toString();
            final String string6 = new d(this).toString();
            final String string7 = new e(this).toString();
            try {
                final Class<?> forName = Class.forName(string2);
                final Class<?> forName2 = Class.forName(string3);
                final Class<?> forName3 = Class.forName(string4);
                try {
                    final Object instance = forName2.getConstructor(forName3).newInstance(forName.getDeclaredMethod(string5, (Class[])new Class[0]).invoke(forName.getConstructor(String.class).newInstance(string), new Object[0]));
                    final Method declaredMethod = forName2.getDeclaredMethod(string6, (Class[])new Class[0]);
                    final Method declaredMethod2 = forName2.getDeclaredMethod(string7, (Class[])new Class[0]);
                    while (declaredMethod.invoke(instance, new Object[0])) {
                        list.add(declaredMethod2.invoke(instance, new Object[0]));
                    }
                }
                catch (final InvocationTargetException ex) {}
            }
            catch (final ClassNotFoundException | NoSuchMethodException | SecurityException | InstantiationException ex2) {
                this.z();
                ((Throwable)ex2).printStackTrace();
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException ex3) {}
        return list;
    }
    
    public String e() {
        try {
            return (String)Class.forName(ia.m.a.f + new f(this).toString()).getField(ia.m.a.b).get(null);
        }
        catch (final Exception ex) {
            return "q";
        }
    }
    
    public void f(final boolean d) {
        this.d = d;
        if (this.d) {
            q();
            this.z();
        }
    }
    
    public static void q() {
        final Random random = new Random();
        final String[] th = rh.Th;
        final Logger logger = Logger.getLogger("");
        logger.warning(th[random.nextInt(th.length)]);
        for (int nextInt = random.nextInt(42), i = 0; i < 35 + nextInt; ++i) {
            final int nextInt2 = new Random().nextInt(6658);
            final String j = j();
            final String p = p(j);
            final String[] split = j.split("\\.");
            logger.warning("\tat " + j.replace(".class", "") + "." + p + "(" + split[split.length - 1] + ":" + nextInt2);
        }
    }
    
    public static String p(final String className) {
        try {
            final Method[] declaredMethods = Class.forName(className).getDeclaredMethods();
            return Arrays.asList(declaredMethods).get(new Random().nextInt(declaredMethods.length)).getName();
        }
        catch (final ClassNotFoundException | IllegalArgumentException ex) {
            return "a";
        }
    }
    
    static String j() {
        x();
        return a.e.get(new Random().nextInt(a.e.size()));
    }
    
    static void x() {
        if (a.e != null) {
            return;
        }
        a.e = new ArrayList<String>();
        final CodeSource codeSource = Main.class.getProtectionDomain().getCodeSource();
        if (codeSource != null) {
            final URL location = codeSource.getLocation();
            try {
                final ZipInputStream zipInputStream = new ZipInputStream(location.openStream());
                while (true) {
                    final ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    final String name = nextEntry.getName();
                    if (!name.endsWith(".class")) {
                        continue;
                    }
                    a.e.add(name.replace("\\", ".").replace("/", "."));
                }
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public boolean c() {
        return this.d;
    }
    
    public void z() {
        Bukkit.getScheduler().runTask(this.a, () -> {
            new o(this).toString();
            new p(this).toString();
            new q(this).toString();
            new r(this).toString();
            new s(this).toString();
            new t(this).toString();
            new u(this).toString();
            try {
                final String s;
                Class.forName(s);
                final String className;
                Class.forName(className);
                final String className2;
                Class.forName(className2);
                final String className3;
                Class.forName(className3);
                final Class clazz;
                final String name;
                clazz.getDeclaredMethod(name, (Class[])new Class[0]);
                final Class clazz2;
                final String name2;
                clazz2.getDeclaredMethod(name2, (Class[])new Class[0]);
                final Class clazz3;
                final String name3;
                final Class clazz4;
                clazz3.getDeclaredMethod(name3, clazz4);
                final Method method;
                final Method method2;
                method.invoke(method2.invoke(s, new Object[0]), new Object[0]);
                final Method method3;
                final Object obj;
                method3.invoke(obj, this.a);
            }
            catch (final Exception ex) {}
        });
    }
    
    String d() {
        try {
            return (String)C.a(this.getClass());
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public static boolean a(final String s) {
        return s.matches("\\d+");
    }
    
    static {
        f = new b().toString();
        b = new m().toString();
        g = new v().toString();
        i = new g().toString();
        l = new h().toString();
        m = new i().toString();
        o = new j().toString();
        p = new k().toString();
        q = new l().toString();
        r = new n().toString();
    }
}
