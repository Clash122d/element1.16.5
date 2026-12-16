// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.processor;

import ru.cwcode.tkach.minedi.processing.event.Event;
import java.lang.reflect.Parameter;
import java.lang.reflect.InvocationTargetException;
import java.lang.annotation.Annotation;
import ru.cwcode.tkach.minedi.annotation.EventListener;
import java.lang.reflect.Method;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.event.BeanEvent;

public class BeanSelfEventsProcessor extends EventProcessor<BeanEvent>
{
    public BeanSelfEventsProcessor() {
        super(BeanEvent.class);
    }
    
    @Override
    public void process(final BeanEvent event, final DiApplication application) {
        final Object bean = event.getBean();
        for (final Method x : bean.getClass().getDeclaredMethods()) {
            this.registerEventListener(event, x, bean);
        }
    }
    
    private void registerEventListener(final BeanEvent event, final Method x, final Object bean) {
        if (x.isAnnotationPresent(EventListener.class)) {
            final Parameter[] parameters = x.getParameters();
            if (parameters.length != 1) {
                return;
            }
            if (!event.getClass().equals(parameters[0].getType())) {
                return;
            }
            try {
                x.setAccessible(true);
                x.invoke(bean, event);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
