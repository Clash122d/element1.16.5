// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosCreateCommentQuery extends AbstractQueryBuilder<PhotosCreateCommentQuery, Integer>
{
    public PhotosCreateCommentQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosCreateCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosCreateCommentQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("message")
    public PhotosCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("from_group")
    public PhotosCreateCommentQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("reply_to_comment")
    public PhotosCreateCommentQuery replyToComment(final Integer value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("reply_to_comment", (int)value);
    }
    
    @ApiParam("sticker_id")
    public PhotosCreateCommentQuery stickerId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("access_key")
    public PhotosCreateCommentQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("guid")
    public PhotosCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("attachments")
    public PhotosCreateCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public PhotosCreateCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected PhotosCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
