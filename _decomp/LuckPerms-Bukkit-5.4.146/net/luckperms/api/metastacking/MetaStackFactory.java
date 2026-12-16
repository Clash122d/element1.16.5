// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.metastacking;

import java.util.List;
import java.util.Optional;

public interface MetaStackFactory
{
    Optional<MetaStackElement> fromString(final String p0);
    
    List<MetaStackElement> fromStrings(final List<String> p0);
    
    MetaStackDefinition createDefinition(final List<MetaStackElement> p0, final DuplicateRemovalFunction p1, final String p2, final String p3, final String p4);
}
