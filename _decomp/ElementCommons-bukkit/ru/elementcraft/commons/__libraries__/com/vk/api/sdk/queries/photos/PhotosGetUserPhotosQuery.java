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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetUserPhotosResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetUserPhotosQuery extends AbstractQueryBuilder<PhotosGetUserPhotosQuery, GetUserPhotosResponse>
{
    public PhotosGetUserPhotosQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getUserPhotos", GetUserPhotosResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public PhotosGetUserPhotosQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetUserPhotosQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("offset")
    public PhotosGetUserPhotosQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetUserPhotosQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetUserPhotosQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetUserPhotosQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public PhotosGetUserPhotosQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetUserPhotosQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("sort")
    public PhotosGetUserPhotosQuery sort(final String value) {
        return ((AbstractQueryBuilder<PhotosGetUserPhotosQuery, R>)this).unsafeParam("sort", value);
    }
    
    @Override
    protected PhotosGetUserPhotosQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
