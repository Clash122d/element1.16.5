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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetCommentsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetCommentsQueryWithExtended extends AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, GetCommentsExtendedResponse>
{
    public VideoGetCommentsQueryWithExtended(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public VideoGetCommentsQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoGetCommentsQueryWithExtended videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public VideoGetCommentsQueryWithExtended needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public VideoGetCommentsQueryWithExtended startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public VideoGetCommentsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public VideoGetCommentsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public VideoGetCommentsQueryWithExtended sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("extended")
    protected VideoGetCommentsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("comment_id")
    public VideoGetCommentsQueryWithExtended commentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("thread_items_count")
    public VideoGetCommentsQueryWithExtended threadItemsCount(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("thread_items_count", (int)value);
    }
    
    @ApiParam("fields")
    public VideoGetCommentsQueryWithExtended fields(final String... value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public VideoGetCommentsQueryWithExtended fields(final List<String> value) {
        return ((AbstractQueryBuilder<VideoGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected VideoGetCommentsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
