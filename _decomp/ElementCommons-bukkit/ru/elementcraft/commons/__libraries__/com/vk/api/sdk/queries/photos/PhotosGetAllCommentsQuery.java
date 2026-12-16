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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetAllCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetAllCommentsQuery extends AbstractQueryBuilder<PhotosGetAllCommentsQuery, GetAllCommentsResponse>
{
    public PhotosGetAllCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getAllComments", GetAllCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetAllCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetAllCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public PhotosGetAllCommentsQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAllCommentsQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public PhotosGetAllCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAllCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("offset")
    public PhotosGetAllCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAllCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetAllCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAllCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected PhotosGetAllCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
