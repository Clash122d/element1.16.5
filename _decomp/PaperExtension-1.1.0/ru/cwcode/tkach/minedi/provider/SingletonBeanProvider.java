// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.provider;

import org.jetbrains.annotations.Nullable;
import ru.cwcode.tkach.minedi.data.BeanData;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import ru.cwcode.tkach.minedi.DiContainer;

public class SingletonBeanProvider implements BeanProvider
{
    private final DiContainer diContainer;
    Map<Class<?>, Object> singletons;
    
    public SingletonBeanProvider(final DiContainer diContainer) {
        this.singletons = new HashMap<Class<?>, Object>();
        this.diContainer = diContainer;
    }
    
    @Override
    public Set<Class<?>> getBeanClasses() {
        return this.singletons.keySet();
    }
    
    @Override
    public String scope() {
        return "singleton";
    }
    
    @Nullable
    @Override
    public Object provide(final BeanData beanData) {
        final Object value = this.singletons.get(beanData.getClazz());
        if (value == null) {
            final Object instance = this.diContainer.create(beanData.getClazz());
            this.singletons.put(beanData.getClazz(), instance);
            return instance;
        }
        return value;
    }
    
    public void set(final Class<?> clazz, final Object object) {
        this.singletons.put(clazz, object);
    }
    
    public <T> boolean isLazy(final Class<T> clazz) {
        final Object inst = this.singletons.get(clazz);
        return inst != null && inst.equals(DiContainer.getLazyObject());
    }
}
