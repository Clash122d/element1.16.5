// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.GetSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesGetQuery extends AbstractQueryBuilder<NotesGetQuery, GetResponse>
{
    public NotesGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public NotesGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("offset")
    public NotesGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public NotesGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public NotesGetQuery sort(final GetSort value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("note_ids")
    public NotesGetQuery noteIds(final Integer... value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("note_ids", value);
    }
    
    @ApiParam("note_ids")
    public NotesGetQuery noteIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<NotesGetQuery, R>)this).unsafeParam("note_ids", value);
    }
    
    @Override
    protected NotesGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
