// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface EnumValueOrBuilder extends MessageLiteOrBuilder
{
    String getName();
    
    ByteString getNameBytes();
    
    int getNumber();
    
    List<Option> getOptionsList();
    
    Option getOptions(final int p0);
    
    int getOptionsCount();
}
