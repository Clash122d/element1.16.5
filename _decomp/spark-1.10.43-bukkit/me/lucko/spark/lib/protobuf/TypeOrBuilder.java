// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface TypeOrBuilder extends MessageLiteOrBuilder
{
    String getName();
    
    ByteString getNameBytes();
    
    List<Field> getFieldsList();
    
    Field getFields(final int p0);
    
    int getFieldsCount();
    
    List<String> getOneofsList();
    
    int getOneofsCount();
    
    String getOneofs(final int p0);
    
    ByteString getOneofsBytes(final int p0);
    
    List<Option> getOptionsList();
    
    Option getOptions(final int p0);
    
    int getOptionsCount();
    
    boolean hasSourceContext();
    
    SourceContext getSourceContext();
    
    int getSyntaxValue();
    
    Syntax getSyntax();
}
