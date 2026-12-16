// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Map;

public interface StructOrBuilder extends MessageLiteOrBuilder
{
    int getFieldsCount();
    
    boolean containsFields(final String p0);
    
    @Deprecated
    Map<String, Value> getFields();
    
    Map<String, Value> getFieldsMap();
    
    Value getFieldsOrDefault(final String p0, final Value p1);
    
    Value getFieldsOrThrow(final String p0);
}
