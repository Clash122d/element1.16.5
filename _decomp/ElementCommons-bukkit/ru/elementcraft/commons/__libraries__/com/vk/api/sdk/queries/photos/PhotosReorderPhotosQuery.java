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

public class PhotosReorderPhotosQuery extends AbstractQueryBuilder<PhotosReorderPhotosQuery, OkResponse>
{
    public PhotosReorderPhotosQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.reorderPhotos", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosReorderPhotosQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.reorderPhotos", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosReorderPhotosQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosReorderPhotosQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosReorderPhotosQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderPhotosQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("before")
    public PhotosReorderPhotosQuery before(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderPhotosQuery, R>)this).unsafeParam("before", (int)value);
    }
    
    @ApiParam("after")
    public PhotosReorderPhotosQuery after(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReorderPhotosQuery, R>)this).unsafeParam("after", (int)value);
    }
    
    @Override
    protected PhotosReorderPhotosQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
