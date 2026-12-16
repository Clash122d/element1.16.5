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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosCopyQuery extends AbstractQueryBuilder<PhotosCopyQuery, Integer>
{
    public PhotosCopyQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer photoId) {
        super(client, "photos.copy", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.photoId(photoId);
    }
    
    public PhotosCopyQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.copy", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosCopyQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosCopyQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosCopyQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosCopyQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("access_key")
    public PhotosCopyQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<PhotosCopyQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @Override
    protected PhotosCopyQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "owner_id", "access_token");
    }
}
