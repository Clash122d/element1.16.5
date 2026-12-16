// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import javax.servlet.http.HttpServletRequest;

public class BasicRemoteAddressResolver implements RemoteAddressResolver
{
    @Override
    public String getRemoteAddress(final HttpServletRequest request) {
        return request.getRemoteAddr();
    }
}
