// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes.LikesIsLikedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes.LikesGetListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes.LikesGetListQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes.LikesDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes.LikesAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Likes extends AbstractAction
{
    public Likes(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("likes.add")
    public LikesAddQuery add(final UserActor actor, final Type type, final Integer itemId) {
        return new LikesAddQuery(this.getClient(), actor, type, itemId);
    }
    
    @ApiMethod("likes.add")
    public LikesAddQuery add(final UserActor actor) {
        return new LikesAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("likes.delete")
    public LikesDeleteQuery delete(final UserActor actor, final Type type, final Integer itemId) {
        return new LikesDeleteQuery(this.getClient(), actor, type, itemId);
    }
    
    @ApiMethod("likes.delete")
    public LikesDeleteQuery delete(final UserActor actor) {
        return new LikesDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQueryWithExtended getListExtended(final UserActor actor, final Type type) {
        return new LikesGetListQueryWithExtended(this.getClient(), actor, type);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQueryWithExtended getListExtended(final ServiceActor actor, final Type type) {
        return new LikesGetListQueryWithExtended(this.getClient(), actor, type);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQuery getList(final UserActor actor, final Type type) {
        return new LikesGetListQuery(this.getClient(), actor, type);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQuery getList(final UserActor actor) {
        return new LikesGetListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQuery getList(final ServiceActor actor, final Type type) {
        return new LikesGetListQuery(this.getClient(), actor, type);
    }
    
    @ApiMethod("likes.getList")
    public LikesGetListQuery getList(final ServiceActor actor) {
        return new LikesGetListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("likes.isLiked")
    public LikesIsLikedQuery isLiked(final UserActor actor, final Type type, final Integer itemId) {
        return new LikesIsLikedQuery(this.getClient(), actor, type, itemId);
    }
    
    @ApiMethod("likes.isLiked")
    public LikesIsLikedQuery isLiked(final UserActor actor) {
        return new LikesIsLikedQuery(this.getClient(), actor);
    }
}
