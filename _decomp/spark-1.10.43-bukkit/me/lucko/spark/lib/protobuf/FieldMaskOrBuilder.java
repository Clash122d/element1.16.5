// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface FieldMaskOrBuilder extends MessageLiteOrBuilder
{
    List<String> getPathsList();
    
    int getPathsCount();
    
    String getPaths(final int p0);
    
    ByteString getPathsBytes(final int p0);
}
