// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.platform.binding;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.InvocationTargetException;
import org.enginehub.piston.exception.StopExecutionException;
import java.lang.annotation.Annotation;
import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ConversionResult;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.converter.ArgumentConverter;
import java.util.Optional;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.function.Function;
import com.fastasyncworldedit.core.util.StringMan;
import org.enginehub.piston.inject.Key;
import java.lang.reflect.Method;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.inject.InjectedValueStore;
import com.sk89q.worldedit.WorldEdit;
import org.apache.logging.log4j.Logger;

public class Bindings
{
    private static final Logger LOGGER;
    private final WorldEdit worldEdit;
    
    public Bindings(final WorldEdit worldEdit) {
        this.worldEdit = worldEdit;
    }
    
    public WorldEdit getWorldEdit() {
        return this.worldEdit;
    }
    
    public void register(final InjectedValueStore store, final CommandManager manager) {
        for (final Method method : this.getClass().getDeclaredMethods()) {
            this.register(method, store, manager);
        }
    }
    
    private boolean register(final Method method, final InjectedValueStore store, final CommandManager manager) {
        final Binding binding = method.getAnnotation(Binding.class);
        if (binding == null) {
            return false;
        }
        final Annotation[] annotations = method.getAnnotations();
        final Class<?> ret = method.getReturnType();
        Key key;
        if (annotations.length == 1) {
            key = Key.of(ret);
        }
        else {
            if (annotations.length != 2) {
                Bindings.LOGGER.error("Cannot annotate: {} with {}", (Object)method, (Object)StringMan.getString(annotations));
                return false;
            }
            final Annotation annotation = (annotations[0] == binding) ? annotations[1] : annotations[0];
            key = Key.of(ret, annotation);
        }
        final Class<?>[] params = method.getParameterTypes();
        final Annotation[][] paramAnns = method.getParameterAnnotations();
        final Function<InjectedValueAccess, Object>[] argsFunc = new Function[params.length];
        boolean provide = true;
        for (int i = 0; i < params.length; ++i) {
            final Class<?> param = params[i];
            if (param != String.class) {
                final Annotation[] paramAnn = paramAnns[i];
                Key paramKey;
                if (paramAnn.length == 1) {
                    paramKey = Key.of(param, paramAnn[0]);
                }
                else {
                    if (paramAnn.length != 0) {
                        throw new UnsupportedOperationException("Only one annotation is permitted for " + method);
                    }
                    paramKey = Key.of(param);
                }
                argsFunc[i] = (Function<InjectedValueAccess, Object>)(v -> v.injectedValue((Key<Object>)paramKey));
            }
            else {
                if (!provide) {
                    throw new UnsupportedOperationException("Only one argument is allowed");
                }
                provide = false;
            }
        }
        if (provide) {
            store.injectValue(key, access -> Optional.of(this.invoke(null, argsFunc, access, method)));
        }
        else {
            manager.registerConverter(key, (ArgumentConverter<Object>)new ArgumentConverter<Object>() {
                @Override
                public Component describeAcceptableArguments() {
                    return TextComponent.of(binding.value());
                }
                
                @Override
                public ConversionResult<Object> convert(final String s, final InjectedValueAccess access) {
                    try {
                        final Object o = Bindings.this.invoke(s, argsFunc, access, method);
                        if (o == null) {
                            return FailedConversion.from(new NullPointerException());
                        }
                        return SuccessfulConversion.fromSingle(o);
                    }
                    catch (final Throwable t) {
                        return FailedConversion.from(t);
                    }
                }
            });
        }
        return true;
    }
    
    private Object invoke(final String arg, final Function<InjectedValueAccess, Object>[] argsFunc, final InjectedValueAccess access, final Method method) {
        try {
            final Object[] args = new Object[argsFunc.length];
            for (int i = 0; i < argsFunc.length; ++i) {
                final Function<InjectedValueAccess, Object> func = argsFunc[i];
                if (func != null) {
                    final Optional optional = func.apply(access);
                    args[i] = optional.get();
                }
                else {
                    args[i] = arg;
                }
            }
            return method.invoke(this, args);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            if (!(e.getCause() instanceof StopExecutionException)) {
                throw new RuntimeException(e);
            }
            return null;
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
