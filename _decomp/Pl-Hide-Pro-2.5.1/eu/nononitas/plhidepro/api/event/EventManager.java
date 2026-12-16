// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.event;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

public class EventManager
{
    private final HashMap<Class<Event>, HashMap<EventPriority, HashMap<Object, Method>>> registeredListener;
    
    public EventManager() {
        this.registeredListener = new HashMap<Class<Event>, HashMap<EventPriority, HashMap<Object, Method>>>();
    }
    
    public void registerListener(final Object key) {
        for (final Method value : key.getClass().getDeclaredMethods()) {
            final Listener listener = value.getAnnotation(Listener.class);
            if (listener != null) {
                if (value.getParameterCount() == 1) {
                    final Class clazz = (Class)value.getGenericParameterTypes()[0];
                    final HashMap<EventPriority, HashMap<Object, Method>> value2 = this.registeredListener.getOrDefault(clazz, new HashMap<EventPriority, HashMap<Object, Method>>());
                    final HashMap<Object, Method> value3 = value2.getOrDefault(listener.priority(), new HashMap<Object, Method>());
                    value3.put(key, value);
                    value2.put(listener.priority(), value3);
                    this.registeredListener.put(clazz, value2);
                }
            }
        }
    }
    
    public void executeEvent(final Event event) {
        final HashMap<EventPriority, HashMap<Object, Method>> hashMap = this.registeredListener.getOrDefault(event.getClass(), new HashMap<EventPriority, HashMap<Object, Method>>());
        ((HashMap<Object, HashMap>)hashMap.getOrDefault(EventPriority.LOWEST, new HashMap<Object, Method>())).forEach((obj, method) -> {
            try {
                method.invoke(obj, event2);
            }
            catch (final IllegalAccessException | InvocationTargetException ex) {
                ((Throwable)ex).printStackTrace();
            }
            return;
        });
        ((HashMap<Object, HashMap>)hashMap.getOrDefault(EventPriority.LOW, new HashMap<Object, Method>())).forEach((obj2, method2) -> {
            try {
                method2.invoke(obj2, event3);
            }
            catch (final IllegalAccessException | InvocationTargetException ex2) {
                ((Throwable)ex2).printStackTrace();
            }
            return;
        });
        ((HashMap<Object, HashMap>)hashMap.getOrDefault(EventPriority.NORMAL, new HashMap<Object, Method>())).forEach((obj3, method3) -> {
            try {
                method3.invoke(obj3, event4);
            }
            catch (final IllegalAccessException | InvocationTargetException ex3) {
                ((Throwable)ex3).printStackTrace();
            }
            return;
        });
        ((HashMap<Object, HashMap>)hashMap.getOrDefault(EventPriority.HIGH, new HashMap<Object, Method>())).forEach((obj4, method4) -> {
            try {
                method4.invoke(obj4, event5);
            }
            catch (final IllegalAccessException | InvocationTargetException ex4) {
                ((Throwable)ex4).printStackTrace();
            }
            return;
        });
        ((HashMap<Object, HashMap>)hashMap.getOrDefault(EventPriority.HIGHEST, new HashMap<Object, Method>())).forEach((obj5, method5) -> {
            try {
                method5.invoke(obj5, event6);
            }
            catch (final IllegalAccessException | InvocationTargetException ex5) {
                ((Throwable)ex5).printStackTrace();
            }
        });
    }
}
