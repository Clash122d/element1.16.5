// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoAddToAlbumQuery extends AbstractQueryBuilder<VideoAddToAlbumQuery, List<Integer>>
{
    public VideoAddToAlbumQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer videoId) {
        super(client, "video.addToAlbum", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.videoId(videoId);
    }
    
    public VideoAddToAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.addToAlbum", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("target_id")
    public VideoAddToAlbumQuery targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("target_id", value);
    }
    
    @ApiParam("album_id")
    public VideoAddToAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoAddToAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoAddToAlbumQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("album_ids")
    public VideoAddToAlbumQuery albumIds(final Integer... value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @ApiParam("album_ids")
    public VideoAddToAlbumQuery albumIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<VideoAddToAlbumQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @Override
    protected VideoAddToAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
