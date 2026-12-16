// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetCommentsQuery extends AbstractQueryBuilder<VideoGetCommentsQuery, GetCommentsResponse>
{
    public VideoGetCommentsQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoGetCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoGetCommentsQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public VideoGetCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public VideoGetCommentsQuery startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public VideoGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public VideoGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public VideoGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public VideoGetCommentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("comment_id")
    public VideoGetCommentsQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("thread_items_count")
    public VideoGetCommentsQuery threadItemsCount(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("thread_items_count", (int)value);
    }
    
    @ApiParam("fields")
    public VideoGetCommentsQuery fields(final String... value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public VideoGetCommentsQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected VideoGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
