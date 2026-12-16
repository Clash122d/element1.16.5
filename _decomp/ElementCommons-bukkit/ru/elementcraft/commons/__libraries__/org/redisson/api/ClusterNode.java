// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;

@Deprecated
public interface ClusterNode extends Node
{
    Map<String, String> clusterInfo();
}
