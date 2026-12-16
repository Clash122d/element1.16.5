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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosRestoreCommentQuery extends AbstractQueryBuilder<PhotosRestoreCommentQuery, BoolResponse>
{
    public PhotosRestoreCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "photos.restoreComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public PhotosRestoreCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.restoreComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosRestoreCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosRestoreCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public PhotosRestoreCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosRestoreCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @Override
    protected PhotosRestoreCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
