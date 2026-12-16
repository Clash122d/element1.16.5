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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoDeleteCommentQuery extends AbstractQueryBuilder<VideoDeleteCommentQuery, OkResponse>
{
    public VideoDeleteCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "video.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public VideoDeleteCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoDeleteCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoDeleteCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public VideoDeleteCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoDeleteCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @Override
    protected VideoDeleteCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
