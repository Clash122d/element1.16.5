// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter;

import org.by1337.blib.configuration.YamlContext;

public interface Adapter<T, E>
{
    E serialize(final T p0, final YamlContext p1);
    
    T deserialize(final YamlContext p0);
}
