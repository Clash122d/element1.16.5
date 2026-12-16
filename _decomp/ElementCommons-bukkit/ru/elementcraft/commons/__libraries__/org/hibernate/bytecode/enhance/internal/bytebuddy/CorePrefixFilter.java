// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.util.Objects;

public final class CorePrefixFilter
{
    private final String[] acceptedPrefixes;
    public static final CorePrefixFilter DEFAULT_INSTANCE;
    
    CorePrefixFilter() {
        this(new String[] { "jakarta.", "java.", "ru.elementcraft.commons.__libraries__.org.hibernate.annotations.", "ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.", "ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi." });
    }
    
    public CorePrefixFilter(final String... acceptedPrefixes) {
        this.acceptedPrefixes = Objects.requireNonNull(acceptedPrefixes);
    }
    
    public boolean isCoreClassName(final String name) {
        for (final String acceptedPrefix : this.acceptedPrefixes) {
            if (name.startsWith(acceptedPrefix)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        DEFAULT_INSTANCE = new CorePrefixFilter();
    }
}
