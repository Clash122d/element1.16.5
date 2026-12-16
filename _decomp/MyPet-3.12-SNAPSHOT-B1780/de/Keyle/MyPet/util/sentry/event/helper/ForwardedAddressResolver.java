// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import de.Keyle.MyPet.util.sentry.util.Util;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Arrays;

public class ForwardedAddressResolver implements RemoteAddressResolver
{
    private BasicRemoteAddressResolver basicRemoteAddressResolver;
    
    public ForwardedAddressResolver() {
        this.basicRemoteAddressResolver = new BasicRemoteAddressResolver();
    }
    
    private static String firstAddress(final String csvAddrs) {
        final List<String> ips = Arrays.asList(csvAddrs.split(","));
        return ips.get(0).trim();
    }
    
    @Override
    public String getRemoteAddress(final HttpServletRequest request) {
        final String forwarded = request.getHeader("X-FORWARDED-FOR");
        if (!Util.isNullOrEmpty(forwarded)) {
            return firstAddress(forwarded);
        }
        return this.basicRemoteAddressResolver.getRemoteAddress(request);
    }
}
