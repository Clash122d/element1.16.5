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

public class VideoReorderAlbumsQuery extends AbstractQueryBuilder<VideoReorderAlbumsQuery, OkResponse>
{
    public VideoReorderAlbumsQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "video.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public VideoReorderAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoReorderAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReorderAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public VideoReorderAlbumsQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderAlbumsQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("before")
    public VideoReorderAlbumsQuery before(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderAlbumsQuery, R>)this).unsafeParam("before", (int)value);
    }
    
    @ApiParam("after")
    public VideoReorderAlbumsQuery after(final Integer value) {
        return ((AbstractQueryBuilder<VideoReorderAlbumsQuery, R>)this).unsafeParam("after", (int)value);
    }
    
    @Override
    protected VideoReorderAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
