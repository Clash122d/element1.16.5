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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.AddAlbumResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketAddAlbumQuery extends AbstractQueryBuilder<MarketAddAlbumQuery, AddAlbumResponse>
{
    public MarketAddAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final String title) {
        super(client, "market.addAlbum", AddAlbumResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.title(title);
    }
    
    public MarketAddAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.addAlbum", AddAlbumResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketAddAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketAddAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("title")
    public MarketAddAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<MarketAddAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("photo_id")
    public MarketAddAlbumQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddAlbumQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("main_album")
    public MarketAddAlbumQuery mainAlbum(final Boolean value) {
        return ((AbstractQueryBuilder<MarketAddAlbumQuery, R>)this).unsafeParam("main_album", (boolean)value);
    }
    
    @ApiParam("is_hidden")
    public MarketAddAlbumQuery isHidden(final Boolean value) {
        return ((AbstractQueryBuilder<MarketAddAlbumQuery, R>)this).unsafeParam("is_hidden", (boolean)value);
    }
    
    @Override
    protected MarketAddAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("title", "owner_id", "access_token");
    }
}
