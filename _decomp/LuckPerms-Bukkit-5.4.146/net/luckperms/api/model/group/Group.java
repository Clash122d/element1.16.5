// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model.group;

import java.util.OptionalInt;
import net.luckperms.api.query.QueryOptions;
import net.luckperms.api.model.PermissionHolder;

public interface Group extends PermissionHolder
{
    String getName();
    
    String getDisplayName();
    
    String getDisplayName(final QueryOptions p0);
    
    OptionalInt getWeight();
}
