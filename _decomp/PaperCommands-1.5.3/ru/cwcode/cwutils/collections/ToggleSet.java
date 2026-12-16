// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections;

import java.util.HashSet;

public class ToggleSet<T> extends HashSet<T>
{
    public boolean toggle(final T element) {
        return this.remove(element) || !this.add(element);
    }
}
