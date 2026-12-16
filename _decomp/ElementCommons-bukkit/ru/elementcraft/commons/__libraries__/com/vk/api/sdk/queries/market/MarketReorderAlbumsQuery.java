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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketReorderAlbumsQuery extends AbstractQueryBuilder<MarketReorderAlbumsQuery, OkResponse>
{
    public MarketReorderAlbumsQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer albumId) {
        super(client, "market.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.albumId(albumId);
    }
    
    public MarketReorderAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketReorderAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketReorderAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketReorderAlbumsQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderAlbumsQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("before")
    public MarketReorderAlbumsQuery before(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderAlbumsQuery, R>)this).unsafeParam("before", (int)value);
    }
    
    @ApiParam("after")
    public MarketReorderAlbumsQuery after(final Integer value) {
        return ((AbstractQueryBuilder<MarketReorderAlbumsQuery, R>)this).unsafeParam("after", (int)value);
    }
    
    @Override
    protected MarketReorderAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "owner_id", "access_token");
    }
}
