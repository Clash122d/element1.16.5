// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.Map;

@FunctionalInterface
public interface MapFactory
{
     <K, V> Map<K, V> create();
}
