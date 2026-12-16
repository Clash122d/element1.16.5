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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetCommentsQuery extends AbstractQueryBuilder<WallGetCommentsQuery, GetCommentsResponse>
{
    public WallGetCommentsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WallGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallGetCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallGetCommentsQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public WallGetCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public WallGetCommentsQuery startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public WallGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WallGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public WallGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("preview_length")
    public WallGetCommentsQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    public WallGetCommentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("comment_id")
    public WallGetCommentsQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("thread_items_count")
    public WallGetCommentsQuery threadItemsCount(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("thread_items_count", (int)value);
    }
    
    @ApiParam("fields")
    public WallGetCommentsQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetCommentsQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
