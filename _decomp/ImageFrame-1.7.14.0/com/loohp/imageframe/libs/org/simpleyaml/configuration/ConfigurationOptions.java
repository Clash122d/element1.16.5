// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class ConfigurationOptions
{
    private final Configuration configuration;
    private char pathSeparator;
    private boolean copyDefaults;
    private int indent;
    
    protected ConfigurationOptions(final Configuration configuration) {
        this.pathSeparator = '.';
        this.copyDefaults = true;
        this.indent = 2;
        this.configuration = configuration;
    }
    
    public Configuration configuration() {
        return this.configuration;
    }
    
    public char pathSeparator() {
        return this.pathSeparator;
    }
    
    public ConfigurationOptions pathSeparator(final char value) {
        Validate.isTrue(value != '\\', value + " is used for escaping and cannot be a path separator");
        Validate.isTrue(value != '[' && value != ']', value + " is used for indexing and cannot be a path separator");
        StringUtils.setSeparator(this.pathSeparator = value);
        return this;
    }
    
    public boolean copyDefaults() {
        return this.copyDefaults;
    }
    
    public ConfigurationOptions copyDefaults(final boolean value) {
        this.copyDefaults = value;
        return this;
    }
    
    public int indent() {
        return this.indent;
    }
    
    public ConfigurationOptions indent(final int value) {
        this.indent = value;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConfigurationOptions)) {
            return false;
        }
        final ConfigurationOptions that = (ConfigurationOptions)o;
        return this.indent == that.indent && this.pathSeparator == that.pathSeparator && this.copyDefaults == that.copyDefaults && Objects.equals(this.configuration, that.configuration);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.indent, this.pathSeparator, this.copyDefaults, this.configuration);
    }
}
