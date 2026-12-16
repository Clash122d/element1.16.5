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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetAlbumByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetAlbumByIdQuery extends AbstractQueryBuilder<VideoGetAlbumByIdQuery, GetAlbumByIdResponse>
{
    public VideoGetAlbumByIdQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "video.getAlbumById", GetAlbumByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public VideoGetAlbumByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.getAlbumById", GetAlbumByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoGetAlbumByIdQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumByIdQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public VideoGetAlbumByIdQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumByIdQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @Override
    protected VideoGetAlbumByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
