// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface ProtocolStringList extends List<String>
{
    List<ByteString> asByteStringList();
}
