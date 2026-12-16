// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation.injector;

import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.shared.MapUtil;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import java.util.function.Supplier;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.AnnotationBind;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.TypeBind;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectorSettings;

class LiteInjectorSettings<SENDER> implements InjectorSettings<SENDER>
{
    private final Map<Class<?>, TypeBind<?>> typeBinds;
    private final Map<Class<?>, Contextual<SENDER, ?>> contextualBinds;
    private final Map<Class<? extends Annotation>, Map<Class<?>, AnnotationBind<?, SENDER, ?>>> annotationBinds;
    
    LiteInjectorSettings() {
        this.typeBinds = new HashMap<Class<?>, TypeBind<?>>();
        this.contextualBinds = new HashMap<Class<?>, Contextual<SENDER, ?>>();
        this.annotationBinds = new HashMap<Class<? extends Annotation>, Map<Class<?>, AnnotationBind<?, SENDER, ?>>>();
    }
    
    @Override
    public <T> LiteInjectorSettings<SENDER> typeBind(final Class<T> type, final Supplier<T> supplier) {
        this.typeBinds.put(type, parameter -> supplier.get());
        return this;
    }
    
    @Override
    public InjectorSettings<SENDER> typeUnsafeBind(final Class<?> type, final TypeBind<?> supplier) {
        this.typeBinds.put(type, supplier);
        return this;
    }
    
    @Override
    public <T> InjectorSettings<SENDER> typeBind(final Class<T> type, final TypeBind<T> typeBind) {
        this.typeBinds.put(type, typeBind);
        return this;
    }
    
    @Override
    public <T, A extends Annotation> InjectorSettings<SENDER> annotationBind(final Class<T> type, final Class<A> on, final AnnotationBind<T, SENDER, A> annotationBind) {
        this.annotationBinds.computeIfAbsent((Class<? extends Annotation>)on, k -> new HashMap()).put((Object)type, (Object)annotationBind);
        return this;
    }
    
    @Override
    public <T> InjectorSettings<SENDER> contextualBind(final Class<T> on, final Contextual<SENDER, T> contextual) {
        this.contextualBinds.put(on, contextual);
        return this;
    }
    
    @Override
    public Injector<SENDER> create() {
        return new CommandInjector<SENDER>(this);
    }
    
    LiteInjectorSettings<SENDER> duplicate() {
        final LiteInjectorSettings<SENDER> settings = new LiteInjectorSettings<SENDER>();
        settings.typeBinds.putAll(this.typeBinds);
        settings.contextualBinds.putAll(this.contextualBinds);
        settings.annotationBinds.putAll(this.annotationBinds);
        return settings;
    }
    
    Option<TypeBind<?>> getTypeBind(final Class<?> type) {
        return MapUtil.findInstanceOf(type, this.typeBinds);
    }
    
    Option<Contextual<SENDER, ?>> getContextualBind(final Class<?> type) {
        return MapUtil.findInstanceOf(type, this.contextualBinds);
    }
    
    Option<AnnotationBind<?, SENDER, ?>> getAnnotationBind(final Class<? extends Annotation> annotation, final Class<?> type) {
        final Map<Class<?>, AnnotationBind<?, SENDER, ?>> binds = this.annotationBinds.get(annotation);
        if (binds == null) {
            return Option.none();
        }
        return (Option<AnnotationBind<?, SENDER, ?>>)Option.of(binds.get(type));
    }
}
