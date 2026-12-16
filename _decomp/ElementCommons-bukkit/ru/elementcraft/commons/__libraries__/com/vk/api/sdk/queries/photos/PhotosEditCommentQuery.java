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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosEditCommentQuery extends AbstractQueryBuilder<PhotosEditCommentQuery, OkResponse>
{
    public PhotosEditCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "photos.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public PhotosEditCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosEditCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosEditCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public PhotosEditCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosEditCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("message")
    public PhotosEditCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<PhotosEditCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("attachments")
    public PhotosEditCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<PhotosEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public PhotosEditCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected PhotosEditCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
