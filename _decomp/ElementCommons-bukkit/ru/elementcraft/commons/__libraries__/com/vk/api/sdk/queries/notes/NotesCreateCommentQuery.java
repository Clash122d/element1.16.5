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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesCreateCommentQuery extends AbstractQueryBuilder<NotesCreateCommentQuery, Integer>
{
    public NotesCreateCommentQuery(final VkApiClient client, final UserActor actor, final Integer noteId, final String message) {
        super(client, "notes.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.noteId(noteId);
        this.message(message);
    }
    
    public NotesCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("note_id")
    public NotesCreateCommentQuery noteId(final Integer value) {
        return ((AbstractQueryBuilder<NotesCreateCommentQuery, R>)this).unsafeParam("note_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public NotesCreateCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NotesCreateCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("reply_to")
    public NotesCreateCommentQuery replyTo(final Integer value) {
        return ((AbstractQueryBuilder<NotesCreateCommentQuery, R>)this).unsafeParam("reply_to", (int)value);
    }
    
    @ApiParam("message")
    public NotesCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<NotesCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("guid")
    public NotesCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<NotesCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @Override
    protected NotesCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("note_id", "message", "access_token");
    }
}
