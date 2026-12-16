// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver;

import org.apache.xml.security.signature.XMLSignatureInput;

public abstract class ResourceResolverSpi
{
    public abstract XMLSignatureInput engineResolveURI(final ResourceResolverContext p0) throws ResourceResolverException;
    
    public abstract boolean engineCanResolveURI(final ResourceResolverContext p0);
}
