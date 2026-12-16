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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetAllResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetAllQuery extends AbstractQueryBuilder<PhotosGetAllQuery, GetAllResponse>
{
    public PhotosGetAllQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getAll", GetAllResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetAllQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("extended")
    public PhotosGetAllQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public PhotosGetAllQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetAllQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("photo_sizes")
    public PhotosGetAllQuery photoSizes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("photo_sizes", (boolean)value);
    }
    
    @ApiParam("no_service_albums")
    public PhotosGetAllQuery noServiceAlbums(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("no_service_albums", (boolean)value);
    }
    
    @ApiParam("need_hidden")
    public PhotosGetAllQuery needHidden(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("need_hidden", (boolean)value);
    }
    
    @ApiParam("skip_hidden")
    public PhotosGetAllQuery skipHidden(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllQuery, R>)this).unsafeParam("skip_hidden", (boolean)value);
    }
    
    @Override
    protected PhotosGetAllQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
