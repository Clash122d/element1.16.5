// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface ApiOrBuilder extends MessageLiteOrBuilder
{
    String getName();
    
    ByteString getNameBytes();
    
    List<Method> getMethodsList();
    
    Method getMethods(final int p0);
    
    int getMethodsCount();
    
    List<Option> getOptionsList();
    
    Option getOptions(final int p0);
    
    int getOptionsCount();
    
    String getVersion();
    
    ByteString getVersionBytes();
    
    boolean hasSourceContext();
    
    SourceContext getSourceContext();
    
    List<Mixin> getMixinsList();
    
    Mixin getMixins(final int p0);
    
    int getMixinsCount();
    
    int getSyntaxValue();
    
    Syntax getSyntax();
}
