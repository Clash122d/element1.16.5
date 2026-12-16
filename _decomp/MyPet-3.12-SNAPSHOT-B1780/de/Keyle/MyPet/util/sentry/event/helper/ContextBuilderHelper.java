// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;
import de.Keyle.MyPet.util.sentry.event.User;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.event.Breadcrumb;
import java.util.List;
import de.Keyle.MyPet.util.sentry.context.Context;
import java.util.Map;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;
import de.Keyle.MyPet.util.sentry.SentryClient;

public class ContextBuilderHelper implements EventBuilderHelper
{
    private SentryClient sentryClient;
    
    public ContextBuilderHelper(final SentryClient sentryClient) {
        this.sentryClient = sentryClient;
    }
    
    @Override
    public void helpBuildingEvent(final EventBuilder eventBuilder) {
        final Context context = this.sentryClient.getContext();
        final List<Breadcrumb> breadcrumbs = context.getBreadcrumbs();
        if (!breadcrumbs.isEmpty()) {
            eventBuilder.withBreadcrumbs(breadcrumbs);
        }
        if (context.getHttp() != null) {
            eventBuilder.withSentryInterface(context.getHttp());
        }
        if (context.getUser() != null) {
            eventBuilder.withSentryInterface(this.fromUser(context.getUser()));
        }
        final Map<String, String> tags = context.getTags();
        if (!tags.isEmpty()) {
            for (final Map.Entry<String, String> entry : tags.entrySet()) {
                eventBuilder.withTag(entry.getKey(), entry.getValue());
            }
        }
        final Map<String, Object> extra = context.getExtra();
        if (!extra.isEmpty()) {
            for (final Map.Entry<String, Object> entry2 : extra.entrySet()) {
                eventBuilder.withExtra(entry2.getKey(), entry2.getValue());
            }
        }
    }
    
    private UserInterface fromUser(final User user) {
        return new UserInterface(user.getId(), user.getUsername(), user.getIpAddress(), user.getEmail(), user.getData());
    }
}
