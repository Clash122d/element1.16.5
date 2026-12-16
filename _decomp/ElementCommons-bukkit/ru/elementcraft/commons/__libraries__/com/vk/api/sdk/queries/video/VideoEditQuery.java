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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.EditResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoEditQuery extends AbstractQueryBuilder<VideoEditQuery, EditResponse>
{
    public VideoEditQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoEditQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("name")
    public VideoEditQuery name(final String value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("desc")
    public VideoEditQuery desc(final String value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("desc", value);
    }
    
    @ApiParam("no_comments")
    public VideoEditQuery noComments(final Boolean value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("no_comments", (boolean)value);
    }
    
    @ApiParam("repeat")
    public VideoEditQuery repeat(final Boolean value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("repeat", (boolean)value);
    }
    
    @ApiParam("ord_info")
    public VideoEditQuery ordInfo(final String value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("ord_info", value);
    }
    
    @ApiParam("privacy_view")
    public VideoEditQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public VideoEditQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoEditQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoEditQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<VideoEditQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected VideoEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
