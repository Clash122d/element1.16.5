// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import java.util.Map;

public interface RtagSerializer<T>
{
    String getInID();
    
    Map<String, Object> serialize(final T p0);
}
