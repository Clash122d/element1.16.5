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

public class PhotosConfirmTagQuery extends AbstractQueryBuilder<PhotosConfirmTagQuery, OkResponse>
{
    public PhotosConfirmTagQuery(final VkApiClient client, final UserActor actor, final String photoId, final Integer tagId) {
        super(client, "photos.confirmTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
        this.tagId(tagId);
    }
    
    public PhotosConfirmTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.confirmTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosConfirmTagQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosConfirmTagQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosConfirmTagQuery photoId(final String value) {
        return ((AbstractQueryBuilder<PhotosConfirmTagQuery, R>)this).unsafeParam("photo_id", value);
    }
    
    @ApiParam("tag_id")
    public PhotosConfirmTagQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosConfirmTagQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @Override
    protected PhotosConfirmTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "tag_id", "access_token");
    }
}
