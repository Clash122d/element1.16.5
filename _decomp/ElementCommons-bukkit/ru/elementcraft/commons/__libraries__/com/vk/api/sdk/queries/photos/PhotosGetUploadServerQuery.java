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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetUploadServerQuery extends AbstractQueryBuilder<PhotosGetUploadServerQuery, GetUploadServerResponse>
{
    public PhotosGetUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("album_id")
    public PhotosGetUploadServerQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetUploadServerQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PhotosGetUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected PhotosGetUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
