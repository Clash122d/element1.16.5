// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import java.util.Map;

public interface RtagDeserializer<T>
{
    String getOutID();
    
    T deserialize(final Map<String, Object> p0);
}
