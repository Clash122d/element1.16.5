// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.longpoll;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.GetLongPollEventsActInfo;
import java.lang.reflect.Type;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.responses.GetLongPollEventsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll.LongPollQueryBuilder;

public class GetLongPollEventsQuery extends LongPollQueryBuilder<GetLongPollEventsQuery, GetLongPollEventsResponse>
{
    public GetLongPollEventsQuery(final VkApiClient client, final URI url, final String key, final String ts) {
        super(client, url, GetLongPollEventsResponse.class);
        this.act(GetLongPollEventsActInfo.CHECK);
        this.key(key);
        this.ts(ts);
    }
    
    public GetLongPollEventsQuery waitTime(final Integer value) {
        return ((LongPollQueryBuilder<GetLongPollEventsQuery, R>)this).unsafeParam("wait", value);
    }
    
    @Override
    protected GetLongPollEventsQuery key(final String value) {
        return ((LongPollQueryBuilder<GetLongPollEventsQuery, R>)this).unsafeParam("key", value);
    }
    
    protected GetLongPollEventsQuery ts(final String value) {
        return ((LongPollQueryBuilder<GetLongPollEventsQuery, R>)this).unsafeParam("ts", value);
    }
    
    protected GetLongPollEventsQuery act(final GetLongPollEventsActInfo actInfo) {
        return ((LongPollQueryBuilder<GetLongPollEventsQuery, R>)this).unsafeParam("act", actInfo.getValue());
    }
    
    @Override
    protected GetLongPollEventsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("act", "key", "ts");
    }
}
