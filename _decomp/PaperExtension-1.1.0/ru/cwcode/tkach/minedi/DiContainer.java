// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi;

import ru.cwcode.tkach.minedi.annotation.Lazy;
import java.util.Iterator;
import java.util.ArrayList;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;
import ru.cwcode.tkach.minedi.processing.event.ComponentPreRegisteredEvent;
import ru.cwcode.tkach.minedi.annotation.Component;
import java.util.Comparator;
import java.lang.annotation.Annotation;
import ru.cwcode.tkach.minedi.annotation.Required;
import ru.cwcode.tkach.minedi.utils.ReflectionUtils;
import ru.cwcode.tkach.minedi.processing.event.BeanDestroyEvent;
import org.jetbrains.annotations.Nullable;
import ru.cwcode.tkach.minedi.exception.CircularDependencyException;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import java.util.Optional;
import ru.cwcode.tkach.minedi.provider.SingletonBeanProvider;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.lang.reflect.Field;
import java.util.List;
import ru.cwcode.tkach.minedi.provider.BeanProvider;
import ru.cwcode.tkach.minedi.data.BeanData;
import java.util.Map;
import java.util.Set;
import ru.cwcode.tkach.minedi.scanner.ClassScanner;
import java.util.LinkedHashSet;

public class DiContainer
{
    private static final Object LAZY_OBJECT;
    final ThreadLocal<LinkedHashSet<Class<?>>> creatingStack;
    final DiApplication application;
    ClassScanner scanner;
    Set<Class<?>> classes;
    Map<Class<?>, BeanData> beans;
    Map<String, BeanProvider> beanProviders;
    Map<Class<?>, List<Field>> staticFields;
    
    public DiContainer(final ClassScanner scanner, final DiApplication application) {
        this.creatingStack = ThreadLocal.withInitial((Supplier<? extends LinkedHashSet<Class<?>>>)LinkedHashSet::new);
        this.beans = new ConcurrentHashMap<Class<?>, BeanData>();
        this.beanProviders = new ConcurrentHashMap<String, BeanProvider>();
        this.staticFields = new ConcurrentHashMap<Class<?>, List<Field>>();
        this.scanner = scanner;
        this.application = application;
        this.registerProvider(new SingletonBeanProvider(this));
        this.registerSingleton(this, this.getClass());
        this.registerSingleton(application, application.getClass());
    }
    
    public static Object getLazyObject() {
        return DiContainer.LAZY_OBJECT;
    }
    
    public void registerProvider(final BeanProvider beanProvider) {
        this.beanProviders.put(beanProvider.scope(), beanProvider);
    }
    
    public <T> Optional<T> get(final Class<T> type) {
        final BeanData beanData = this.beans.get(type);
        if (beanData == null) {
            return Optional.empty();
        }
        final BeanProvider beanProvider = this.beanProviders.get(beanData.getScope());
        if (beanProvider == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(type.cast(beanProvider.provide(beanData)));
    }
    
    public boolean isBean(final Class<?> clazz) {
        return this.beans.containsKey(clazz);
    }
    
    public void registerSingleton(final Object bean, final Class<?> as) {
        if (!this.beans.containsKey(as)) {
            final BeanData beanData = new BeanData(as, this);
            this.beans.put(as, beanData);
            beanData.searchForDependencies();
        }
        this.singletonBeanProvider().set(as, bean);
        this.injectBeanInStaticFields(as);
        this.application.getEventHandler().handleEvent(new BeanConstructedEvent(bean));
    }
    
    public <T> T create(final Class<T> clazz) {
        final boolean added = this.creatingStack.get().add((Object)clazz);
        if (!added) {
            throw new CircularDependencyException((Class<T>)clazz, this.creatingStack.get());
        }
        final T created = (T)this.create0((Class<Object>)clazz);
        this.creatingStack.get().remove(clazz);
        return created;
    }
    
    public <T> T recreate(final Class<T> clazz, @Nullable Object bean) {
        final BeanData beanData = this.beans.get(clazz);
        final BeanProvider beanProvider = this.getBeanProvider(beanData.getScope());
        if (beanProvider.getBeanClasses().contains(clazz)) {
            this.application.getEventHandler().handleEvent(new BeanDestroyEvent(beanProvider.provide(beanData)));
        }
        if (bean == null) {
            bean = this.create(clazz);
        }
        else {
            this.populateBeanFields(bean);
            this.application.getEventHandler().handleEvent(new BeanConstructedEvent(bean));
        }
        final Object finalBean = bean;
        beanData.getBeanFields().forEach((field, origin) -> {
            try {
                field.setAccessible(true);
                field.set(origin, finalBean);
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
            }
            return;
        });
        if (beanProvider instanceof final SingletonBeanProvider sbp) {
            sbp.set(clazz, bean);
        }
        this.injectBeanInStaticFields(clazz);
        return (T)bean;
    }
    
    public <T> T createOrGet(final Class<T> clazz) {
        final BeanData beanData = this.beans.get(clazz);
        return clazz.cast(this.beanProviders.get(beanData.getScope()).provide(beanData));
    }
    
    public BeanData getData(final Class<?> clazz) {
        return this.beans.get(clazz);
    }
    
    public BeanProvider getBeanProvider(final String scope) {
        return this.beanProviders.get(scope);
    }
    
    public void populateExternalObject(final Object instance) {
        ReflectionUtils.getFields(instance.getClass()).stream().filter(x -> this.isBean(x.getType())).forEach(field -> {
            try {
                field.setAccessible(true);
                final Object fieldValue = field.get(instance);
                if (fieldValue == null) {
                    field.set(instance, this.createOrGet(field.getType()));
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        });
    }
    
    public void populateBeanFields(final Object instance) {
        ReflectionUtils.getFields(instance.getClass()).stream().filter(x -> this.isBean(x.getType())).sorted(Comparator.comparingInt(x -> !x.isAnnotationPresent(Required.class))).forEach(field -> {
            final BeanData beanData = this.beans.get(instance.getClass());
            if (beanData != null && beanData.getScope().equals("singleton") && this.isBeanPopulated(instance)) {
                this.singletonBeanProvider().set(instance.getClass(), instance);
            }
            try {
                field.setAccessible(true);
                final Object fieldValue = field.get(instance);
                if (fieldValue == null) {
                    field.set(instance, this.createOrGet(field.getType()));
                }
                this.beans.get(field.getType()).getBeanFields().put(field, instance);
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }
    
    public void registerComponent(final Class<?> clazz) {
        this.registerBean(clazz, false);
    }
    
    public void registerBean(final Class<?> clazz, final boolean ignoreComponentRequiredAnnotation) {
        if (this.validateBean(clazz)) {
            final BeanData value = new BeanData(clazz, this);
            if (ignoreComponentRequiredAnnotation || !value.isAnnotationPresent(Component.class)) {
                this.application.getLogger().info("Class " + clazz.getSimpleName() + " ignored");
                return;
            }
            this.application.getEventHandler().handleEvent(new ComponentPreRegisteredEvent(clazz));
            this.beans.put(clazz, value);
        }
    }
    
    public boolean validateBean(final Class<?> clazz) {
        return clazz.getDeclaredConstructors().length == 1;
    }
    
    protected void registerBeans() {
        this.application.getLogger().info("Registering components");
        this.classes.forEach(this::registerComponent);
        this.application.getLogger().info("Searching beans dependencies");
        this.beans.values().forEach(BeanData::searchForDependencies);
        this.beans.forEach((clazz, data) -> this.injectBeanInStaticFields(clazz));
        this.constructSingletons();
    }
    
    protected void scanClasses() {
        this.application.getLogger().info("Scanning classes...");
        this.classes = this.scanner.scan();
        this.application.getLogger().info("Founded " + this.classes.size() + " classes");
        this.scanForStaticFields();
    }
    
    private SingletonBeanProvider singletonBeanProvider() {
        return this.beanProviders.get("singleton");
    }
    
    private void scanForStaticFields() {
        this.application.getLogger().info("Scanning for static fields");
        for (final Class<?> clazz : this.classes) {
            for (final Field declaredField : clazz.getDeclaredFields()) {
                if (Modifier.isStatic(declaredField.getModifiers())) {
                    this.staticFields.computeIfAbsent(declaredField.getType(), e -> new ArrayList()).add(declaredField);
                }
            }
        }
    }
    
    private void injectBeanInStaticFields(final Class<?> clazz) {
        this.application.getLogger().info("Injecting " + String.valueOf(clazz) + " in static fields");
        for (final Field field : this.staticFields.getOrDefault(clazz, List.of())) {
            try {
                field.setAccessible(true);
                if (Modifier.isFinal(field.getModifiers())) {
                    continue;
                }
                field.set(null, this.get(clazz).orElseThrow());
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    private void constructSingletons() {
        this.application.getLogger().info("Constructing singletons");
        final SingletonBeanProvider singletonBeanProvider = (SingletonBeanProvider)this.getBeanProvider("singleton");
        this.beans.forEach((clazz, data) -> {
            if (!data.getScope().equals("singleton")) {
                return;
            }
            else {
                if (!data.isAnnotationPresent(Lazy.class)) {
                    this.createOrGet((Class<Object>)clazz);
                }
                return;
            }
        });
        singletonBeanProvider.getBeanClasses().forEach(this::populateBeanFields);
    }
    
    private <T> T create0(final Class<T> clazz) {
        final BeanData data = this.beans.get(clazz);
        final T instance = this.application.getBeanConstructors().construct(clazz, data);
        if (data.getScope().equals("singleton")) {
            ((SingletonBeanProvider)this.getBeanProvider("singleton")).set(clazz, instance);
        }
        this.populateBeanFields(instance);
        this.application.getEventHandler().handleEvent(new BeanConstructedEvent(instance));
        return instance;
    }
    
    private boolean isBeanPopulated(final Object object) {
        return ReflectionUtils.getFields(object.getClass()).stream().filter(x -> this.isBean(x.getType()) && x.isAnnotationPresent(Required.class)).allMatch(field -> {
            try {
                field.setAccessible(true);
                return field.get(object) != null;
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }
    
    public DiApplication getApplication() {
        return this.application;
    }
    
    static {
        LAZY_OBJECT = new Object();
    }
}
