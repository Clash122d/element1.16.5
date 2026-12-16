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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.StartStreamingResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoStartStreamingQuery extends AbstractQueryBuilder<VideoStartStreamingQuery, StartStreamingResponse>
{
    public VideoStartStreamingQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.startStreaming", StartStreamingResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("video_id")
    public VideoStartStreamingQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("name")
    public VideoStartStreamingQuery name(final String value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("description")
    public VideoStartStreamingQuery description(final String value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("wallpost")
    public VideoStartStreamingQuery wallpost(final Boolean value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("wallpost", (boolean)value);
    }
    
    @ApiParam("group_id")
    public VideoStartStreamingQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("no_comments")
    public VideoStartStreamingQuery noComments(final Boolean value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("no_comments", (boolean)value);
    }
    
    @ApiParam("category_id")
    public VideoStartStreamingQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("publish")
    public VideoStartStreamingQuery publish(final Boolean value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("publish", (boolean)value);
    }
    
    @ApiParam("privacy_view")
    public VideoStartStreamingQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public VideoStartStreamingQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoStartStreamingQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoStartStreamingQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<VideoStartStreamingQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected VideoStartStreamingQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
