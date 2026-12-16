// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoReorderVideosQuery extends AbstractQueryBuilder<VideoReorderVideosQuery, OkResponse>
{
    public VideoReorderVideosQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer videoId) {
        super(client, "video.reorderVideos", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.videoId(videoId);
    }
    
    public VideoReorderVideosQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.reorderVideos", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("target_id")
    public VideoReorderVideosQuery targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("target_id", value);
    }
    
    @ApiParam("album_id")
    public VideoReorderVideosQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoReorderVideosQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoReorderVideosQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("before_owner_id")
    public VideoReorderVideosQuery beforeOwnerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("before_owner_id", value);
    }
    
    @ApiParam("before_video_id")
    public VideoReorderVideosQuery beforeVideoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("before_video_id", (int)value);
    }
    
    @ApiParam("after_owner_id")
    public VideoReorderVideosQuery afterOwnerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("after_owner_id", value);
    }
    
    @ApiParam("after_video_id")
    public VideoReorderVideosQuery afterVideoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderVideosQuery, R>)this).unsafeParam("after_video_id", (int)value);
    }
    
    @Override
    protected VideoReorderVideosQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
