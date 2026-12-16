// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.provider;

import org.jetbrains.annotations.Nullable;
import ru.cwcode.tkach.minedi.data.BeanData;
import java.util.Set;

public interface BeanProvider
{
    Set<Class<?>> getBeanClasses();
    
    String scope();
    
    @Nullable
    Object provide(final BeanData p0);
}
