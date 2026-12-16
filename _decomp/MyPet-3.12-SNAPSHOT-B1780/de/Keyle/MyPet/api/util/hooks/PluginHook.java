// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks;

import java.lang.annotation.Annotation;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.Listener;

public interface PluginHook extends Listener
{
    default boolean onEnable() {
        return true;
    }
    
    default void onDisable() {
    }
    
    default void loadConfig(final ConfigurationSection config) {
    }
    
    default String getPluginName() {
        if (this.getClass().isAnnotationPresent(PluginHookName.class)) {
            final PluginHookName hookNameAnnotation = this.getClass().getAnnotation(PluginHookName.class);
            return hookNameAnnotation.value();
        }
        return "INVALID HOOK";
    }
    
    default String getActivationMessage() {
        return "";
    }
}
