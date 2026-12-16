// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.List;

public interface Header
{
    List<ResultSet.ColumnType> getSchemaTypes();
    
    List<String> getSchemaNames();
}
