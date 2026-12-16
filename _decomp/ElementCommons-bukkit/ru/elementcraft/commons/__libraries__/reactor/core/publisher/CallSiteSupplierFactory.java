// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import sun.misc.JavaLangAccess;
import sun.misc.SharedSecrets;
import java.util.stream.Stream;
import java.util.function.Supplier;

class CallSiteSupplierFactory implements Supplier<Supplier<String>>
{
    static final Supplier<Supplier<String>> supplier;
    
    @Override
    public Supplier<String> get() {
        return CallSiteSupplierFactory.supplier.get();
    }
    
    static {
        final String[] strategyClasses = { CallSiteSupplierFactory.class.getName() + "$SharedSecretsCallSiteSupplierFactory", CallSiteSupplierFactory.class.getName() + "$ExceptionCallSiteSupplierFactory" };
        supplier = Stream.of(strategyClasses).flatMap(className -> {
            try {
                final Class<?> clazz = Class.forName(className);
                final Supplier function = (Supplier)clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                return (Stream<Supplier<Supplier<String>>>)Stream.of(function);
            }
            catch (final LinkageError e) {
                return Stream.empty();
            }
            catch (final Throwable e2) {
                return Stream.empty();
            }
        }).findFirst().orElseThrow(() -> new IllegalStateException("Valid strategy not found"));
    }
    
    static class SharedSecretsCallSiteSupplierFactory implements Supplier<Supplier<String>>
    {
        @Override
        public Supplier<String> get() {
            return new TracingException();
        }
        
        static {
            SharedSecrets.getJavaLangAccess();
        }
        
        static class TracingException extends Throwable implements Supplier<String>
        {
            static final JavaLangAccess javaLangAccess;
            
            @Override
            public String get() {
                final int stackTraceDepth = TracingException.javaLangAccess.getStackTraceDepth((Throwable)this);
                StackTraceElement previousElement = null;
                for (int i = 4; i < stackTraceDepth; ++i) {
                    final StackTraceElement e = TracingException.javaLangAccess.getStackTraceElement((Throwable)this, i);
                    final String className = e.getClassName();
                    if (Traces.isUserCode(className)) {
                        final StringBuilder sb = new StringBuilder();
                        if (previousElement != null) {
                            sb.append("\t").append(previousElement.toString()).append("\n");
                        }
                        sb.append("\t").append(e.toString()).append("\n");
                        return sb.toString();
                    }
                    if (Traces.full || e.getLineNumber() > 1) {
                        final String classAndMethod = className + "." + e.getMethodName();
                        if (Traces.full || !Traces.shouldSanitize(classAndMethod)) {
                            previousElement = e;
                        }
                    }
                }
                return "";
            }
            
            static {
                javaLangAccess = SharedSecrets.getJavaLangAccess();
            }
        }
    }
    
    static class ExceptionCallSiteSupplierFactory implements Supplier<Supplier<String>>
    {
        @Override
        public Supplier<String> get() {
            return new TracingException();
        }
        
        static class TracingException extends Throwable implements Supplier<String>
        {
            @Override
            public String get() {
                StackTraceElement previousElement = null;
                final StackTraceElement[] stackTrace = this.getStackTrace();
                for (int i = 4; i < stackTrace.length; ++i) {
                    final StackTraceElement e = stackTrace[i];
                    final String className = e.getClassName();
                    if (Traces.isUserCode(className)) {
                        final StringBuilder sb = new StringBuilder();
                        if (previousElement != null) {
                            sb.append("\t").append(previousElement.toString()).append("\n");
                        }
                        sb.append("\t").append(e.toString()).append("\n");
                        return sb.toString();
                    }
                    if (Traces.full || e.getLineNumber() > 1) {
                        final String classAndMethod = className + "." + e.getMethodName();
                        if (Traces.full || !Traces.shouldSanitize(classAndMethod)) {
                            previousElement = e;
                        }
                    }
                }
                return "";
            }
        }
    }
}
