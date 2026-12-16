// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.responses.GetStemResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StreamingGetStemQuery extends AbstractQueryBuilder<StreamingGetStemQuery, GetStemResponse>
{
    public StreamingGetStemQuery(final VkApiClient client, final ServiceActor actor, final String word) {
        super(client, "streaming.getStem", GetStemResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.word(word);
    }
    
    public StreamingGetStemQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "streaming.getStem", GetStemResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("word")
    public StreamingGetStemQuery word(final String value) {
        return ((AbstractQueryBuilder<StreamingGetStemQuery, R>)this).unsafeParam("word", value);
    }
    
    @Override
    protected StreamingGetStemQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("word", "access_token");
    }
}
