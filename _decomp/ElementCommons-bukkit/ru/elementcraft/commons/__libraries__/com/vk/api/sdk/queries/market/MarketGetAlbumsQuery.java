// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetAlbumsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetAlbumsQuery extends AbstractQueryBuilder<MarketGetAlbumsQuery, GetAlbumsResponse>
{
    public MarketGetAlbumsQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "market.getAlbums", GetAlbumsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public MarketGetAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getAlbums", GetAlbumsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketGetAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public MarketGetAlbumsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetAlbumsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetAlbumsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetAlbumsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected MarketGetAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
