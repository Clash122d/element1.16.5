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

public class PhotosRemoveTagQuery extends AbstractQueryBuilder<PhotosRemoveTagQuery, OkResponse>
{
    public PhotosRemoveTagQuery(final VkApiClient client, final UserActor actor, final Integer photoId, final Integer tagId) {
        super(client, "photos.removeTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
        this.tagId(tagId);
    }
    
    public PhotosRemoveTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.removeTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosRemoveTagQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosRemoveTagQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosRemoveTagQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosRemoveTagQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("tag_id")
    public PhotosRemoveTagQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosRemoveTagQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @Override
    protected PhotosRemoveTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "tag_id", "access_token");
    }
}
