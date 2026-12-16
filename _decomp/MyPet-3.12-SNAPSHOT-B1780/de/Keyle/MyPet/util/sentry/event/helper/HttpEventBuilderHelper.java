// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.HttpInterface;
import javax.servlet.http.HttpServletRequest;
import de.Keyle.MyPet.util.sentry.servlet.SentryServletRequestListener;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;

public class HttpEventBuilderHelper implements EventBuilderHelper
{
    private final RemoteAddressResolver remoteAddressResolver;
    
    public HttpEventBuilderHelper() {
        this.remoteAddressResolver = new BasicRemoteAddressResolver();
    }
    
    public HttpEventBuilderHelper(final RemoteAddressResolver remoteAddressResolver) {
        this.remoteAddressResolver = remoteAddressResolver;
    }
    
    @Override
    public void helpBuildingEvent(final EventBuilder eventBuilder) {
        final HttpServletRequest servletRequest = SentryServletRequestListener.getServletRequest();
        if (servletRequest == null) {
            return;
        }
        this.addHttpInterface(eventBuilder, servletRequest);
        this.addUserInterface(eventBuilder, servletRequest);
    }
    
    private void addHttpInterface(final EventBuilder eventBuilder, final HttpServletRequest servletRequest) {
        eventBuilder.withSentryInterface(new HttpInterface(servletRequest, this.remoteAddressResolver), false);
    }
    
    private void addUserInterface(final EventBuilder eventBuilder, final HttpServletRequest servletRequest) {
        String username = null;
        if (servletRequest.getUserPrincipal() != null) {
            username = servletRequest.getUserPrincipal().getName();
        }
        final UserInterface userInterface = new UserInterface(null, username, this.remoteAddressResolver.getRemoteAddress(servletRequest), null);
        eventBuilder.withSentryInterface(userInterface, false);
    }
    
    public RemoteAddressResolver getRemoteAddressResolver() {
        return this.remoteAddressResolver;
    }
}
