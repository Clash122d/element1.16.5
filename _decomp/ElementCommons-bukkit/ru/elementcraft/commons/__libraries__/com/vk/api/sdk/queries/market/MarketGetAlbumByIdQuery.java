// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetAlbumByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetAlbumByIdQuery extends AbstractQueryBuilder<MarketGetAlbumByIdQuery, GetAlbumByIdResponse>
{
    public MarketGetAlbumByIdQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer... albumIds) {
        super(client, "market.getAlbumById", GetAlbumByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.albumIds(albumIds);
    }
    
    public MarketGetAlbumByIdQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final List<Integer> albumIds) {
        super(client, "market.getAlbumById", GetAlbumByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.albumIds(albumIds);
    }
    
    public MarketGetAlbumByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getAlbumById", GetAlbumByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketGetAlbumByIdQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetAlbumByIdQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_ids")
    public MarketGetAlbumByIdQuery albumIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketGetAlbumByIdQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @ApiParam("album_ids")
    public MarketGetAlbumByIdQuery albumIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketGetAlbumByIdQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @Override
    protected MarketGetAlbumByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_ids", "owner_id", "access_token");
    }
}
