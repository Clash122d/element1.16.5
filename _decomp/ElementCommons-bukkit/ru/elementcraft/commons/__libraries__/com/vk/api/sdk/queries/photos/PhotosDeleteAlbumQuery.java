// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosDeleteAlbumQuery extends AbstractQueryBuilder<PhotosDeleteAlbumQuery, OkResponse>
{
    public PhotosDeleteAlbumQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "photos.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public PhotosDeleteAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.deleteAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("album_id")
    public PhotosDeleteAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosDeleteAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PhotosDeleteAlbumQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosDeleteAlbumQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected PhotosDeleteAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
