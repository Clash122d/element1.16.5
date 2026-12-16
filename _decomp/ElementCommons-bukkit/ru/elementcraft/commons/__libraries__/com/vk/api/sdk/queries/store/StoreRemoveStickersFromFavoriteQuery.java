// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoreRemoveStickersFromFavoriteQuery extends AbstractQueryBuilder<StoreRemoveStickersFromFavoriteQuery, OkResponse>
{
    public StoreRemoveStickersFromFavoriteQuery(final VkApiClient client, final UserActor actor, final Integer... stickerIds) {
        super(client, "store.removeStickersFromFavorite", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stickerIds(stickerIds);
    }
    
    public StoreRemoveStickersFromFavoriteQuery(final VkApiClient client, final UserActor actor, final List<Integer> stickerIds) {
        super(client, "store.removeStickersFromFavorite", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stickerIds(stickerIds);
    }
    
    public StoreRemoveStickersFromFavoriteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "store.removeStickersFromFavorite", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("sticker_ids")
    public StoreRemoveStickersFromFavoriteQuery stickerIds(final Integer... value) {
        return ((AbstractQueryBuilder<StoreRemoveStickersFromFavoriteQuery, R>)this).unsafeParam("sticker_ids", value);
    }
    
    @ApiParam("sticker_ids")
    public StoreRemoveStickersFromFavoriteQuery stickerIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<StoreRemoveStickersFromFavoriteQuery, R>)this).unsafeParam("sticker_ids", value);
    }
    
    @Override
    protected StoreRemoveStickersFromFavoriteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("sticker_ids", "access_token");
    }
}
