// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing;

import ru.cwcode.tkach.minedi.processing.event.BeanDestroyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import java.lang.reflect.Parameter;
import revxrsal.asm.MethodCaller;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.processing.processor.BeanSelfEventsProcessor;
import ru.cwcode.tkach.minedi.processing.processor.MethodAnnotationProcessor;
import java.util.HashMap;
import java.util.LinkedList;
import ru.cwcode.tkach.minedi.processing.event.ApplicationEvent;
import java.util.Map;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.event.Event;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;
import java.util.List;

public class EventHandlerImpl implements EventHandler
{
    List<EventProcessor<? extends Event>> processors;
    DiApplication application;
    Map<Class<? extends ApplicationEvent>, List<BoundEventListener>> applicationEventListeners;
    
    public EventHandlerImpl(final DiApplication application) {
        this.processors = new LinkedList<EventProcessor<? extends Event>>();
        this.applicationEventListeners = new HashMap<Class<? extends ApplicationEvent>, List<BoundEventListener>>();
        this.application = application;
        this.processors.add(new MethodAnnotationProcessor(this));
        this.processors.add(new BeanSelfEventsProcessor());
        this.registerApplicationEventListener(this);
    }
    
    @Override
    public void registerProcessor(final EventProcessor<? extends Event> processor) {
        this.processors.add(processor);
    }
    
    @Override
    public void registerApplicationEventListener(final Object bean) {
        for (final Method method : bean.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(EventListener.class)) {
                this.registerApplicationEventListener(bean, method);
            }
        }
    }
    
    @Override
    public void registerApplicationEventListener(final Object bean, final Method method) {
        final Parameter[] parameters = method.getParameters();
        if (parameters.length != 1) {
            return;
        }
        final Class<?> type = parameters[0].getType();
        method.setAccessible(true);
        if (ApplicationEvent.class.isAssignableFrom(type)) {
            this.getEventListeners((Class<? extends ApplicationEvent>)type).add(new BoundEventListener(bean, MethodCaller.wrap(method).bindTo(bean)));
        }
    }
    
    @Override
    public <E extends Event> void handleEvent(final E event) {
        this.application.getLogger().info("Handling event: " + String.valueOf(event));
        if (event instanceof final ApplicationEvent applicationEvent) {
            List.copyOf((Collection<?>)this.applicationEventListeners.getOrDefault(applicationEvent.getClass(), List.of())).forEach(boundMethodCaller -> boundMethodCaller.caller().call(new Object[] { event }));
            return;
        }
        for (final EventProcessor<? extends Event> processor : this.processors) {
            processor.tryProcess(event, this.application);
        }
    }
    
    public List<BoundEventListener> getEventListeners(final Class<? extends ApplicationEvent> type) {
        return this.getApplicationEventListeners().computeIfAbsent(type, __ -> new ArrayList());
    }
    
    @EventListener
    public void onBeanDestroy(final BeanDestroyEvent event) {
        this.applicationEventListeners.values().forEach(boundEventListeners -> boundEventListeners.removeIf(boundEventListener -> boundEventListener.bean().equals(event.getBean())));
    }
    
    public Map<Class<? extends ApplicationEvent>, List<BoundEventListener>> getApplicationEventListeners() {
        return this.applicationEventListeners;
    }
}
