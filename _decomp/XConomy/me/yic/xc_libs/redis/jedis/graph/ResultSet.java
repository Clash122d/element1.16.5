// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

public interface ResultSet extends Iterable<Record>
{
    int size();
    
    Header getHeader();
    
    Statistics getStatistics();
    
    public enum ColumnType
    {
        UNKNOWN, 
        SCALAR, 
        NODE, 
        RELATION;
    }
}
