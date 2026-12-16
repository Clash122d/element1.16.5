// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import com.google.common.reflect.TypeToken;

public interface ReifiedEvent<T>
{
    TypeToken<T> type();
}
