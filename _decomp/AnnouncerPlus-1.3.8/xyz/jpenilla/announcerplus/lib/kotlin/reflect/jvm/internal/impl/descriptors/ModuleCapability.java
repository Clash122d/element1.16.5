// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ModuleCapability<T>
{
    @NotNull
    private final String name;
    
    public ModuleCapability(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.name;
    }
}
