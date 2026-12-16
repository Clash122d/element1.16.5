// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.option.value;

import com.earth2me.essentials.libs.kyori.option.Option;

@FunctionalInterface
public interface ValueSource
{
    default ValueSource environmentVariable() {
        return environmentVariable("");
    }
    
    default ValueSource environmentVariable(final String prefix) {
        return new ValueSources.EnvironmentVariable(prefix);
    }
    
    default ValueSource systemProperty() {
        return systemProperty("");
    }
    
    default ValueSource systemProperty(final String prefix) {
        return new ValueSources.SystemProperty(prefix);
    }
    
     <T> T value(final Option<T> option);
}
