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

public class MarketEditAlbumQuery extends AbstractQueryBuilder<MarketEditAlbumQuery, OkResponse>
{
    public MarketEditAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer albumId, final String title) {
        super(client, "market.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.albumId(albumId);
        this.title(title);
    }
    
    public MarketEditAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketEditAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketEditAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("title")
    public MarketEditAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("photo_id")
    public MarketEditAlbumQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("main_album")
    public MarketEditAlbumQuery mainAlbum(final Boolean value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("main_album", (boolean)value);
    }
    
    @ApiParam("is_hidden")
    public MarketEditAlbumQuery isHidden(final Boolean value) {
        return ((AbstractQueryBuilder<MarketEditAlbumQuery, R>)this).unsafeParam("is_hidden", (boolean)value);
    }
    
    @Override
    protected MarketEditAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "title", "owner_id", "access_token");
    }
}
