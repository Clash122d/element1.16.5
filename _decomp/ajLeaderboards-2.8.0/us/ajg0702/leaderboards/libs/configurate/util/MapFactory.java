// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.util;

import java.util.Map;

@FunctionalInterface
public interface MapFactory
{
     <K, V> Map<K, V> create();
}
