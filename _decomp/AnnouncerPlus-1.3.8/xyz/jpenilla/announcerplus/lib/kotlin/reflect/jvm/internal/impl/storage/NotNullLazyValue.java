// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

public interface NotNullLazyValue<T> extends Function0<T>
{
    boolean isComputed();
}
