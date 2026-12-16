// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface ListValueOrBuilder extends MessageLiteOrBuilder
{
    List<Value> getValuesList();
    
    Value getValues(final int p0);
    
    int getValuesCount();
}
