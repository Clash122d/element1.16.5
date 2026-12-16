// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoCreateCommentQuery extends AbstractQueryBuilder<VideoCreateCommentQuery, Integer>
{
    public VideoCreateCommentQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoCreateCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoCreateCommentQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("message")
    public VideoCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("from_group")
    public VideoCreateCommentQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("reply_to_comment")
    public VideoCreateCommentQuery replyToComment(final Integer value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("reply_to_comment", (int)value);
    }
    
    @ApiParam("sticker_id")
    public VideoCreateCommentQuery stickerId(final Integer value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("guid")
    public VideoCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("track_code")
    public VideoCreateCommentQuery trackCode(final String value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("track_code", value);
    }
    
    @ApiParam("attachments")
    public VideoCreateCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public VideoCreateCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<VideoCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected VideoCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
