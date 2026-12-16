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

public class PhotosReorderAlbumsQuery extends AbstractQueryBuilder<PhotosReorderAlbumsQuery, OkResponse>
{
    public PhotosReorderAlbumsQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "photos.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public PhotosReorderAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.reorderAlbums", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosReorderAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosReorderAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public PhotosReorderAlbumsQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderAlbumsQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("before")
    public PhotosReorderAlbumsQuery before(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderAlbumsQuery, R>)this).unsafeParam("before", (int)value);
    }
    
    @ApiParam("after")
    public PhotosReorderAlbumsQuery after(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderAlbumsQuery, R>)this).unsafeParam("after", (int)value);
    }
    
    @Override
    protected PhotosReorderAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
