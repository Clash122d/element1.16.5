// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.metadata.types;

import net.luckperms.api.model.data.DataType;
import net.luckperms.api.model.PermissionHolder;
import net.luckperms.api.node.metadata.NodeMetadataKey;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface InheritanceOriginMetadata
{
    public static final NodeMetadataKey<InheritanceOriginMetadata> KEY = NodeMetadataKey.of("inheritanceorigin", InheritanceOriginMetadata.class);
    
    PermissionHolder.Identifier getOrigin();
    
    DataType getDataType();
    
    default boolean wasInherited(final PermissionHolder.Identifier holder) {
        return !holder.equals(this.getOrigin());
    }
}
