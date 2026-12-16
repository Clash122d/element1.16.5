// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Map;

public interface ExpiringMap<K, V> extends Map<K, V>
{
    void processRemoved(final Entry<K, V> p0);
}
