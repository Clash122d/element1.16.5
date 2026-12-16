// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api;

import ru.elementcraft.commons.__libraries__.com.sun.istack.Nullable;
import ru.elementcraft.commons.__libraries__.com.sun.istack.NotNull;

public abstract class ClassResolver
{
    protected ClassResolver() {
    }
    
    @Nullable
    public abstract Class<?> resolveElementName(@NotNull final String p0, @NotNull final String p1) throws Exception;
}
