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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoEditAlbumQuery extends AbstractQueryBuilder<VideoEditAlbumQuery, OkResponse>
{
    public VideoEditAlbumQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "video.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public VideoEditAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public VideoEditAlbumQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("album_id")
    public VideoEditAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("title")
    public VideoEditAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("owner_id")
    public VideoEditAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("privacy")
    public VideoEditAlbumQuery privacy(final String... value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("privacy", value);
    }
    
    @ApiParam("privacy")
    public VideoEditAlbumQuery privacy(final List<String> value) {
        return ((AbstractQueryBuilder<VideoEditAlbumQuery, R>)this).unsafeParam("privacy", value);
    }
    
    @Override
    protected VideoEditAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
