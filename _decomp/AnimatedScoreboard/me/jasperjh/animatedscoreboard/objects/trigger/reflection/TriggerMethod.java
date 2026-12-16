// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger.reflection;

import java.lang.reflect.InvocationTargetException;
import org.bukkit.event.Event;
import java.util.logging.Level;
import me.jasperjh.animatedscoreboard.enums.Messages;
import org.bukkit.entity.Player;
import java.lang.reflect.Method;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class TriggerMethod implements IReflection
{
    private final AnimatedScoreboard plugin;
    private String methodName;
    private Method method;
    
    @Override
    public void load(final Class<?> eventClass, final String name) {
        try {
            this.methodName = name;
            for (final Method methods : eventClass.getMethods()) {
                if (methods.getName().equalsIgnoreCase(this.methodName)) {
                    (this.method = methods).setAccessible(true);
                    break;
                }
            }
            if (this.method == null) {
                for (final Method methods : eventClass.getDeclaredMethods()) {
                    if (methods.getName().equalsIgnoreCase(this.methodName)) {
                        (this.method = methods).setAccessible(true);
                        break;
                    }
                }
            }
            if (this.method == null || !this.method.getReturnType().isAssignableFrom(Player.class)) {
                Messages.TRIGGER_REGISTER_METHOD.log(this.plugin, Level.SEVERE, "%class_name%", eventClass.getName());
            }
        }
        catch (final SecurityException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public Object get(final Event event) {
        try {
            return this.method.invoke(event, new Object[0]);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            Messages.TRIGGER_REGISTER_METHOD.log(this.plugin, Level.SEVERE, "%class_name%", event.getClass().getName());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public Object getWithArguments(final Event event, final Object... arguments) {
        return this.get(event);
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
    
    public String getMethodName() {
        return this.methodName;
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    public TriggerMethod(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
