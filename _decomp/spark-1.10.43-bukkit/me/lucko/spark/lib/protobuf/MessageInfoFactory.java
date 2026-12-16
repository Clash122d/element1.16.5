// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

@CheckReturnValue
interface MessageInfoFactory
{
    boolean isSupported(final Class<?> p0);
    
    MessageInfo messageInfoFor(final Class<?> p0);
}
