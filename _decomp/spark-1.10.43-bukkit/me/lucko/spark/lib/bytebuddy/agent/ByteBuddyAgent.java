// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.bytebuddy.agent;

import java.lang.management.ManagementFactory;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.jar.JarInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.net.MalformedURLException;
import java.net.URLClassLoader;
import java.security.PrivilegedAction;
import java.security.AccessController;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.io.InputStream;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.io.OutputStream;
import java.util.jar.JarOutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.lang.instrument.Instrumentation;

public class ByteBuddyAgent
{
    public static final String LATENT_RESOLVE = "me.lucko.spark.lib.bytebuddy.agent.latent";
    private static final String AGENT_CLASS_PROPERTY = "Agent-Class";
    private static final String CAN_REDEFINE_CLASSES_PROPERTY = "Can-Redefine-Classes";
    private static final String CAN_RETRANSFORM_CLASSES_PROPERTY = "Can-Retransform-Classes";
    private static final String CAN_SET_NATIVE_METHOD_PREFIX = "Can-Set-Native-Method-Prefix";
    private static final String MANIFEST_VERSION_VALUE = "1.0";
    private static final int BUFFER_SIZE = 1024;
    private static final int START_INDEX = 0;
    private static final int END_OF_FILE = -1;
    private static final int SUCCESSFUL_ATTACH = 0;
    private static final Object STATIC_MEMBER;
    private static final ClassLoader BOOTSTRAP_CLASS_LOADER;
    private static final String WITHOUT_ARGUMENT;
    private static final String ATTACHER_FILE_NAME = "byteBuddyAttacher";
    private static final String CLASS_FILE_EXTENSION = ".class";
    private static final String JAR_FILE_EXTENSION = ".jar";
    private static final String CLASS_PATH_ARGUMENT = "-cp";
    private static final String JAVA_HOME = "java.home";
    private static final String OS_NAME = "os.name";
    private static final String INSTRUMENTATION_METHOD = "getInstrumentation";
    private static final String FILE_PROTOCOL = "file";
    private static final Instrumentation UNAVAILABLE;
    private static final File CANNOT_SELF_RESOLVE;
    private static final AttachmentTypeEvaluator ATTACHMENT_TYPE_EVALUATOR;
    
    private ByteBuddyAgent() {
        throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
    }
    
    public static Instrumentation getInstrumentation() {
        final Instrumentation instrumentation = doGetInstrumentation();
        if (instrumentation == null) {
            throw new IllegalStateException("The Byte Buddy agent is not initialized");
        }
        return instrumentation;
    }
    
    public static void attach(final File agentJar, final String processId) {
        attach(agentJar, processId, ByteBuddyAgent.WITHOUT_ARGUMENT);
    }
    
    public static void attach(final File agentJar, final String processId, final String argument) {
        attach(agentJar, processId, argument, AttachmentProvider.DEFAULT);
    }
    
    public static void attach(final File agentJar, final String processId, final AttachmentProvider attachmentProvider) {
        attach(agentJar, processId, ByteBuddyAgent.WITHOUT_ARGUMENT, attachmentProvider);
    }
    
    public static void attach(final File agentJar, final String processId, final String argument, final AttachmentProvider attachmentProvider) {
        install(attachmentProvider, processId, argument, new AgentProvider.ForExistingAgent(agentJar), false);
    }
    
    public static void attach(final File agentJar, final ProcessProvider processProvider) {
        attach(agentJar, processProvider, ByteBuddyAgent.WITHOUT_ARGUMENT);
    }
    
    public static void attach(final File agentJar, final ProcessProvider processProvider, final String argument) {
        attach(agentJar, processProvider, argument, AttachmentProvider.DEFAULT);
    }
    
    public static void attach(final File agentJar, final ProcessProvider processProvider, final AttachmentProvider attachmentProvider) {
        attach(agentJar, processProvider, ByteBuddyAgent.WITHOUT_ARGUMENT, attachmentProvider);
    }
    
    public static void attach(final File agentJar, final ProcessProvider processProvider, final String argument, final AttachmentProvider attachmentProvider) {
        install(attachmentProvider, processProvider.resolve(), argument, new AgentProvider.ForExistingAgent(agentJar), false);
    }
    
    public static void attachNative(final File agentLibrary, final String processId) {
        attachNative(agentLibrary, processId, ByteBuddyAgent.WITHOUT_ARGUMENT);
    }
    
    public static void attachNative(final File agentLibrary, final String processId, final String argument) {
        attachNative(agentLibrary, processId, argument, AttachmentProvider.DEFAULT);
    }
    
    public static void attachNative(final File agentLibrary, final String processId, final AttachmentProvider attachmentProvider) {
        attachNative(agentLibrary, processId, ByteBuddyAgent.WITHOUT_ARGUMENT, attachmentProvider);
    }
    
    public static void attachNative(final File agentLibrary, final String processId, final String argument, final AttachmentProvider attachmentProvider) {
        install(attachmentProvider, processId, argument, new AgentProvider.ForExistingAgent(agentLibrary), true);
    }
    
    public static void attachNative(final File agentLibrary, final ProcessProvider processProvider) {
        attachNative(agentLibrary, processProvider, ByteBuddyAgent.WITHOUT_ARGUMENT);
    }
    
    public static void attachNative(final File agentLibrary, final ProcessProvider processProvider, final String argument) {
        attachNative(agentLibrary, processProvider, argument, AttachmentProvider.DEFAULT);
    }
    
    public static void attachNative(final File agentLibrary, final ProcessProvider processProvider, final AttachmentProvider attachmentProvider) {
        attachNative(agentLibrary, processProvider, ByteBuddyAgent.WITHOUT_ARGUMENT, attachmentProvider);
    }
    
    public static void attachNative(final File agentLibrary, final ProcessProvider processProvider, final String argument, final AttachmentProvider attachmentProvider) {
        install(attachmentProvider, processProvider.resolve(), argument, new AgentProvider.ForExistingAgent(agentLibrary), true);
    }
    
    public static Instrumentation install() {
        return install(AttachmentProvider.DEFAULT);
    }
    
    public static Instrumentation install(final AttachmentProvider attachmentProvider) {
        return install(attachmentProvider, ProcessProvider.ForCurrentVm.INSTANCE);
    }
    
    public static Instrumentation install(final ProcessProvider processProvider) {
        return install(AttachmentProvider.DEFAULT, processProvider);
    }
    
    public static synchronized Instrumentation install(final AttachmentProvider attachmentProvider, final ProcessProvider processProvider) {
        final Instrumentation instrumentation = doGetInstrumentation();
        if (instrumentation != null) {
            return instrumentation;
        }
        install(attachmentProvider, processProvider.resolve(), ByteBuddyAgent.WITHOUT_ARGUMENT, AgentProvider.ForByteBuddyAgent.INSTANCE, false);
        return doGetInstrumentation();
    }
    
    private static void install(final AttachmentProvider attachmentProvider, final String processId, final String argument, final AgentProvider agentProvider, final boolean isNative) {
        final AttachmentProvider.Accessor attachmentAccessor = attachmentProvider.attempt();
        if (!attachmentAccessor.isAvailable()) {
            throw new IllegalStateException("No compatible attachment provider is available");
        }
        try {
            if (attachmentAccessor.isExternalAttachmentRequired() && ByteBuddyAgent.ATTACHMENT_TYPE_EVALUATOR.requiresExternalAttachment(processId)) {
                installExternal(attachmentAccessor.getExternalAttachment(), processId, agentProvider.resolve(), isNative, argument);
            }
            else {
                Attacher.install(attachmentAccessor.getVirtualMachineType(), processId, agentProvider.resolve().getAbsolutePath(), isNative, argument);
            }
        }
        catch (final RuntimeException exception) {
            throw exception;
        }
        catch (final Exception exception2) {
            throw new IllegalStateException("Error during attachment using: " + attachmentProvider, exception2);
        }
    }
    
    private static void installExternal(final AttachmentProvider.Accessor.ExternalAttachment externalAttachment, final String processId, final File agent, final boolean isNative, final String argument) throws Exception {
        final File selfResolvedJar = trySelfResolve();
        File attachmentJar = null;
        try {
            if (selfResolvedJar == null) {
                final InputStream inputStream = Attacher.class.getResourceAsStream('/' + Attacher.class.getName().replace('.', '/') + ".class");
                if (inputStream == null) {
                    throw new IllegalStateException("Cannot locate class file for Byte Buddy installation process");
                }
                try {
                    attachmentJar = File.createTempFile("byteBuddyAttacher", ".jar");
                    final JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(attachmentJar));
                    try {
                        jarOutputStream.putNextEntry(new JarEntry(Attacher.class.getName().replace('.', '/') + ".class"));
                        final byte[] buffer = new byte[1024];
                        int index;
                        while ((index = inputStream.read(buffer)) != -1) {
                            jarOutputStream.write(buffer, 0, index);
                        }
                        jarOutputStream.closeEntry();
                    }
                    finally {
                        jarOutputStream.close();
                    }
                }
                finally {
                    inputStream.close();
                }
            }
            final StringBuilder classPath = new StringBuilder().append(quote(((selfResolvedJar == null) ? attachmentJar : selfResolvedJar).getCanonicalPath()));
            for (final File jar : externalAttachment.getClassPath()) {
                classPath.append(File.pathSeparatorChar).append(quote(jar.getCanonicalPath()));
            }
            if (new ProcessBuilder(new String[] { System.getProperty("java.home") + File.separatorChar + "bin" + File.separatorChar + (System.getProperty("os.name", "").toLowerCase(Locale.US).contains("windows") ? "java.exe" : "java"), "-cp", classPath.toString(), Attacher.class.getName(), externalAttachment.getVirtualMachineType(), processId, quote(agent.getAbsolutePath()), Boolean.toString(isNative), (argument == null) ? "" : ("=" + argument) }).start().waitFor() != 0) {
                throw new IllegalStateException("Could not self-attach to current VM using external process");
            }
        }
        finally {
            if (attachmentJar != null && !attachmentJar.delete()) {
                attachmentJar.deleteOnExit();
            }
        }
    }
    
    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback")
    private static File trySelfResolve() {
        try {
            if (Boolean.getBoolean("me.lucko.spark.lib.bytebuddy.agent.latent")) {
                return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            }
            final ProtectionDomain protectionDomain = Attacher.class.getProtectionDomain();
            if (protectionDomain == null) {
                return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            }
            final CodeSource codeSource = protectionDomain.getCodeSource();
            if (codeSource == null) {
                return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            }
            final URL location = codeSource.getLocation();
            if (!location.getProtocol().equals("file")) {
                return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
            }
            try {
                return new File(location.toURI());
            }
            catch (final URISyntaxException ignored) {
                return new File(location.getPath());
            }
        }
        catch (final Exception ignored2) {
            return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
        }
    }
    
    private static String quote(final String value) {
        return value.contains(" ") ? ('\"' + value + '\"') : value;
    }
    
    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Legal outcome where reflection communicates errors by throwing an exception")
    private static Instrumentation doGetInstrumentation() {
        try {
            return (Instrumentation)ClassLoader.getSystemClassLoader().loadClass(Installer.class.getName()).getMethod("getInstrumentation", (Class<?>[])new Class[0]).invoke(ByteBuddyAgent.STATIC_MEMBER, new Object[0]);
        }
        catch (final Exception ignored) {
            return ByteBuddyAgent.UNAVAILABLE;
        }
    }
    
    static {
        STATIC_MEMBER = null;
        BOOTSTRAP_CLASS_LOADER = null;
        WITHOUT_ARGUMENT = null;
        UNAVAILABLE = null;
        CANNOT_SELF_RESOLVE = null;
        ATTACHMENT_TYPE_EVALUATOR = AccessController.doPrivileged((PrivilegedAction<AttachmentTypeEvaluator>)AttachmentTypeEvaluator.InstallationAction.INSTANCE);
    }
    
    @SuppressFBWarnings(value = { "IC_SUPERCLASS_USES_SUBCLASS_DURING_INITIALIZATION" }, justification = "Safe initialization is implied")
    public interface AttachmentProvider
    {
        public static final AttachmentProvider DEFAULT = new Compound(new AttachmentProvider[] { ForModularizedVm.INSTANCE, ForJ9Vm.INSTANCE, ForStandardToolsJarVm.JVM_ROOT, ForStandardToolsJarVm.JDK_ROOT, ForStandardToolsJarVm.MACINTOSH, ForUserDefinedToolsJar.INSTANCE, ForEmulatedAttachment.INSTANCE });
        
        Accessor attempt();
        
        public enum ForModularizedVm implements AttachmentProvider
        {
            INSTANCE;
            
            public Accessor attempt() {
                return Accessor.Simple.of(ClassLoader.getSystemClassLoader(), new File[0]);
            }
        }
        
        public enum ForJ9Vm implements AttachmentProvider
        {
            INSTANCE;
            
            public Accessor attempt() {
                return Accessor.Simple.ofJ9();
            }
        }
        
        public enum ForStandardToolsJarVm implements AttachmentProvider
        {
            JVM_ROOT("../lib/tools.jar"), 
            JDK_ROOT("lib/tools.jar"), 
            MACINTOSH("../Classes/classes.jar");
            
            private static final String JAVA_HOME_PROPERTY = "java.home";
            private final String toolsJarPath;
            
            private ForStandardToolsJarVm(final String toolsJarPath) {
                this.toolsJarPath = toolsJarPath;
            }
            
            @SuppressFBWarnings(value = { "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Privilege is explicit user responsibility")
            public Accessor attempt() {
                final File toolsJar = new File(System.getProperty("java.home"), this.toolsJarPath);
                try {
                    return (toolsJar.isFile() && toolsJar.canRead()) ? Accessor.Simple.of(new URLClassLoader(new URL[] { toolsJar.toURI().toURL() }, ByteBuddyAgent.BOOTSTRAP_CLASS_LOADER), toolsJar) : Accessor.Unavailable.INSTANCE;
                }
                catch (final MalformedURLException exception) {
                    throw new IllegalStateException("Could not represent " + toolsJar + " as URL");
                }
            }
        }
        
        public enum ForUserDefinedToolsJar implements AttachmentProvider
        {
            INSTANCE;
            
            public static final String PROPERTY = "me.lucko.spark.lib.bytebuddy.agent.toolsjar";
            
            @SuppressFBWarnings(value = { "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Privilege is explicit user responsibility")
            public Accessor attempt() {
                final String location = System.getProperty("me.lucko.spark.lib.bytebuddy.agent.toolsjar");
                if (location == null) {
                    return Accessor.Unavailable.INSTANCE;
                }
                final File toolsJar = new File(location);
                try {
                    return Accessor.Simple.of(new URLClassLoader(new URL[] { toolsJar.toURI().toURL() }, ByteBuddyAgent.BOOTSTRAP_CLASS_LOADER), toolsJar);
                }
                catch (final MalformedURLException exception) {
                    throw new IllegalStateException("Could not represent " + toolsJar + " as URL");
                }
            }
        }
        
        public enum ForEmulatedAttachment implements AttachmentProvider
        {
            INSTANCE;
            
            public Accessor attempt() {
                try {
                    return new Accessor.Simple.WithDirectAttachment(AccessController.doPrivileged((PrivilegedAction<Class<?>>)VirtualMachine.Resolver.INSTANCE));
                }
                catch (final Throwable ignored) {
                    return Accessor.Unavailable.INSTANCE;
                }
            }
        }
        
        public static class Compound implements AttachmentProvider
        {
            private final List<AttachmentProvider> attachmentProviders;
            
            public Compound(final AttachmentProvider... attachmentProvider) {
                this(Arrays.asList(attachmentProvider));
            }
            
            public Compound(final List<? extends AttachmentProvider> attachmentProviders) {
                this.attachmentProviders = new ArrayList<AttachmentProvider>();
                for (final AttachmentProvider attachmentProvider : attachmentProviders) {
                    if (attachmentProvider instanceof Compound) {
                        this.attachmentProviders.addAll(((Compound)attachmentProvider).attachmentProviders);
                    }
                    else {
                        this.attachmentProviders.add(attachmentProvider);
                    }
                }
            }
            
            public Accessor attempt() {
                for (final AttachmentProvider attachmentProvider : this.attachmentProviders) {
                    final Accessor accessor = attachmentProvider.attempt();
                    if (accessor.isAvailable()) {
                        return accessor;
                    }
                }
                return Accessor.Unavailable.INSTANCE;
            }
        }
        
        public interface Accessor
        {
            public static final String VIRTUAL_MACHINE_TYPE_NAME = "com.sun.tools.attach.VirtualMachine";
            public static final String VIRTUAL_MACHINE_TYPE_NAME_J9 = "com.ibm.tools.attach.VirtualMachine";
            
            boolean isAvailable();
            
            boolean isExternalAttachmentRequired();
            
            Class<?> getVirtualMachineType();
            
            ExternalAttachment getExternalAttachment();
            
            public enum Unavailable implements Accessor
            {
                INSTANCE;
                
                public boolean isAvailable() {
                    return false;
                }
                
                public boolean isExternalAttachmentRequired() {
                    throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
                }
                
                public Class<?> getVirtualMachineType() {
                    throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
                }
                
                public ExternalAttachment getExternalAttachment() {
                    throw new IllegalStateException("Cannot read the virtual machine type for an unavailable accessor");
                }
            }
            
            public static class ExternalAttachment
            {
                private final String virtualMachineType;
                private final List<File> classPath;
                
                public ExternalAttachment(final String virtualMachineType, final List<File> classPath) {
                    this.virtualMachineType = virtualMachineType;
                    this.classPath = classPath;
                }
                
                public String getVirtualMachineType() {
                    return this.virtualMachineType;
                }
                
                public List<File> getClassPath() {
                    return this.classPath;
                }
            }
            
            public abstract static class Simple implements Accessor
            {
                protected final Class<?> virtualMachineType;
                
                protected Simple(final Class<?> virtualMachineType) {
                    this.virtualMachineType = virtualMachineType;
                }
                
                public static Accessor of(final ClassLoader classLoader, final File... classPath) {
                    try {
                        return new WithExternalAttachment(classLoader.loadClass("com.sun.tools.attach.VirtualMachine"), Arrays.asList(classPath));
                    }
                    catch (final ClassNotFoundException ignored) {
                        return Unavailable.INSTANCE;
                    }
                }
                
                public static Accessor ofJ9() {
                    try {
                        return new WithExternalAttachment(ClassLoader.getSystemClassLoader().loadClass("com.ibm.tools.attach.VirtualMachine"), Collections.emptyList());
                    }
                    catch (final ClassNotFoundException ignored) {
                        return Unavailable.INSTANCE;
                    }
                }
                
                public boolean isAvailable() {
                    return true;
                }
                
                public Class<?> getVirtualMachineType() {
                    return this.virtualMachineType;
                }
                
                protected static class WithExternalAttachment extends Simple
                {
                    private final List<File> classPath;
                    
                    public WithExternalAttachment(final Class<?> virtualMachineType, final List<File> classPath) {
                        super(virtualMachineType);
                        this.classPath = classPath;
                    }
                    
                    public boolean isExternalAttachmentRequired() {
                        return true;
                    }
                    
                    public ExternalAttachment getExternalAttachment() {
                        return new ExternalAttachment(this.virtualMachineType.getName(), this.classPath);
                    }
                }
                
                protected static class WithDirectAttachment extends Simple
                {
                    public WithDirectAttachment(final Class<?> virtualMachineType) {
                        super(virtualMachineType);
                    }
                    
                    public boolean isExternalAttachmentRequired() {
                        return false;
                    }
                    
                    public ExternalAttachment getExternalAttachment() {
                        throw new IllegalStateException("Cannot apply external attachment");
                    }
                }
            }
        }
    }
    
    protected interface AttachmentTypeEvaluator
    {
        boolean requiresExternalAttachment(final String p0);
        
        public enum InstallationAction implements PrivilegedAction<AttachmentTypeEvaluator>
        {
            INSTANCE;
            
            private static final String JDK_ALLOW_SELF_ATTACH = "jdk.attach.allowAttachSelf";
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback")
            public AttachmentTypeEvaluator run() {
                try {
                    if (Boolean.getBoolean("jdk.attach.allowAttachSelf")) {
                        return Disabled.INSTANCE;
                    }
                    return new ForJava9CapableVm(Class.forName("java.lang.ProcessHandle").getMethod("current", (Class<?>[])new Class[0]), Class.forName("java.lang.ProcessHandle").getMethod("pid", (Class<?>[])new Class[0]));
                }
                catch (final Exception ignored) {
                    return Disabled.INSTANCE;
                }
            }
        }
        
        public enum Disabled implements AttachmentTypeEvaluator
        {
            INSTANCE;
            
            public boolean requiresExternalAttachment(final String processId) {
                return false;
            }
        }
        
        public static class ForJava9CapableVm implements AttachmentTypeEvaluator
        {
            private final Method current;
            private final Method pid;
            
            protected ForJava9CapableVm(final Method current, final Method pid) {
                this.current = current;
                this.pid = pid;
            }
            
            public boolean requiresExternalAttachment(final String processId) {
                try {
                    return this.pid.invoke(this.current.invoke(ByteBuddyAgent.STATIC_MEMBER, new Object[0]), new Object[0]).toString().equals(processId);
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException("Cannot access Java 9 process API", exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException("Error when accessing Java 9 process API", exception2.getCause());
                }
            }
        }
    }
    
    protected interface AgentProvider
    {
        File resolve() throws IOException;
        
        public enum ForByteBuddyAgent implements AgentProvider
        {
            INSTANCE;
            
            private static final String AGENT_FILE_NAME = "byteBuddyAgent";
            
            private static File trySelfResolve() throws IOException {
                final ProtectionDomain protectionDomain = Installer.class.getProtectionDomain();
                if (Boolean.getBoolean("me.lucko.spark.lib.bytebuddy.agent.latent")) {
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                if (protectionDomain == null) {
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                final CodeSource codeSource = protectionDomain.getCodeSource();
                if (codeSource == null) {
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                final URL location = codeSource.getLocation();
                if (!location.getProtocol().equals("file")) {
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                File agentJar;
                try {
                    agentJar = new File(location.toURI());
                }
                catch (final URISyntaxException ignored) {
                    agentJar = new File(location.getPath());
                }
                if (!agentJar.isFile() || !agentJar.canRead()) {
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                final JarInputStream jarInputStream = new JarInputStream(new FileInputStream(agentJar));
                try {
                    final Manifest manifest = jarInputStream.getManifest();
                    if (manifest == null) {
                        return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                    }
                    final Attributes attributes = manifest.getMainAttributes();
                    if (attributes == null) {
                        return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                    }
                    if (Installer.class.getName().equals(attributes.getValue("Agent-Class")) && Boolean.parseBoolean(attributes.getValue("Can-Redefine-Classes")) && Boolean.parseBoolean(attributes.getValue("Can-Retransform-Classes")) && Boolean.parseBoolean(attributes.getValue("Can-Set-Native-Method-Prefix"))) {
                        return agentJar;
                    }
                    return ByteBuddyAgent.CANNOT_SELF_RESOLVE;
                }
                finally {
                    jarInputStream.close();
                }
            }
            
            private static File createJarFile() throws IOException {
                final InputStream inputStream = Installer.class.getResourceAsStream('/' + Installer.class.getName().replace('.', '/') + ".class");
                if (inputStream == null) {
                    throw new IllegalStateException("Cannot locate class file for Byte Buddy installer");
                }
                try {
                    final File agentJar = File.createTempFile("byteBuddyAgent", ".jar");
                    agentJar.deleteOnExit();
                    final Manifest manifest = new Manifest();
                    manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
                    manifest.getMainAttributes().put(new Attributes.Name("Agent-Class"), Installer.class.getName());
                    manifest.getMainAttributes().put(new Attributes.Name("Can-Redefine-Classes"), Boolean.TRUE.toString());
                    manifest.getMainAttributes().put(new Attributes.Name("Can-Retransform-Classes"), Boolean.TRUE.toString());
                    manifest.getMainAttributes().put(new Attributes.Name("Can-Set-Native-Method-Prefix"), Boolean.TRUE.toString());
                    final JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(agentJar), manifest);
                    try {
                        jarOutputStream.putNextEntry(new JarEntry(Installer.class.getName().replace('.', '/') + ".class"));
                        final byte[] buffer = new byte[1024];
                        int index;
                        while ((index = inputStream.read(buffer)) != -1) {
                            jarOutputStream.write(buffer, 0, index);
                        }
                        jarOutputStream.closeEntry();
                    }
                    finally {
                        jarOutputStream.close();
                    }
                    return agentJar;
                }
                finally {
                    inputStream.close();
                }
            }
            
            public File resolve() throws IOException {
                try {
                    final File agentJar = trySelfResolve();
                    return (agentJar == null) ? createJarFile() : agentJar;
                }
                catch (final Exception ignored) {
                    return createJarFile();
                }
            }
        }
        
        public static class ForExistingAgent implements AgentProvider
        {
            private File agent;
            
            protected ForExistingAgent(final File agent) {
                this.agent = agent;
            }
            
            public File resolve() {
                return this.agent;
            }
        }
    }
    
    public interface ProcessProvider
    {
        String resolve();
        
        public enum ForCurrentVm implements ProcessProvider
        {
            INSTANCE;
            
            private final ProcessProvider dispatcher;
            
            private ForCurrentVm() {
                this.dispatcher = ForJava9CapableVm.make();
            }
            
            public String resolve() {
                return this.dispatcher.resolve();
            }
            
            protected enum ForLegacyVm implements ProcessProvider
            {
                INSTANCE;
                
                public String resolve() {
                    final String runtimeName = ManagementFactory.getRuntimeMXBean().getName();
                    final int processIdIndex = runtimeName.indexOf(64);
                    if (processIdIndex == -1) {
                        throw new IllegalStateException("Cannot extract process id from runtime management bean");
                    }
                    return runtimeName.substring(0, processIdIndex);
                }
            }
            
            protected static class ForJava9CapableVm implements ProcessProvider
            {
                private final Method current;
                private final Method pid;
                
                protected ForJava9CapableVm(final Method current, final Method pid) {
                    this.current = current;
                    this.pid = pid;
                }
                
                @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback")
                public static ProcessProvider make() {
                    try {
                        return new ForJava9CapableVm(Class.forName("java.lang.ProcessHandle").getMethod("current", (Class<?>[])new Class[0]), Class.forName("java.lang.ProcessHandle").getMethod("pid", (Class<?>[])new Class[0]));
                    }
                    catch (final Exception ignored) {
                        return ForLegacyVm.INSTANCE;
                    }
                }
                
                public String resolve() {
                    try {
                        return this.pid.invoke(this.current.invoke(ByteBuddyAgent.STATIC_MEMBER, new Object[0]), new Object[0]).toString();
                    }
                    catch (final IllegalAccessException exception) {
                        throw new IllegalStateException("Cannot access Java 9 process API", exception);
                    }
                    catch (final InvocationTargetException exception2) {
                        throw new IllegalStateException("Error when accessing Java 9 process API", exception2.getCause());
                    }
                }
            }
        }
    }
}
