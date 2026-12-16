// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesEditQuery extends AbstractQueryBuilder<NotesEditQuery, OkResponse>
{
    public NotesEditQuery(final VkApiClient client, final UserActor actor, final Integer noteId, final String title, final String text) {
        super(client, "notes.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.noteId(noteId);
        this.title(title);
        this.text(text);
    }
    
    public NotesEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("note_id")
    public NotesEditQuery noteId(final Integer value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("note_id", (int)value);
    }
    
    @ApiParam("title")
    public NotesEditQuery title(final String value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("text")
    public NotesEditQuery text(final String value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("privacy_view")
    public NotesEditQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public NotesEditQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public NotesEditQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public NotesEditQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<NotesEditQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected NotesEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("text", "note_id", "title", "access_token");
    }
}
