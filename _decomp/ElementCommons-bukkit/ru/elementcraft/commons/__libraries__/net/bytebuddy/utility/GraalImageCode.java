// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import java.util.Iterator;
import java.lang.reflect.Method;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Comparator;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Locale;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;

public enum GraalImageCode
{
    AGENT(true, false), 
    BUILD(true, false), 
    RUNTIME(true, true), 
    UNKNOWN(false, false), 
    NONE(false, false);
    
    @MaybeNull
    private static GraalImageCode current;
    private final boolean defined;
    private final boolean nativeImageExecution;
    private static final boolean ACCESS_CONTROLLER;
    
    @SuppressFBWarnings(value = { "LI_LAZY_INIT_STATIC", "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "This behaviour is intended to avoid early binding in native images.")
    public static GraalImageCode getCurrent() {
        GraalImageCode current = GraalImageCode.current;
        if (current == null) {
            final String value = doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("org.graalvm.nativeimage.imagecode"));
            if (value == null) {
                final String vendor = doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("java.vm.vendor"));
                current = ((vendor != null && vendor.toLowerCase(Locale.US).contains("graalvm")) ? doPrivileged((PrivilegedAction<GraalImageCode>)ImageCodeContextAction.INSTANCE) : GraalImageCode.NONE);
            }
            else if (value.equalsIgnoreCase("agent")) {
                current = GraalImageCode.AGENT;
            }
            else if (value.equalsIgnoreCase("runtime")) {
                current = GraalImageCode.RUNTIME;
            }
            else if (value.equalsIgnoreCase("buildtime")) {
                current = GraalImageCode.BUILD;
            }
            else {
                current = GraalImageCode.UNKNOWN;
            }
            GraalImageCode.current = current;
        }
        return current;
    }
    
    public <T> T[] sorted(final T[] value, final Comparator<? super T> comparator) {
        if (this.defined) {
            Arrays.sort(value, comparator);
        }
        return value;
    }
    
    @MaybeNull
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (GraalImageCode.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    private GraalImageCode(final boolean defined, final boolean nativeImageExecution) {
        this.defined = defined;
        this.nativeImageExecution = nativeImageExecution;
    }
    
    public boolean isDefined() {
        return this.defined;
    }
    
    public boolean isNativeImageExecution() {
        return this.nativeImageExecution;
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
    }
    
    protected enum ImageCodeContextAction implements PrivilegedAction<GraalImageCode>
    {
        INSTANCE;
        
        public GraalImageCode run() {
            try {
                final Method method = Class.forName("java.lang.management.ManagementFactory").getMethod("getRuntimeMXBean", (Class<?>[])new Class[0]);
                final List<String> arguments = (List<String>)method.getReturnType().getMethod("getInputArguments", (Class<?>[])new Class[0]).invoke(method.invoke(null, new Object[0]), new Object[0]);
                for (final String argument : arguments) {
                    if (argument.startsWith("-agentlib:native-image-agent")) {
                        return GraalImageCode.AGENT;
                    }
                }
            }
            catch (final Throwable t) {}
            return GraalImageCode.NONE;
        }
    }
}
