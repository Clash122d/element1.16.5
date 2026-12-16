// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.List;

public interface MethodOrBuilder extends MessageLiteOrBuilder
{
    String getName();
    
    ByteString getNameBytes();
    
    String getRequestTypeUrl();
    
    ByteString getRequestTypeUrlBytes();
    
    boolean getRequestStreaming();
    
    String getResponseTypeUrl();
    
    ByteString getResponseTypeUrlBytes();
    
    boolean getResponseStreaming();
    
    List<Option> getOptionsList();
    
    Option getOptions(final int p0);
    
    int getOptionsCount();
    
    int getSyntaxValue();
    
    Syntax getSyntax();
}
