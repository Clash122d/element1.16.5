// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import javax.tools.FileObject;
import java.security.SecureClassLoader;
import javax.tools.StandardJavaFileManager;
import javax.tools.ForwardingJavaFileManager;
import java.net.URI;
import javax.tools.SimpleJavaFileObject;
import java.lang.reflect.Array;
import javax.tools.ToolProvider;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.StringReader;
import java.io.PrintStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import javax.tools.JavaFileManager;
import java.io.Writer;
import java.util.ArrayList;
import java.nio.charset.Charset;
import java.util.Locale;
import javax.tools.JavaFileObject;
import javax.tools.DiagnosticListener;
import java.io.StringWriter;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Paths;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import javax.script.ScriptException;
import javax.script.ScriptEngineManager;
import javax.script.Compilable;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import javax.script.CompiledScript;
import java.util.Map;
import java.util.HashMap;
import javax.tools.JavaCompiler;

public class SourceCompiler
{
    static final JavaCompiler JAVA_COMPILER;
    private static final Class<?> JAVAC_SUN;
    private static final String COMPILE_DIR;
    final HashMap<String, String> sources;
    final HashMap<String, Class<?>> compiled;
    final Map<String, CompiledScript> compiledScripts;
    boolean useJavaSystemCompiler;
    
    public SourceCompiler() {
        this.sources = new HashMap<String, String>();
        this.compiled = new HashMap<String, Class<?>>();
        this.compiledScripts = new HashMap<String, CompiledScript>();
        this.useJavaSystemCompiler = SysProperties.JAVA_SYSTEM_COMPILER;
    }
    
    public void setSource(final String key, final String value) {
        this.sources.put(key, value);
        this.compiled.clear();
    }
    
    public void setJavaSystemCompiler(final boolean useJavaSystemCompiler) {
        this.useJavaSystemCompiler = useJavaSystemCompiler;
    }
    
    public Class<?> getClass(final String s) throws ClassNotFoundException {
        final Class clazz = this.compiled.get(s);
        if (clazz != null) {
            return clazz;
        }
        final String s2 = this.sources.get(s);
        if (isGroovySource(s2)) {
            final Class<?> class1 = GroovyCompiler.parseClass(s2, s);
            this.compiled.put(s, class1);
            return class1;
        }
        return new ClassLoader(this.getClass().getClassLoader()) {
            public Class<?> findClass(final String key) throws ClassNotFoundException {
                Class<?> value = SourceCompiler.this.compiled.get(key);
                if (value == null) {
                    final String s = SourceCompiler.this.sources.get(key);
                    String substring = null;
                    final int lastIndex = key.lastIndexOf(46);
                    String substring2;
                    if (lastIndex >= 0) {
                        substring = key.substring(0, lastIndex);
                        substring2 = key.substring(lastIndex + 1);
                    }
                    else {
                        substring2 = key;
                    }
                    final String completeSourceCode = SourceCompiler.getCompleteSourceCode(substring, substring2, s);
                    if (SourceCompiler.JAVA_COMPILER != null && SourceCompiler.this.useJavaSystemCompiler) {
                        value = SourceCompiler.this.javaxToolsJavac(substring, substring2, completeSourceCode);
                    }
                    else {
                        final byte[] javacCompile = SourceCompiler.this.javacCompile(substring, substring2, completeSourceCode);
                        if (javacCompile == null) {
                            value = this.findSystemClass(key);
                        }
                        else {
                            value = this.defineClass(key, javacCompile, 0, javacCompile.length);
                        }
                    }
                    SourceCompiler.this.compiled.put(key, value);
                }
                return value;
            }
        }.loadClass(s);
    }
    
    private static boolean isGroovySource(final String s) {
        return s.startsWith("//groovy") || s.startsWith("@groovy");
    }
    
    private static boolean isJavascriptSource(final String s) {
        return s.startsWith("//javascript");
    }
    
    private static boolean isRubySource(final String s) {
        return s.startsWith("#ruby");
    }
    
    public static boolean isJavaxScriptSource(final String s) {
        return isJavascriptSource(s) || isRubySource(s);
    }
    
    public CompiledScript getCompiledScript(final String key) throws ScriptException {
        CompiledScript compile = this.compiledScripts.get(key);
        if (compile == null) {
            final String str = this.sources.get(key);
            String shortName;
            if (isJavascriptSource(str)) {
                shortName = "javascript";
            }
            else {
                if (!isRubySource(str)) {
                    throw new IllegalStateException("Unknown language for " + str);
                }
                shortName = "ruby";
            }
            compile = ((Compilable)new ScriptEngineManager().getEngineByName(shortName)).compile(str);
            this.compiledScripts.put(key, compile);
        }
        return compile;
    }
    
    public Method getMethod(final String s) throws ClassNotFoundException {
        for (final Method method : this.getClass(s).getDeclaredMethods()) {
            final int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers) && !method.getName().startsWith("_") && !method.getName().equals("main")) {
                return method;
            }
        }
        return null;
    }
    
    byte[] javacCompile(final String s, final String s2, final String s3) {
        Path dir = Paths.get(SourceCompiler.COMPILE_DIR, new String[0]);
        if (s != null) {
            dir = dir.resolve(s.replace('.', '/'));
            try {
                Files.createDirectories(dir, (FileAttribute<?>[])new FileAttribute[0]);
            }
            catch (final Exception ex) {
                throw DbException.convert(ex);
            }
        }
        final Path resolve = dir.resolve(s2 + ".java");
        final Path resolve2 = dir.resolve(s2 + ".class");
        try {
            Files.write(resolve, s3.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            Files.deleteIfExists(resolve2);
            if (SourceCompiler.JAVAC_SUN != null) {
                javacSun(resolve);
            }
            else {
                javacProcess(resolve);
            }
            return Files.readAllBytes(resolve2);
        }
        catch (final Exception ex2) {
            throw DbException.convert(ex2);
        }
        finally {
            try {
                Files.deleteIfExists(resolve);
            }
            catch (final IOException ex3) {}
            try {
                Files.deleteIfExists(resolve2);
            }
            catch (final IOException ex4) {}
        }
    }
    
    static String getCompleteSourceCode(final String str, final String str2, String substring) {
        if (substring.startsWith("package ")) {
            return substring;
        }
        final StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("package ").append(str).append(";\n");
        }
        final int index = substring.indexOf("@CODE");
        String substring2 = "import java.util.*;\nimport java.math.*;\nimport java.sql.*;\n";
        if (index >= 0) {
            substring2 = substring.substring(0, index);
            substring = substring.substring("@CODE".length() + index);
        }
        sb.append(substring2);
        sb.append("public class ").append(str2).append(" {\n    public static ").append(substring).append("\n}\n");
        return sb.toString();
    }
    
    Class<?> javaxToolsJavac(final String str, final String str2, final String s) {
        final String string = str + "." + str2;
        final StringWriter stringWriter = new StringWriter();
        try (final ClassFileManager classFileManager = new ClassFileManager(SourceCompiler.JAVA_COMPILER.getStandardFileManager(null, null, null))) {
            final ArrayList list = new ArrayList();
            list.add(new StringJavaFileObject(string, s));
            final boolean booleanValue;
            synchronized (SourceCompiler.JAVA_COMPILER) {
                booleanValue = SourceCompiler.JAVA_COMPILER.getTask(stringWriter, classFileManager, null, null, null, list).call();
            }
            handleSyntaxError(stringWriter.toString(), booleanValue ? 0 : 1);
            return classFileManager.getClassLoader(null).loadClass(string);
        }
        catch (final ClassNotFoundException | IOException ex) {
            throw DbException.convert((Throwable)ex);
        }
    }
    
    private static void javacProcess(final Path path) {
        exec("javac", "-sourcepath", SourceCompiler.COMPILE_DIR, "-d", SourceCompiler.COMPILE_DIR, "-encoding", "UTF-8", path.toAbsolutePath().toString());
    }
    
    private static int exec(final String... command) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            final ProcessBuilder processBuilder = new ProcessBuilder(new String[0]);
            processBuilder.environment().remove("JAVA_TOOL_OPTIONS");
            processBuilder.command(command);
            final Process start = processBuilder.start();
            copyInThread(start.getInputStream(), byteArrayOutputStream);
            copyInThread(start.getErrorStream(), byteArrayOutputStream);
            start.waitFor();
            handleSyntaxError(Utils10.byteArrayOutputStreamToString(byteArrayOutputStream, StandardCharsets.UTF_8), start.exitValue());
            return start.exitValue();
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
    }
    
    private static void copyInThread(final InputStream inputStream, final OutputStream outputStream) {
        new Task() {
            @Override
            public void call() throws IOException {
                IOUtils.copy(inputStream, outputStream);
            }
        }.execute();
    }
    
    private static synchronized void javacSun(final Path path) {
        final PrintStream err = System.err;
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            System.setErr(new PrintStream(out, false, "UTF-8"));
            handleSyntaxError(Utils10.byteArrayOutputStreamToString(out, StandardCharsets.UTF_8), (int)SourceCompiler.JAVAC_SUN.getMethod("compile", String[].class).invoke(SourceCompiler.JAVAC_SUN.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]), new String[] { "-sourcepath", SourceCompiler.COMPILE_DIR, "-d", SourceCompiler.COMPILE_DIR, "-encoding", "UTF-8", path.toAbsolutePath().toString() }));
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
        finally {
            System.setErr(err);
        }
    }
    
    private static void handleSyntaxError(String replaceAll, final int n) {
        if (0 == n) {
            return;
        }
        boolean b = false;
        final BufferedReader bufferedReader = new BufferedReader(new StringReader(replaceAll));
        try {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.endsWith("warning")) {
                    if (line.endsWith("warnings")) {
                        continue;
                    }
                    if (line.startsWith("Note:")) {
                        continue;
                    }
                    if (line.startsWith("warning:")) {
                        continue;
                    }
                    b = true;
                    break;
                }
            }
        }
        catch (final IOException ex) {}
        if (b) {
            replaceAll = StringUtils.replaceAll(replaceAll, SourceCompiler.COMPILE_DIR, "");
            throw DbException.get(42000, replaceAll);
        }
    }
    
    static {
        COMPILE_DIR = Utils.getProperty("java.io.tmpdir", ".");
        JavaCompiler systemJavaCompiler;
        try {
            systemJavaCompiler = ToolProvider.getSystemJavaCompiler();
        }
        catch (final Exception ex) {
            systemJavaCompiler = null;
        }
        JAVA_COMPILER = systemJavaCompiler;
        Class<?> forName;
        try {
            forName = Class.forName("com.sun.tools.javac.Main");
        }
        catch (final Exception ex2) {
            forName = null;
        }
        JAVAC_SUN = forName;
    }
    
    private static final class GroovyCompiler
    {
        private static final Object LOADER;
        private static final Throwable INIT_FAIL_EXCEPTION;
        
        public static Class<?> parseClass(final String s, final String str) {
            if (GroovyCompiler.LOADER == null) {
                throw new RuntimeException("Compile fail: no Groovy jar in the classpath", GroovyCompiler.INIT_FAIL_EXCEPTION);
            }
            try {
                final Object instance = Utils.newInstance("groovy.lang.GroovyCodeSource", s, str + ".groovy", "UTF-8");
                Utils.callMethod(instance, "setCachable", false);
                return (Class)Utils.callMethod(GroovyCompiler.LOADER, "parseClass", instance);
            }
            catch (final Exception cause) {
                throw new RuntimeException(cause);
            }
        }
        
        static {
            Object instance = null;
            Throwable init_FAIL_EXCEPTION = null;
            try {
                final Class<?> forName = Class.forName("org.codehaus.groovy.control.customizers.ImportCustomizer");
                final Object instance2 = Utils.newInstance("org.codehaus.groovy.control.customizers.ImportCustomizer", new Object[0]);
                Utils.callMethod(instance2, "addImports", new String[] { "java.sql.Connection", "java.sql.Types", "java.sql.ResultSet", "groovy.sql.Sql", "ru.elementcraft.commons.__libraries__.h2.tools.SimpleResultSet" });
                final Object instance3 = Array.newInstance(forName, 1);
                Array.set(instance3, 0, instance2);
                final Object instance4 = Utils.newInstance("org.codehaus.groovy.control.CompilerConfiguration", new Object[0]);
                Utils.callMethod(instance4, "addCompilationCustomizers", instance3);
                instance = Utils.newInstance("groovy.lang.GroovyClassLoader", GroovyCompiler.class.getClassLoader(), instance4);
            }
            catch (final Exception ex) {
                init_FAIL_EXCEPTION = ex;
            }
            LOADER = instance;
            INIT_FAIL_EXCEPTION = init_FAIL_EXCEPTION;
        }
    }
    
    static class StringJavaFileObject extends SimpleJavaFileObject
    {
        private final String sourceCode;
        
        public StringJavaFileObject(final String s, final String sourceCode) {
            super(URI.create("string:///" + s.replace('.', '/') + JavaFileObject.Kind.SOURCE.extension), JavaFileObject.Kind.SOURCE);
            this.sourceCode = sourceCode;
        }
        
        @Override
        public CharSequence getCharContent(final boolean b) {
            return this.sourceCode;
        }
    }
    
    static class JavaClassObject extends SimpleJavaFileObject
    {
        private final ByteArrayOutputStream out;
        
        public JavaClassObject(final String s, final JavaFileObject.Kind kind) {
            super(URI.create("string:///" + s.replace('.', '/') + kind.extension), kind);
            this.out = new ByteArrayOutputStream();
        }
        
        public byte[] getBytes() {
            return this.out.toByteArray();
        }
        
        @Override
        public OutputStream openOutputStream() throws IOException {
            return this.out;
        }
    }
    
    static class ClassFileManager extends ForwardingJavaFileManager<StandardJavaFileManager>
    {
        Map<String, JavaClassObject> classObjectsByName;
        private SecureClassLoader classLoader;
        
        public ClassFileManager(final StandardJavaFileManager fileManager) {
            super(fileManager);
            this.classObjectsByName = new HashMap<String, JavaClassObject>();
            this.classLoader = new SecureClassLoader() {
                @Override
                protected Class<?> findClass(final String name) throws ClassNotFoundException {
                    final byte[] bytes = ClassFileManager.this.classObjectsByName.get(name).getBytes();
                    return super.defineClass(name, bytes, 0, bytes.length);
                }
            };
        }
        
        @Override
        public ClassLoader getClassLoader(final JavaFileManager.Location location) {
            return this.classLoader;
        }
        
        @Override
        public JavaFileObject getJavaFileForOutput(final JavaFileManager.Location location, final String s, final JavaFileObject.Kind kind, final FileObject fileObject) throws IOException {
            final JavaClassObject javaClassObject = new JavaClassObject(s, kind);
            this.classObjectsByName.put(s, javaClassObject);
            return javaClassObject;
        }
    }
}
