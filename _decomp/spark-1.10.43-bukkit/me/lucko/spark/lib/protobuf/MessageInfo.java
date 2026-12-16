// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

@CheckReturnValue
interface MessageInfo
{
    ProtoSyntax getSyntax();
    
    boolean isMessageSetWireFormat();
    
    MessageLite getDefaultInstance();
}
