// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

public interface ResourceResolverLookup
{
    ResourceResolverLookup canResolve(final String p0, final String p1);
    
    ResourceResolver newInstance(final String p0, final String p1);
}
