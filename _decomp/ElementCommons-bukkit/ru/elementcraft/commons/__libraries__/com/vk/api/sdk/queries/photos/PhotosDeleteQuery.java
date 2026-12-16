// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosDeleteQuery extends AbstractQueryBuilder<PhotosDeleteQuery, OkResponse>
{
    public PhotosDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosDeleteQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosDeleteQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("photos")
    public PhotosDeleteQuery photos(final String... value) {
        return ((AbstractQueryBuilder<PhotosDeleteQuery, R>)this).unsafeParam("photos", value);
    }
    
    @ApiParam("photos")
    public PhotosDeleteQuery photos(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosDeleteQuery, R>)this).unsafeParam("photos", value);
    }
    
    @Override
    protected PhotosDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
