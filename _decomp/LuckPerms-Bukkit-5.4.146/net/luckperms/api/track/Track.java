// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.track;

import net.luckperms.api.model.data.DataMutateResult;
import net.luckperms.api.context.ContextSet;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.group.Group;
import java.util.List;

public interface Track
{
    String getName();
    
    List<String> getGroups();
    
    String getNext(final Group p0);
    
    String getPrevious(final Group p0);
    
    PromotionResult promote(final User p0, final ContextSet p1);
    
    DemotionResult demote(final User p0, final ContextSet p1);
    
    DataMutateResult appendGroup(final Group p0);
    
    DataMutateResult insertGroup(final Group p0, final int p1) throws IndexOutOfBoundsException;
    
    DataMutateResult removeGroup(final Group p0);
    
    DataMutateResult removeGroup(final String p0);
    
    boolean containsGroup(final Group p0);
    
    boolean containsGroup(final String p0);
    
    void clearGroups();
}
