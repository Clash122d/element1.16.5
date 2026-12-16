// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

@FunctionalInterface
public interface BiStringLookup<U> extends StringLookup
{
    default String lookup(final String key, final U object) {
        return this.lookup(key);
    }
}
