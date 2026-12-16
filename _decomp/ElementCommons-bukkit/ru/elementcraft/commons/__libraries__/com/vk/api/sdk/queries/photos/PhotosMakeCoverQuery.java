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

public class PhotosMakeCoverQuery extends AbstractQueryBuilder<PhotosMakeCoverQuery, OkResponse>
{
    public PhotosMakeCoverQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.makeCover", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosMakeCoverQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.makeCover", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosMakeCoverQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosMakeCoverQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosMakeCoverQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosMakeCoverQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("album_id")
    public PhotosMakeCoverQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosMakeCoverQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @Override
    protected PhotosMakeCoverQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
