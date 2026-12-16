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

public class VideoDeleteAlbumQuery extends AbstractQueryBuilder<VideoDeleteAlbumQuery, OkResponse>
{
    public VideoDeleteAlbumQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "video.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public VideoDeleteAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public VideoDeleteAlbumQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoDeleteAlbumQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("album_id")
    public VideoDeleteAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoDeleteAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoDeleteAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoDeleteAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected VideoDeleteAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
