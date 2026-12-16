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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotesAddQuery extends AbstractQueryBuilder<NotesAddQuery, Integer>
{
    public NotesAddQuery(final VkApiClient client, final UserActor actor, final String title, final String text) {
        super(client, "notes.add", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.title(title);
        this.text(text);
    }
    
    public NotesAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notes.add", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("title")
    public NotesAddQuery title(final String value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("text")
    public NotesAddQuery text(final String value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("privacy_view")
    public NotesAddQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public NotesAddQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public NotesAddQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public NotesAddQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<NotesAddQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected NotesAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("text", "title", "access_token");
    }
}
