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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.SaveResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoSaveQuery extends AbstractQueryBuilder<VideoSaveQuery, SaveResponse>
{
    public VideoSaveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name")
    public VideoSaveQuery name(final String value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("description")
    public VideoSaveQuery description(final String value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("is_private")
    public VideoSaveQuery isPrivate(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("is_private", (boolean)value);
    }
    
    @ApiParam("wallpost")
    public VideoSaveQuery wallpost(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("wallpost", (boolean)value);
    }
    
    @ApiParam("link")
    public VideoSaveQuery link(final String value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("link", value);
    }
    
    @ApiParam("group_id")
    public VideoSaveQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("album_id")
    public VideoSaveQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("no_comments")
    public VideoSaveQuery noComments(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("no_comments", (boolean)value);
    }
    
    @ApiParam("repeat")
    public VideoSaveQuery repeat(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("repeat", (boolean)value);
    }
    
    @ApiParam("compression")
    public VideoSaveQuery compression(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("compression", (boolean)value);
    }
    
    @ApiParam("ord_info")
    public VideoSaveQuery ordInfo(final String value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("ord_info", value);
    }
    
    @ApiParam("privacy_view")
    public VideoSaveQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public VideoSaveQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoSaveQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public VideoSaveQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSaveQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected VideoSaveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
