// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.config;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ConcurrentHashMap;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import javax.annotation.Nullable;
import java.util.Set;
import java.util.Map;

public abstract class Config<T>
{
    static final Map<String, Config<?>> defaultInstances;
    private static final Set<String> defaultInstanceCheck;
    private final String key;
    @Nullable
    private T value;
    
    protected Config(final String key, @Nullable final T defaultValue) {
        this.key = key;
        this.checkValue(defaultValue);
        this.value = defaultValue;
        if (Config.defaultInstanceCheck.add(key)) {
            Config.defaultInstances.put(key, this.copyForDefault());
        }
    }
    
    protected abstract Config<T> copyForDefault();
    
    public String getKey() {
        return this.key;
    }
    
    @Nullable
    public T getValue() {
        return this.value;
    }
    
    public void setValue(@Nullable final T value) {
        this.checkValue(value);
        this.value = value;
    }
    
    public Config<T> value(@Nullable final T value) {
        this.setValue(value);
        return this;
    }
    
    protected void checkValue(@Nullable final T value) {
    }
    
    public Component value() {
        return this.wrapInternal((List<Component>)ImmutableList.of());
    }
    
    protected Component wrapInternal(final List<Component> args) {
        return TranslatableComponent.of(this.key, args);
    }
    
    protected abstract Component apply(final TranslatableComponent p0);
    
    static {
        defaultInstances = new ConcurrentHashMap<String, Config<?>>();
        defaultInstanceCheck = new CopyOnWriteArraySet<String>();
    }
}
