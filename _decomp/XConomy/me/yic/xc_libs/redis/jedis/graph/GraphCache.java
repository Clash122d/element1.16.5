// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

interface GraphCache
{
    String getLabel(final int p0);
    
    String getRelationshipType(final int p0);
    
    String getPropertyName(final int p0);
}
