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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketRemoveFromAlbumQuery extends AbstractQueryBuilder<MarketRemoveFromAlbumQuery, OkResponse>
{
    public MarketRemoveFromAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId, final Integer... albumIds) {
        super(client, "market.removeFromAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
        this.albumIds(albumIds);
    }
    
    public MarketRemoveFromAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId, final List<Integer> albumIds) {
        super(client, "market.removeFromAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
        this.albumIds(albumIds);
    }
    
    public MarketRemoveFromAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.removeFromAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketRemoveFromAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketRemoveFromAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketRemoveFromAlbumQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketRemoveFromAlbumQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("album_ids")
    public MarketRemoveFromAlbumQuery albumIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketRemoveFromAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @ApiParam("album_ids")
    public MarketRemoveFromAlbumQuery albumIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketRemoveFromAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @Override
    protected MarketRemoveFromAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "album_ids", "owner_id", "access_token");
    }
}
