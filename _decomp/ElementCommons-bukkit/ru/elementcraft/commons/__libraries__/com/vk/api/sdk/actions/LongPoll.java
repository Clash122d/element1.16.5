// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.longpoll.GetLongPollEventsQuery;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class LongPoll extends AbstractAction
{
    public LongPoll(final VkApiClient client) {
        super(client);
    }
    
    public GetLongPollEventsQuery getEvents(final URI url, final String key, final String ts) {
        return new GetLongPollEventsQuery(this.getClient(), url, key, ts);
    }
}
