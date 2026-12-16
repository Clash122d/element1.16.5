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

public class MarketAddToAlbumQuery extends AbstractQueryBuilder<MarketAddToAlbumQuery, OkResponse>
{
    public MarketAddToAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer[] itemIds, final Integer... albumIds) {
        super(client, "market.addToAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemIds(itemIds);
        this.albumIds(albumIds);
    }
    
    public MarketAddToAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final List<Integer> itemIds, final List<Integer> albumIds) {
        super(client, "market.addToAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemIds(itemIds);
        this.albumIds(albumIds);
    }
    
    public MarketAddToAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.addToAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketAddToAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketAddToAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_ids")
    public MarketAddToAlbumQuery itemIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketAddToAlbumQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @ApiParam("item_ids")
    public MarketAddToAlbumQuery itemIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketAddToAlbumQuery, R>)this).unsafeParam("item_ids", value);
    }
    
    @ApiParam("album_ids")
    public MarketAddToAlbumQuery albumIds(final Integer... value) {
        return ((AbstractQueryBuilder<MarketAddToAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @ApiParam("album_ids")
    public MarketAddToAlbumQuery albumIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketAddToAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @Override
    protected MarketAddToAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_ids", "item_ids", "owner_id", "access_token");
    }
}
