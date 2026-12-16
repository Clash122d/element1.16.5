// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.List;

public interface Record
{
     <T> T getValue(final int p0);
    
     <T> T getValue(final String p0);
    
    String getString(final int p0);
    
    String getString(final String p0);
    
    List<String> keys();
    
    List<Object> values();
    
    boolean containsKey(final String p0);
    
    int size();
}
