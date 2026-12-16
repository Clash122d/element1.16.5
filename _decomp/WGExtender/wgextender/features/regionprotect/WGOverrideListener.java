// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.lang.reflect.Method;
import org.bukkit.plugin.Plugin;
import wgextender.WGExtender;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.event.HandlerList;
import java.util.ArrayList;
import org.bukkit.event.Listener;

public abstract class WGOverrideListener implements Listener
{
    private final ArrayList<Tuple<HandlerList, RegisteredListener>> overridenEvents;
    
    public WGOverrideListener() {
        this.overridenEvents = new ArrayList<Tuple<HandlerList, RegisteredListener>>();
    }
    
    public void inject() throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        for (final Method method : this.getClass().getMethods()) {
            if (method.isAnnotationPresent((Class<? extends Annotation>)EventHandler.class)) {
                final Class<?> eventClass = method.getParameterTypes()[0];
                final HandlerList hl = (HandlerList)eventClass.getMethod("getHandlerList", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                for (final RegisteredListener listener : new ArrayList(Arrays.asList(hl.getRegisteredListeners()))) {
                    if (listener.getListener().getClass() == this.getClassToReplace()) {
                        this.overridenEvents.add(new Tuple<HandlerList, RegisteredListener>(hl, listener));
                        hl.unregister(listener);
                    }
                }
            }
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)WGExtender.getInstance());
    }
    
    public void uninject() {
        HandlerList.unregisterAll((Listener)this);
        for (final Tuple<HandlerList, RegisteredListener> tuple : this.overridenEvents) {
            tuple.getO1().register((RegisteredListener)tuple.getO2());
        }
        this.overridenEvents.clear();
    }
    
    protected abstract Class<? extends Listener> getClassToReplace();
    
    private static class Tuple<T1, T2>
    {
        private final T1 o1;
        private final T2 o2;
        
        public Tuple(final T1 t1, final T2 t2) {
            this.o1 = t1;
            this.o2 = t2;
        }
        
        public T1 getO1() {
            return this.o1;
        }
        
        public T2 getO2() {
            return this.o2;
        }
    }
}
