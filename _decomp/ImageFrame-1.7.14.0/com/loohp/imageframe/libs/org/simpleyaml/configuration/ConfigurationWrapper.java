// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class ConfigurationWrapper<T extends Configuration>
{
    protected final T configuration;
    protected final String path;
    protected final ConfigurationWrapper<T> parent;
    
    protected ConfigurationWrapper(final T configuration, final String path, final ConfigurationWrapper<T> parent) {
        Validate.notNull(configuration, "configuration cannot be null!");
        this.configuration = configuration;
        this.path = ((parent == null) ? path : parent.childPath(path));
        this.parent = parent;
    }
    
    public ConfigurationWrapper(final T configuration, final String path) {
        this(configuration, path, null);
    }
    
    public ConfigurationWrapper<T> path(final String path) {
        return new ConfigurationWrapper<T>(this.configuration, path, this);
    }
    
    public ConfigurationWrapper<T> set(final Object value) {
        return this.set(this.configuration::set, value);
    }
    
    public ConfigurationWrapper<T> setChild(final String child, final Object value) {
        return this.setToChild(this.configuration::set, child, value);
    }
    
    public ConfigurationWrapper<T> addDefault(final Object value) {
        return this.set(this.configuration::addDefault, value);
    }
    
    public ConfigurationWrapper<T> addDefault(final String child, final Object value) {
        return this.setToChild(this.configuration::addDefault, child, value);
    }
    
    public ConfigurationWrapper<T> createSection() {
        return this.apply(this.configuration::createSection);
    }
    
    public ConfigurationWrapper<T> createSection(final String child) {
        return this.applyToChild(this.configuration::createSection, child);
    }
    
    public String getCurrentPath() {
        return this.path;
    }
    
    public ConfigurationWrapper<T> parent() {
        if (this.parent == null && this.path != null) {
            final int lastSectionIndex = this.path.lastIndexOf(this.configuration.options().pathSeparator());
            if (lastSectionIndex >= 0) {
                return new ConfigurationWrapper<T>(this.configuration, this.path.substring(0, lastSectionIndex));
            }
        }
        return this.parent;
    }
    
    protected final String childPath(final String child) {
        if (this.path == null) {
            return child;
        }
        return this.path + this.configuration.options().pathSeparator() + child;
    }
    
    protected ConfigurationWrapper<T> apply(final ApplyToPath method) {
        method.apply(this.path);
        return this;
    }
    
    protected ConfigurationWrapper<T> applyToChild(final ApplyToPath method, final String path) {
        method.apply(this.childPath(path));
        return this;
    }
    
    protected ConfigurationWrapper<T> set(final SetToPath method, final Object value) {
        method.set(this.path, value);
        return this;
    }
    
    protected ConfigurationWrapper<T> setToChild(final SetToPath method, final String child, final Object value) {
        method.set(this.childPath(child), value);
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConfigurationWrapper<?> that = (ConfigurationWrapper<?>)o;
        return this.configuration == that.configuration && Objects.equals(this.path, that.path) && Objects.equals(this.parent, that.parent);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.configuration, this.path, this.parent);
    }
    
    @FunctionalInterface
    protected interface SetToPath
    {
         <T> void set(final String p0, final T p1);
    }
    
    @FunctionalInterface
    protected interface ApplyToPath
    {
        void apply(final String p0);
    }
}
