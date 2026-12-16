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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetWallUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetWallUploadServerQuery extends AbstractQueryBuilder<PhotosGetWallUploadServerQuery, GetWallUploadServerResponse>
{
    public PhotosGetWallUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getWallUploadServer", GetWallUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PhotosGetWallUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetWallUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected PhotosGetWallUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
