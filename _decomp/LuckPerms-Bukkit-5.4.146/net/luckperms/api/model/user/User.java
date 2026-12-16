// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model.user;

import net.luckperms.api.model.data.DataMutateResult;
import java.util.UUID;
import net.luckperms.api.model.PermissionHolder;

public interface User extends PermissionHolder
{
    UUID getUniqueId();
    
    String getUsername();
    
    String getPrimaryGroup();
    
    DataMutateResult setPrimaryGroup(final String p0);
}
