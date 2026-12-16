// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses.DeleteResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LikesDeleteQuery extends AbstractQueryBuilder<LikesDeleteQuery, DeleteResponse>
{
    public LikesDeleteQuery(final VkApiClient client, final UserActor actor, final Type type, final Integer itemId) {
        super(client, "likes.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.itemId(itemId);
    }
    
    public LikesDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "likes.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public LikesDeleteQuery type(final Type value) {
        return ((AbstractQueryBuilder<LikesDeleteQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public LikesDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<LikesDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public LikesDeleteQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<LikesDeleteQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("access_key")
    public LikesDeleteQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<LikesDeleteQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("from_group")
    public LikesDeleteQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<LikesDeleteQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @Override
    protected LikesDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "type", "access_token");
    }
}
