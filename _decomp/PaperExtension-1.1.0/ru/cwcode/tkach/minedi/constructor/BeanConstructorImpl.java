// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.constructor;

import java.lang.reflect.Constructor;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import ru.cwcode.tkach.minedi.processing.event.BeanCreatedEvent;
import ru.cwcode.tkach.minedi.utils.CollectionUtils;
import ru.cwcode.tkach.minedi.data.BeanDependency;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.data.BeanData;

public class BeanConstructorImpl implements BeanConstructor
{
    @Override
    public <T> T construct(final Class<T> clazz, final BeanData data, final DiApplication application) {
        final List<?> dependencies = data.getDependencies().stream().filter(BeanDependency::isStartupRequired).map(x -> application.getContainer().createOrGet(x.getClazz())).toList();
        final Constructor<?> constructor = clazz.getDeclaredConstructors()[0];
        constructor.setAccessible(true);
        final Class<?>[] parameterTypes = constructor.getParameterTypes();
        final Object[] parameters = new Object[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; ++i) {
            final Class<?> parameterType = parameterTypes[i];
            parameters[i] = CollectionUtils.findObjectWithType(dependencies, parameterType).orElseThrow(() -> {
                new RuntimeException("No dependency found for '%s' while constructing bean '%s'".formatted(parameterType, clazz.getName()));
                return;
            });
        }
        try {
            final T bean = (T)constructor.newInstance(parameters);
            final BeanCreatedEvent event = new BeanCreatedEvent(bean);
            application.getEventHandler().handleEvent(event);
            return (T)event.getBean();
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
