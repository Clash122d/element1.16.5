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

public class NotesEditCommentQuery extends AbstractQueryBuilder<NotesEditCommentQuery, OkResponse>
{
    public NotesEditCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId, final String message) {
        super(client, "notes.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
        this.message(message);
    }
    
    public NotesEditCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("comment_id")
    public NotesEditCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<NotesEditCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public NotesEditCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NotesEditCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("message")
    public NotesEditCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<NotesEditCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @Override
    protected NotesEditCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("message", "comment_id", "access_token");
    }
}
