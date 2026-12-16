// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.constructor;

import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.data.BeanData;

public interface BeanConstructor
{
     <T> T construct(final Class<T> p0, final BeanData p1, final DiApplication p2);
}
