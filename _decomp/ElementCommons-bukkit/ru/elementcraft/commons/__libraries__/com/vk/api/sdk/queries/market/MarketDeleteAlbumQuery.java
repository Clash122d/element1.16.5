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

public class MarketDeleteAlbumQuery extends AbstractQueryBuilder<MarketDeleteAlbumQuery, OkResponse>
{
    public MarketDeleteAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer albumId) {
        super(client, "market.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.albumId(albumId);
    }
    
    public MarketDeleteAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketDeleteAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketDeleteAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketDeleteAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketDeleteAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @Override
    protected MarketDeleteAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "owner_id", "access_token");
    }
}
