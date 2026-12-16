// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface EnumOrBuilder extends MessageLiteOrBuilder
{
    String getName();
    
    ByteString getNameBytes();
    
    List<EnumValue> getEnumvalueList();
    
    EnumValue getEnumvalue(final int p0);
    
    int getEnumvalueCount();
    
    List<Option> getOptionsList();
    
    Option getOptions(final int p0);
    
    int getOptionsCount();
    
    boolean hasSourceContext();
    
    SourceContext getSourceContext();
    
    int getSyntaxValue();
    
    Syntax getSyntax();
}
