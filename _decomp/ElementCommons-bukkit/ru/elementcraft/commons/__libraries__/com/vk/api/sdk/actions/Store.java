// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store.StoreRemoveStickersFromFavoriteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store.StoreGetStickersKeywordsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store.StoreGetProductsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store.StoreGetFavoriteStickersQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store.StoreAddStickersToFavoriteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Store extends AbstractAction
{
    public Store(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("store.addStickersToFavorite")
    public StoreAddStickersToFavoriteQuery addStickersToFavorite(final UserActor actor, final Integer... stickerIds) {
        return new StoreAddStickersToFavoriteQuery(this.getClient(), actor, stickerIds);
    }
    
    @ApiMethod("store.addStickersToFavorite")
    public StoreAddStickersToFavoriteQuery addStickersToFavorite(final UserActor actor, final List<Integer> stickerIds) {
        return new StoreAddStickersToFavoriteQuery(this.getClient(), actor, stickerIds);
    }
    
    @ApiMethod("store.addStickersToFavorite")
    public StoreAddStickersToFavoriteQuery addStickersToFavorite(final UserActor actor) {
        return new StoreAddStickersToFavoriteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("store.getFavoriteStickers")
    public StoreGetFavoriteStickersQuery getFavoriteStickers(final UserActor actor) {
        return new StoreGetFavoriteStickersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("store.getProducts")
    public StoreGetProductsQuery getProducts(final UserActor actor) {
        return new StoreGetProductsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("store.getStickersKeywords")
    public StoreGetStickersKeywordsQuery getStickersKeywords(final UserActor actor) {
        return new StoreGetStickersKeywordsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("store.removeStickersFromFavorite")
    public StoreRemoveStickersFromFavoriteQuery removeStickersFromFavorite(final UserActor actor, final Integer... stickerIds) {
        return new StoreRemoveStickersFromFavoriteQuery(this.getClient(), actor, stickerIds);
    }
    
    @ApiMethod("store.removeStickersFromFavorite")
    public StoreRemoveStickersFromFavoriteQuery removeStickersFromFavorite(final UserActor actor, final List<Integer> stickerIds) {
        return new StoreRemoveStickersFromFavoriteQuery(this.getClient(), actor, stickerIds);
    }
    
    @ApiMethod("store.removeStickersFromFavorite")
    public StoreRemoveStickersFromFavoriteQuery removeStickersFromFavorite(final UserActor actor) {
        return new StoreRemoveStickersFromFavoriteQuery(this.getClient(), actor);
    }
}
