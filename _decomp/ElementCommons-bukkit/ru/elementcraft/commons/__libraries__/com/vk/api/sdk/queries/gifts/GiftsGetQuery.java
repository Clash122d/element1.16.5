// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.gifts;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.gifts.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GiftsGetQuery extends AbstractQueryBuilder<GiftsGetQuery, GetResponse>
{
    public GiftsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "gifts.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public GiftsGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GiftsGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("count")
    public GiftsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GiftsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public GiftsGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GiftsGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected GiftsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
