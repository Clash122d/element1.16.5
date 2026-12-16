// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface Tuple
{
    int size();
    
    Object[] toArray();
}
