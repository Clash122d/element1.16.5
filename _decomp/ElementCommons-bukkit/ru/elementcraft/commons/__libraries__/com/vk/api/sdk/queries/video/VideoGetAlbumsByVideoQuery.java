// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetAlbumsByVideoQuery extends AbstractQueryBuilder<VideoGetAlbumsByVideoQuery, List<Integer>>
{
    public VideoGetAlbumsByVideoQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer videoId) {
        super(client, "video.getAlbumsByVideo", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.videoId(videoId);
    }
    
    public VideoGetAlbumsByVideoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.getAlbumsByVideo", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("target_id")
    public VideoGetAlbumsByVideoQuery targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQuery, R>)this).unsafeParam("target_id", value);
    }
    
    @ApiParam("owner_id")
    public VideoGetAlbumsByVideoQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoGetAlbumsByVideoQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("extended")
    public VideoGetAlbumsByVideoQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected VideoGetAlbumsByVideoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
