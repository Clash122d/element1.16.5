// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util;

import java.util.Map;

@FunctionalInterface
public interface MapFactory
{
     <K, V> Map<K, V> create();
}
