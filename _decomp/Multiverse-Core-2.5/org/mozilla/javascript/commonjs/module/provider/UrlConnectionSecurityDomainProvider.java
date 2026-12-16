// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module.provider;

import java.net.URLConnection;

public interface UrlConnectionSecurityDomainProvider
{
    Object getSecurityDomain(final URLConnection p0);
}
