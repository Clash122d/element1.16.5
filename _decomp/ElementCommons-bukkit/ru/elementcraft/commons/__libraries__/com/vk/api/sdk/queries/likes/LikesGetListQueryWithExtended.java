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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses.GetListExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LikesGetListQueryWithExtended extends AbstractQueryBuilder<LikesGetListQueryWithExtended, GetListExtendedResponse>
{
    public LikesGetListQueryWithExtended(final VkApiClient client, final ServiceActor actor, final Type type) {
        super(client, "likes.getList", GetListExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.type(type);
        this.extended(true);
    }
    
    public LikesGetListQueryWithExtended(final VkApiClient client, final UserActor actor, final Type type) {
        super(client, "likes.getList", GetListExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.extended(true);
    }
    
    @ApiParam("type")
    public LikesGetListQueryWithExtended type(final Type value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public LikesGetListQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public LikesGetListQueryWithExtended itemId(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("page_url")
    public LikesGetListQueryWithExtended pageUrl(final String value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("page_url", value);
    }
    
    @ApiParam("filter")
    public LikesGetListQueryWithExtended filter(final GetListFilter value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("friends_only")
    public LikesGetListQueryWithExtended friendsOnly(final GetListFriendsOnly value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("friends_only", (EnumParam)value);
    }
    
    @ApiParam("extended")
    protected LikesGetListQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public LikesGetListQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public LikesGetListQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("skip_own")
    public LikesGetListQueryWithExtended skipOwn(final Boolean value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("skip_own", (boolean)value);
    }
    
    @ApiParam("fields")
    public LikesGetListQueryWithExtended fields(final String... value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public LikesGetListQueryWithExtended fields(final List<String> value) {
        return ((AbstractQueryBuilder<LikesGetListQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected LikesGetListQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
