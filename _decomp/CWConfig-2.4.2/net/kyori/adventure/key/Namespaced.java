// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

import org.intellij.lang.annotations.Pattern;

public interface Namespaced
{
    @Pattern("[a-z0-9_\\-.]+")
    String namespace();
}
