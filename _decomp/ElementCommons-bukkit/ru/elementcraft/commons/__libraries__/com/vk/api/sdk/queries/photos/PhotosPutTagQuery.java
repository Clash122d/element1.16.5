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

public class PhotosPutTagQuery extends AbstractQueryBuilder<PhotosPutTagQuery, Integer>
{
    public PhotosPutTagQuery(final VkApiClient client, final UserActor actor, final Integer photoId, final Long userId) {
        super(client, "photos.putTag", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
        this.userId(userId);
    }
    
    public PhotosPutTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.putTag", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosPutTagQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosPutTagQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("user_id")
    public PhotosPutTagQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("x")
    public PhotosPutTagQuery x(final Number value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("x", new Number[] { value });
    }
    
    @ApiParam("y")
    public PhotosPutTagQuery y(final Number value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("y", new Number[] { value });
    }
    
    @ApiParam("x2")
    public PhotosPutTagQuery x2(final Number value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("x2", new Number[] { value });
    }
    
    @ApiParam("y2")
    public PhotosPutTagQuery y2(final Number value) {
        return ((AbstractQueryBuilder<PhotosPutTagQuery, R>)this).unsafeParam("y2", new Number[] { value });
    }
    
    @Override
    protected PhotosPutTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "user_id", "access_token");
    }
}
