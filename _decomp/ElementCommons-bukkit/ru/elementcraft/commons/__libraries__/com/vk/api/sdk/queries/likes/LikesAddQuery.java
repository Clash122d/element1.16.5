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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses.AddResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LikesAddQuery extends AbstractQueryBuilder<LikesAddQuery, AddResponse>
{
    public LikesAddQuery(final VkApiClient client, final UserActor actor, final Type type, final Integer itemId) {
        super(client, "likes.add", AddResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.itemId(itemId);
    }
    
    public LikesAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "likes.add", AddResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public LikesAddQuery type(final Type value) {
        return ((AbstractQueryBuilder<LikesAddQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public LikesAddQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<LikesAddQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public LikesAddQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<LikesAddQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("access_key")
    public LikesAddQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<LikesAddQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("from_group")
    public LikesAddQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<LikesAddQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @Override
    protected LikesAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "type", "access_token");
    }
}
