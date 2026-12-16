// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import java.util.stream.Stream;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.concurrent.ConcurrentHashMap;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.SystemSecurityManager;
import java.lang.reflect.Method;
import java.util.Set;
import java.security.PrivilegedAction;

public class HibernateMethodLookupDispatcher
{
    private static final int MIN_STACK_FRAMES = 3;
    private static final int MAX_STACK_FRAMES = 16;
    private static final PrivilegedAction<Class<?>[]> GET_CALLER_STACK_ACTION;
    private static Set<String> authorizedClasses;
    
    public static Method getDeclaredMethod(final Class<?> type, final String name, final Class<?>[] parameters) {
        final PrivilegedAction<Method> getDeclaredMethodAction = new PrivilegedAction<Method>() {
            @Override
            public Method run() {
                try {
                    return type.getDeclaredMethod(name, (Class[])parameters);
                }
                catch (final NoSuchMethodException | SecurityException e) {
                    return null;
                }
            }
        };
        return doPrivilegedAction(getDeclaredMethodAction);
    }
    
    public static Method getMethod(final Class<?> type, final String name, final Class<?>[] parameters) {
        final PrivilegedAction<Method> getMethodAction = new PrivilegedAction<Method>() {
            @Override
            public Method run() {
                try {
                    return type.getMethod(name, (Class[])parameters);
                }
                catch (final NoSuchMethodException | SecurityException e) {
                    return null;
                }
            }
        };
        return doPrivilegedAction(getMethodAction);
    }
    
    private static Method doPrivilegedAction(final PrivilegedAction<Method> privilegedAction) {
        final Class<?> callerClass = getCallerClass();
        if (!HibernateMethodLookupDispatcher.authorizedClasses.contains(callerClass.getName())) {
            throw new SecurityException("Unauthorized call by class " + callerClass);
        }
        return SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(privilegedAction) : privilegedAction.run();
    }
    
    static void registerAuthorizedClass(final String className) {
        HibernateMethodLookupDispatcher.authorizedClasses.add(className);
    }
    
    private static Class<?> getCallerClass() {
        final Class<?>[] stackTrace = SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged((PrivilegedAction<Class[]>)HibernateMethodLookupDispatcher.GET_CALLER_STACK_ACTION) : HibernateMethodLookupDispatcher.GET_CALLER_STACK_ACTION.run();
        if (stackTrace.length <= 3) {
            throw new SecurityException("Unable to determine the caller class");
        }
        boolean hibernateMethodLookupDispatcherDetected = false;
        for (int maxFrames = Math.min(16, stackTrace.length), i = 3; i < maxFrames; ++i) {
            if (stackTrace[i].getName().equals(HibernateMethodLookupDispatcher.class.getName())) {
                hibernateMethodLookupDispatcherDetected = true;
            }
            else if (hibernateMethodLookupDispatcherDetected) {
                return stackTrace[i];
            }
        }
        throw new SecurityException("Unable to determine the caller class");
    }
    
    static {
        HibernateMethodLookupDispatcher.authorizedClasses = (Set<String>)ConcurrentHashMap.newKeySet();
        final PrivilegedAction<PrivilegedAction<Class<?>[]>> initializeGetCallerStackAction = new PrivilegedAction<PrivilegedAction<Class<?>[]>>() {
            @Override
            public PrivilegedAction<Class<?>[]> run() {
                try {
                    return new StackWalkerGetCallerStackAction(StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE));
                }
                catch (final Throwable e) {
                    throw new HibernateException("Unable to initialize the stack walker", e);
                }
            }
        };
        GET_CALLER_STACK_ACTION = (SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(initializeGetCallerStackAction) : initializeGetCallerStackAction.run());
    }
    
    private static class StackWalkerGetCallerStackAction implements PrivilegedAction<Class<?>[]>
    {
        private final StackWalker stackWalker;
        private final Function<Stream<StackWalker.StackFrame>, Class<?>[]> stackFrameExtractFunction;
        private final Function<StackWalker.StackFrame, Class<?>> stackFrameGetDeclaringClassFunction;
        
        StackWalkerGetCallerStackAction(final StackWalker stackWalker) {
            this.stackFrameExtractFunction = new Function<Stream<StackWalker.StackFrame>, Class<?>[]>() {
                @Override
                public Class<?>[] apply(final Stream<StackWalker.StackFrame> stream) {
                    return stream.map((Function<? super StackWalker.StackFrame, ?>)StackWalkerGetCallerStackAction.this.stackFrameGetDeclaringClassFunction).limit(16L).toArray(Class[]::new);
                }
            };
            this.stackFrameGetDeclaringClassFunction = new Function<StackWalker.StackFrame, Class<?>>() {
                @Override
                public Class<?> apply(final StackWalker.StackFrame frame) {
                    try {
                        return frame.getDeclaringClass();
                    }
                    catch (final RuntimeException e) {
                        throw new HibernateException("Unable to get stack frame declaring class", e);
                    }
                }
            };
            this.stackWalker = stackWalker;
        }
        
        @Override
        public Class<?>[] run() {
            try {
                return this.stackWalker.walk((Function<? super Stream<StackWalker.StackFrame>, ? extends Class[]>)this.stackFrameExtractFunction);
            }
            catch (final RuntimeException e) {
                throw new SecurityException("Unable to determine the caller class", e);
            }
        }
    }
}
