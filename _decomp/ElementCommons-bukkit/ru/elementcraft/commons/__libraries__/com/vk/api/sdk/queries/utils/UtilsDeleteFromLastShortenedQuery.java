// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsDeleteFromLastShortenedQuery extends AbstractQueryBuilder<UtilsDeleteFromLastShortenedQuery, OkResponse>
{
    public UtilsDeleteFromLastShortenedQuery(final VkApiClient client, final UserActor actor, final String key) {
        super(client, "utils.deleteFromLastShortened", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
    }
    
    public UtilsDeleteFromLastShortenedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.deleteFromLastShortened", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("key")
    public UtilsDeleteFromLastShortenedQuery key(final String value) {
        return ((AbstractQueryBuilder<UtilsDeleteFromLastShortenedQuery, R>)this).unsafeParam("key", value);
    }
    
    @Override
    protected UtilsDeleteFromLastShortenedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("key", "access_token");
    }
}
