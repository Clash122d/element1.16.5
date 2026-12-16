// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses.IsLikedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LikesIsLikedQuery extends AbstractQueryBuilder<LikesIsLikedQuery, IsLikedResponse>
{
    public LikesIsLikedQuery(final VkApiClient client, final UserActor actor, final Type type, final Integer itemId) {
        super(client, "likes.isLiked", IsLikedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.itemId(itemId);
    }
    
    public LikesIsLikedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "likes.isLiked", IsLikedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public LikesIsLikedQuery userId(final Long value) {
        return ((AbstractQueryBuilder<LikesIsLikedQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("type")
    public LikesIsLikedQuery type(final Type value) {
        return ((AbstractQueryBuilder<LikesIsLikedQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public LikesIsLikedQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<LikesIsLikedQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public LikesIsLikedQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<LikesIsLikedQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @Override
    protected LikesIsLikedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "type", "access_token");
    }
}
