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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.responses.GetByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesGetByIdQuery extends AbstractQueryBuilder<NotesGetByIdQuery, GetByIdResponse>
{
    public NotesGetByIdQuery(final VkApiClient client, final UserActor actor, final Integer noteId) {
        super(client, "notes.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.noteId(noteId);
    }
    
    public NotesGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("note_id")
    public NotesGetByIdQuery noteId(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetByIdQuery, R>)this).unsafeParam("note_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public NotesGetByIdQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NotesGetByIdQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("need_wiki")
    public NotesGetByIdQuery needWiki(final Boolean value) {
        return ((AbstractQueryBuilder<NotesGetByIdQuery, R>)this).unsafeParam("need_wiki", (boolean)value);
    }
    
    @Override
    protected NotesGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("note_id", "access_token");
    }
}
