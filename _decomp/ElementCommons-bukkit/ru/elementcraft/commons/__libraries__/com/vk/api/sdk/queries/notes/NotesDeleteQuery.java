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

public class NotesDeleteQuery extends AbstractQueryBuilder<NotesDeleteQuery, OkResponse>
{
    public NotesDeleteQuery(final VkApiClient client, final UserActor actor, final Integer noteId) {
        super(client, "notes.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.noteId(noteId);
    }
    
    public NotesDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("note_id")
    public NotesDeleteQuery noteId(final Integer value) {
        return ((AbstractQueryBuilder<NotesDeleteQuery, R>)this).unsafeParam("note_id", (int)value);
    }
    
    @Override
    protected NotesDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("note_id", "access_token");
    }
}
