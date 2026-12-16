// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.likes;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.GetListFriendsOnly;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.GetListFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses.GetListResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LikesGetListQuery extends AbstractQueryBuilder<LikesGetListQuery, GetListResponse>
{
    public LikesGetListQuery(final VkApiClient client, final ServiceActor actor, final Type type) {
        super(client, "likes.getList", GetListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.type(type);
    }
    
    public LikesGetListQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "likes.getList", GetListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public LikesGetListQuery(final VkApiClient client, final UserActor actor, final Type type) {
        super(client, "likes.getList", GetListResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
    }
    
    public LikesGetListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "likes.getList", GetListResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public LikesGetListQuery type(final Type value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public LikesGetListQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public LikesGetListQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("page_url")
    public LikesGetListQuery pageUrl(final String value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("page_url", value);
    }
    
    @ApiParam("filter")
    public LikesGetListQuery filter(final GetListFilter value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("friends_only")
    public LikesGetListQuery friendsOnly(final GetListFriendsOnly value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("friends_only", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public LikesGetListQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public LikesGetListQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public LikesGetListQuery count(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("skip_own")
    public LikesGetListQuery skipOwn(final Boolean value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("skip_own", (boolean)value);
    }
    
    @ApiParam("fields")
    public LikesGetListQuery fields(final String... value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public LikesGetListQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<LikesGetListQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected LikesGetListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
