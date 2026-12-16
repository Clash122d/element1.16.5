// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesDeleteCommentQuery extends AbstractQueryBuilder<NotesDeleteCommentQuery, OkResponse>
{
    public NotesDeleteCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "notes.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public NotesDeleteCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("comment_id")
    public NotesDeleteCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<NotesDeleteCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public NotesDeleteCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NotesDeleteCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected NotesDeleteCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
