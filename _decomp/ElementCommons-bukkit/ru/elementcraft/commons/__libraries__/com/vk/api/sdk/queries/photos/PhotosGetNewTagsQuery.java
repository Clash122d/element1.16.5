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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetNewTagsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetNewTagsQuery extends AbstractQueryBuilder<PhotosGetNewTagsQuery, GetNewTagsResponse>
{
    public PhotosGetNewTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getNewTags", GetNewTagsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public PhotosGetNewTagsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetNewTagsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetNewTagsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetNewTagsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected PhotosGetNewTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
