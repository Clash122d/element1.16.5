// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.processor;

import ru.cwcode.tkach.minedi.processing.event.Event;
import ru.cwcode.tkach.minedi.annotation.Bean;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import ru.cwcode.tkach.minedi.processing.event.CustomMethodAnnotationEvent;
import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.EventHandlerImpl;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;

public class MethodAnnotationProcessor extends EventProcessor<BeanConstructedEvent>
{
    private final EventHandlerImpl eventHandler;
    
    public MethodAnnotationProcessor(final EventHandlerImpl eventHandler) {
        super(BeanConstructedEvent.class);
        this.eventHandler = eventHandler;
    }
    
    @Override
    public void process(final BeanConstructedEvent event, final DiApplication application) {
        for (Class<?> clazz = event.getBean().getClass(); clazz != Object.class && clazz != null; clazz = clazz.getSuperclass()) {
            for (final Method method : clazz.getDeclaredMethods()) {
                for (final Annotation annotation : method.getAnnotations()) {
                    if (!annotation.annotationType().getName().startsWith("java.")) {
                        if (annotation.annotationType().equals(EventListener.class)) {
                            this.eventHandler.registerApplicationEventListener(event.getBean(), method);
                        }
                        this.handleBeanAnnotation(application, method, event.getBean());
                        application.getEventHandler().handleEvent(new CustomMethodAnnotationEvent(event.getBean(), method, annotation));
                    }
                }
            }
        }
    }
    
    private void handleBeanAnnotation(final DiApplication application, final Method x, final Object bean) {
        try {
            final Bean beanAnnotation = x.getAnnotation(Bean.class);
            if (beanAnnotation == null) {
                return;
            }
            final String condition = beanAnnotation.condition();
            if (condition == null || application.getConditionParser().parse(condition)) {
                x.setAccessible(true);
                final Object result = x.invoke(bean, new Object[0]);
                if (result != null) {
                    final Class<?> as = (beanAnnotation.as() == Object.class) ? x.getReturnType() : beanAnnotation.as();
                    application.getContainer().registerSingleton(result, as);
                    application.getContainer().populateBeanFields(result);
                }
            }
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
}
