// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import org.jetbrains.annotations.NotNull;

@Deprecated(forRemoval = true, since = "1.0.7.1-beta")
public abstract class Placeholder
{
    private final String placeholder;
    
    public Placeholder(@NotNull final String placeholder) {
        this.placeholder = placeholder;
    }
    
    @NotNull
    public String getPlaceholder() {
        return this.placeholder;
    }
    
    @NotNull
    public abstract String getValue();
}
