// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.metadata;

import java.util.Objects;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface NodeMetadataKey<T>
{
    default <T> NodeMetadataKey<T> of(final String name, final Class<T> type) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(type, "type");
        return new SimpleNodeMetadataKey<T>(name, type);
    }
    
    String name();
    
    Class<T> type();
}
