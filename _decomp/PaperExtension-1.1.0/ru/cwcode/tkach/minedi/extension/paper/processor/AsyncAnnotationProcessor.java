// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.processor;

import ru.cwcode.tkach.minedi.processing.event.Event;
import org.jetbrains.annotations.Nullable;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Bukkit;
import net.sf.cglib.proxy.MethodProxy;
import org.jetbrains.annotations.NotNull;
import net.sf.cglib.proxy.NoOp;
import net.sf.cglib.proxy.Callback;
import java.lang.reflect.Constructor;
import net.sf.cglib.proxy.Enhancer;
import ru.cwcode.tkach.minedi.extension.paper.annotation.Sync;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.cwcode.tkach.minedi.extension.paper.annotation.Async;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.util.Set;
import java.lang.annotation.Annotation;
import ru.cwcode.tkach.minedi.annotation.Service;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.event.BeanCreatedEvent;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public class AsyncAnnotationProcessor extends EventProcessor<BeanCreatedEvent>
{
    public AsyncAnnotationProcessor() {
        super(BeanCreatedEvent.class);
    }
    
    @Override
    public void process(final BeanCreatedEvent event, final DiApplication application) {
        if (!event.getBean().getClass().isAnnotationPresent(Service.class)) {
            return;
        }
        final Set<Method> asyncMethods = Arrays.stream(event.getBean().getClass().getDeclaredMethods()).filter(x -> x.isAnnotationPresent(Async.class)).peek(method -> {
            if (!method.getReturnType().equals(Void.TYPE)) {
                throw new IllegalStateException("Method %s annotated @Async but has an return value");
            }
            else {
                return;
            }
        }).collect((Collector<? super Method, ?, Set<Method>>)Collectors.toSet());
        final Set<Method> syncMethods = Arrays.stream(event.getBean().getClass().getDeclaredMethods()).filter(x -> x.isAnnotationPresent(Sync.class)).collect((Collector<? super Method, ?, Set<Method>>)Collectors.toSet());
        if (asyncMethods.isEmpty() && syncMethods.isEmpty()) {
            return;
        }
        final Enhancer enhancer = wrapMethods(event.getBean(), asyncMethods, syncMethods, application);
        final Constructor<?> firstConstructor = event.getBean().getClass().getConstructors()[0];
        if (firstConstructor.getParameterTypes().length == 0) {
            event.setReplacement(enhancer.create());
        }
        else {
            firstConstructor.setAccessible(true);
            final Class<?>[] parameterTypes = firstConstructor.getParameterTypes();
            final Object[] parameters = new Object[parameterTypes.length];
            for (int i = 0; i < parameterTypes.length; ++i) {
                final Class<?> parameterType = parameterTypes[i];
                parameters[i] = application.get(parameterType).orElseThrow();
            }
            event.setReplacement(enhancer.create(parameterTypes, parameters));
        }
    }
    
    @NotNull
    private static Enhancer wrapMethods(final Object object, final Set<Method> asyncMethods, final Set<Method> syncMethods, final DiApplication application) {
        final Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(object.getClass());
        enhancer.setCallbackFilter(method -> {
            if (asyncMethods.contains(method)) {
                return 0;
            }
            else if (syncMethods.contains(method)) {
                return 1;
            }
            else {
                return 2;
            }
        });
        enhancer.setCallbacks(new Callback[] { (o, method, args, methodProxy) -> handleAsyncMethod(application, o, args, methodProxy), (o, method, args, methodProxy) -> handleSyncMethod(application, o, args, methodProxy), NoOp.INSTANCE });
        return enhancer;
    }
    
    @Nullable
    private static Object handleAsyncMethod(final DiApplication application, final Object o, final Object[] args, final MethodProxy methodProxy) throws Throwable {
        if (!Bukkit.isPrimaryThread()) {
            methodProxy.invokeSuper(o, args);
            return null;
        }
        final JavaPlugin javaPlugin = application.get(JavaPlugin.class).orElseThrow();
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)javaPlugin, () -> {
            try {
                methodProxy.invokeSuper(o, args);
            }
            catch (final Throwable e) {
                throw new RuntimeException(e);
            }
            return;
        });
        return null;
    }
    
    @Nullable
    private static Object handleSyncMethod(final DiApplication application, final Object o, final Object[] args, final MethodProxy methodProxy) throws Throwable {
        if (Bukkit.isPrimaryThread()) {
            return methodProxy.invokeSuper(o, args);
        }
        final JavaPlugin javaPlugin = application.get(JavaPlugin.class).orElseThrow();
        return Bukkit.getScheduler().callSyncMethod((Plugin)javaPlugin, () -> {
            try {
                return methodProxy.invokeSuper(o, args);
            }
            catch (final Throwable e) {
                throw new RuntimeException(e);
            }
        });
    }
}
