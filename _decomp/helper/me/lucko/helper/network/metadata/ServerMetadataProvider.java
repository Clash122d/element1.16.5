// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.metadata;

@FunctionalInterface
public interface ServerMetadataProvider
{
    Iterable<ServerMetadata> provide();
}
