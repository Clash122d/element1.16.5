// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoRestoreCommentQuery extends AbstractQueryBuilder<VideoRestoreCommentQuery, BoolResponse>
{
    public VideoRestoreCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "video.restoreComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public VideoRestoreCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.restoreComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoRestoreCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoRestoreCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public VideoRestoreCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoRestoreCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @Override
    protected VideoRestoreCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
