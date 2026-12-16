// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dependencyChecker;

import java.util.function.Supplier;
import org.bukkit.plugin.Plugin;
import java.util.function.Function;

public class RequirementAdapter<T>
{
    Class<T> adapterClass;
    Function<Plugin, T> adapterFunction;
    Supplier<T> absentPluginAdapterFunction;
    
    public RequirementAdapter(final Class<T> adapter, final Function<Plugin, T> adapterFunction, final Supplier<T> absentPluginAdapterFunction) {
        this.adapterClass = adapter;
        this.adapterFunction = adapterFunction;
        this.absentPluginAdapterFunction = absentPluginAdapterFunction;
    }
    
    public T adapt(final Plugin plugin) {
        if (plugin == null) {
            return this.absentPluginAdapterFunction.get();
        }
        return this.adapterFunction.apply(plugin);
    }
    
    public Class<T> getAdapterClass() {
        return this.adapterClass;
    }
}
