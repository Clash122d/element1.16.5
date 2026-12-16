// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetCommentsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetCommentsQueryWithExtended extends AbstractQueryBuilder<WallGetCommentsQueryWithExtended, GetCommentsExtendedResponse>
{
    public WallGetCommentsQueryWithExtended(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public WallGetCommentsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "wall.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public WallGetCommentsQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallGetCommentsQueryWithExtended postId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public WallGetCommentsQueryWithExtended needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public WallGetCommentsQueryWithExtended startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public WallGetCommentsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WallGetCommentsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public WallGetCommentsQueryWithExtended sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("preview_length")
    public WallGetCommentsQueryWithExtended previewLength(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    protected WallGetCommentsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("comment_id")
    public WallGetCommentsQueryWithExtended commentId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("thread_items_count")
    public WallGetCommentsQueryWithExtended threadItemsCount(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("thread_items_count", (int)value);
    }
    
    @ApiParam("fields")
    public WallGetCommentsQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetCommentsQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetCommentsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
