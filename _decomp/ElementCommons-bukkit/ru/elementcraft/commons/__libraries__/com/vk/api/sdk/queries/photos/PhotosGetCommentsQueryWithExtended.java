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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetCommentsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetCommentsQueryWithExtended extends AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, GetCommentsExtendedResponse>
{
    public PhotosGetCommentsQueryWithExtended(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public PhotosGetCommentsQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosGetCommentsQueryWithExtended photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public PhotosGetCommentsQueryWithExtended needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public PhotosGetCommentsQueryWithExtended startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public PhotosGetCommentsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetCommentsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public PhotosGetCommentsQueryWithExtended sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("access_key")
    public PhotosGetCommentsQueryWithExtended accessKey(final String value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("extended")
    protected PhotosGetCommentsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public PhotosGetCommentsQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public PhotosGetCommentsQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<PhotosGetCommentsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected PhotosGetCommentsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
