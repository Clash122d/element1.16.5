// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import javax.servlet.http.HttpServletRequest;

public interface RemoteAddressResolver
{
    String getRemoteAddress(final HttpServletRequest p0);
}
