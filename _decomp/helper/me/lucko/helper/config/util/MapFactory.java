// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.util;

import java.util.concurrent.ConcurrentMap;

@FunctionalInterface
public interface MapFactory
{
     <K, V> ConcurrentMap<K, V> create();
}
