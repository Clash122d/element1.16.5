// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

@CheckReturnValue
interface SchemaFactory
{
     <T> Schema<T> createSchema(final Class<T> p0);
}
