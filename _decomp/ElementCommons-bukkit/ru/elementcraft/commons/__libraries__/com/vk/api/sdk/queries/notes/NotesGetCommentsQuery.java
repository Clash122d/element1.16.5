// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesGetCommentsQuery extends AbstractQueryBuilder<NotesGetCommentsQuery, GetCommentsResponse>
{
    public NotesGetCommentsQuery(final VkApiClient client, final UserActor actor, final Integer noteId) {
        super(client, "notes.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.noteId(noteId);
    }
    
    public NotesGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("note_id")
    public NotesGetCommentsQuery noteId(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetCommentsQuery, R>)this).unsafeParam("note_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public NotesGetCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NotesGetCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("sort")
    public NotesGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<NotesGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public NotesGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public NotesGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected NotesGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("note_id", "access_token");
    }
}
