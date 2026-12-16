// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public final class SecurityHandlerFactory
{
    public static final SecurityHandlerFactory INSTANCE;
    private final Map<String, Class<? extends SecurityHandler>> nameToHandler;
    private final Map<Class<? extends ProtectionPolicy>, Class<? extends SecurityHandler>> policyToHandler;
    
    private SecurityHandlerFactory() {
        this.nameToHandler = new HashMap<String, Class<? extends SecurityHandler>>();
        this.policyToHandler = new HashMap<Class<? extends ProtectionPolicy>, Class<? extends SecurityHandler>>();
        this.registerHandler("Standard", StandardSecurityHandler.class, StandardProtectionPolicy.class);
        this.registerHandler("Adobe.PubSec", PublicKeySecurityHandler.class, PublicKeyProtectionPolicy.class);
    }
    
    public void registerHandler(final String name, final Class<? extends SecurityHandler> securityHandler, final Class<? extends ProtectionPolicy> protectionPolicy) {
        if (this.nameToHandler.containsKey(name)) {
            throw new IllegalStateException("The security handler name is already registered");
        }
        this.nameToHandler.put(name, securityHandler);
        this.policyToHandler.put(protectionPolicy, securityHandler);
    }
    
    public SecurityHandler newSecurityHandlerForPolicy(final ProtectionPolicy policy) {
        final Class<? extends SecurityHandler> handlerClass = this.policyToHandler.get(policy.getClass());
        if (handlerClass == null) {
            return null;
        }
        final Class<?>[] argsClasses = { policy.getClass() };
        final Object[] args = { policy };
        return this.newSecurityHandler(handlerClass, argsClasses, args);
    }
    
    public SecurityHandler newSecurityHandlerForFilter(final String name) {
        final Class<? extends SecurityHandler> handlerClass = this.nameToHandler.get(name);
        if (handlerClass == null) {
            return null;
        }
        final Class<?>[] argsClasses = new Class[0];
        final Object[] args = new Object[0];
        return this.newSecurityHandler(handlerClass, argsClasses, args);
    }
    
    private SecurityHandler newSecurityHandler(final Class<? extends SecurityHandler> handlerClass, final Class<?>[] argsClasses, final Object[] args) {
        try {
            final Constructor<? extends SecurityHandler> ctor = handlerClass.getDeclaredConstructor(argsClasses);
            return (SecurityHandler)ctor.newInstance(args);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        catch (final IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
        catch (final InstantiationException e3) {
            throw new RuntimeException(e3);
        }
        catch (final InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }
    
    static {
        INSTANCE = new SecurityHandlerFactory();
    }
}
