// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.classloader;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import clib.net.byteflux.libby.Library;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import java.net.URL;
import java.util.Objects;
import clib.net.byteflux.libby.LibraryManager;
import java.lang.invoke.MethodHandle;
import java.net.URLClassLoader;
import sun.misc.Unsafe;

public class URLClassLoaderHelper
{
    private static final Unsafe theUnsafe;
    private final URLClassLoader classLoader;
    private MethodHandle addURLMethodHandle;
    
    public URLClassLoaderHelper(final URLClassLoader classLoader, final LibraryManager libraryManager) {
        this.addURLMethodHandle = null;
        Objects.requireNonNull(libraryManager, "libraryManager");
        this.classLoader = Objects.requireNonNull(classLoader, "classLoader");
        try {
            final Method addURLMethod = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
            try {
                openUrlClassLoaderModule();
            }
            catch (final Exception ex) {}
            Label_0154: {
                try {
                    addURLMethod.setAccessible(true);
                }
                catch (final Exception exception) {
                    if (exception.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
                        if (URLClassLoaderHelper.theUnsafe != null) {
                            try {
                                this.addURLMethodHandle = this.getPrivilegedMethodHandle(addURLMethod).bindTo(classLoader);
                                return;
                            }
                            catch (final Exception ignored) {
                                this.addURLMethodHandle = null;
                            }
                        }
                        try {
                            this.addOpensWithAgent(libraryManager);
                            addURLMethod.setAccessible(true);
                            break Label_0154;
                        }
                        catch (final Exception e) {
                            System.err.println("Cannot access URLClassLoader#addURL(URL), if you are using Java 9+ try to add the following option to your java command: --add-opens java.base/java.net=ALL-UNNAMED");
                            throw new RuntimeException("Cannot access URLClassLoader#addURL(URL)", e);
                        }
                    }
                    throw new RuntimeException("Cannot set accessible URLClassLoader#addURL(URL)", exception);
                }
            }
            this.addURLMethodHandle = MethodHandles.lookup().unreflect(addURLMethod).bindTo(classLoader);
        }
        catch (final NoSuchMethodException | IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    public void addToClasspath(final URL url) {
        try {
            this.addURLMethodHandle.invokeWithArguments(Objects.requireNonNull(url, "url"));
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    public void addToClasspath(final Path path) {
        try {
            this.addToClasspath(Objects.requireNonNull(path, "path").toUri().toURL());
        }
        catch (final MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    private static void openUrlClassLoaderModule() throws Exception {
        final Class<?> moduleClass = Class.forName("java.lang.Module");
        final Method getModuleMethod = Class.class.getMethod("getModule", (Class<?>[])new Class[0]);
        final Method addOpensMethod = moduleClass.getMethod("addOpens", String.class, moduleClass);
        final Object urlClassLoaderModule = getModuleMethod.invoke(URLClassLoader.class, new Object[0]);
        final Object thisModule = getModuleMethod.invoke(URLClassLoaderHelper.class, new Object[0]);
        addOpensMethod.invoke(urlClassLoaderModule, URLClassLoader.class.getPackage().getName(), thisModule);
    }
    
    private MethodHandle getPrivilegedMethodHandle(final Method method) throws Exception {
        for (final Field trustedLookup : MethodHandles.Lookup.class.getDeclaredFields()) {
            if (trustedLookup.getType() == MethodHandles.Lookup.class && Modifier.isStatic(trustedLookup.getModifiers())) {
                if (!trustedLookup.isSynthetic()) {
                    try {
                        final MethodHandles.Lookup lookup = (MethodHandles.Lookup)URLClassLoaderHelper.theUnsafe.getObject(URLClassLoaderHelper.theUnsafe.staticFieldBase(trustedLookup), URLClassLoaderHelper.theUnsafe.staticFieldOffset(trustedLookup));
                        return lookup.unreflect(method);
                    }
                    catch (final Exception ex) {}
                }
            }
        }
        throw new RuntimeException("Cannot get privileged method handle.");
    }
    
    private void addOpensWithAgent(final LibraryManager libraryManager) throws Exception {
        final IsolatedClassLoader isolatedClassLoader = new IsolatedClassLoader(new URL[0]);
        try {
            isolatedClassLoader.addPath(libraryManager.downloadLibrary(Library.builder().groupId("net.bytebuddy").artifactId("byte-buddy-agent").version("1.12.1").checksum("mcCtBT9cljUEniB5ESpPDYZMfVxEs1JRPllOiWTP+bM=").repository("https://repo1.maven.org/maven2/").build()));
            final Class<?> byteBuddyAgent = isolatedClassLoader.loadClass("net.bytebuddy.agent.ByteBuddyAgent");
            final Object instrumentation = byteBuddyAgent.getDeclaredMethod("install", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            final Class<?> instrumentationClass = Class.forName("java.lang.instrument.Instrumentation");
            final Method redefineModule = instrumentationClass.getDeclaredMethod("redefineModule", Class.forName("java.lang.Module"), Set.class, Map.class, Map.class, Set.class, Map.class);
            final Method getModule = Class.class.getDeclaredMethod("getModule", (Class<?>[])new Class[0]);
            final Map<String, Set<?>> toOpen = (Map<String, Set<?>>)Collections.singletonMap("java.net", Collections.singleton(getModule.invoke(this.getClass(), new Object[0])));
            redefineModule.invoke(instrumentation, getModule.invoke(URLClassLoader.class, new Object[0]), Collections.emptySet(), Collections.emptyMap(), toOpen, Collections.emptySet(), Collections.emptyMap());
        }
        finally {
            try {
                isolatedClassLoader.close();
            }
            catch (final Exception ex) {}
        }
    }
    
    static {
        Unsafe unsafe = null;
        for (final Field f : Unsafe.class.getDeclaredFields()) {
            try {
                if (f.getType() == Unsafe.class && Modifier.isStatic(f.getModifiers())) {
                    f.setAccessible(true);
                    unsafe = (Unsafe)f.get(null);
                }
            }
            catch (final Exception ex) {}
        }
        theUnsafe = unsafe;
    }
}
