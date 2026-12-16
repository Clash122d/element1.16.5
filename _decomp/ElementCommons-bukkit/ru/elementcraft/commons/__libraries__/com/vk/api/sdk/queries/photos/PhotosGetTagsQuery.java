// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetTagsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetTagsQuery extends AbstractQueryBuilder<PhotosGetTagsQuery, List<GetTagsResponse>>
{
    public PhotosGetTagsQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.getTags", Utils.buildParametrizedType(List.class, GetTagsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosGetTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getTags", Utils.buildParametrizedType(List.class, GetTagsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetTagsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetTagsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosGetTagsQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetTagsQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("access_key")
    public PhotosGetTagsQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<PhotosGetTagsQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @Override
    protected PhotosGetTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
