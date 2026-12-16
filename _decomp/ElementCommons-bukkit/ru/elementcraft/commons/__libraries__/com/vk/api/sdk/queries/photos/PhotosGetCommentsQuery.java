// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetCommentsQuery extends AbstractQueryBuilder<PhotosGetCommentsQuery, GetCommentsResponse>
{
    public PhotosGetCommentsQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosGetCommentsQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public PhotosGetCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public PhotosGetCommentsQuery startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public PhotosGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public PhotosGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("access_key")
    public PhotosGetCommentsQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("extended")
    public PhotosGetCommentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public PhotosGetCommentsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public PhotosGetCommentsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected PhotosGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
