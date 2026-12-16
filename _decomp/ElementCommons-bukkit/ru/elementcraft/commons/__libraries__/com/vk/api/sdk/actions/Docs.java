// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsSaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetWallUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetTypesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetMessagesUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs.DocsAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Docs extends AbstractAction
{
    public Docs(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("docs.add")
    public DocsAddQuery add(final UserActor actor, final Long ownerId, final Integer docId) {
        return new DocsAddQuery(this.getClient(), actor, ownerId, docId);
    }
    
    @ApiMethod("docs.add")
    public DocsAddQuery add(final UserActor actor) {
        return new DocsAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.delete")
    public DocsDeleteQuery delete(final UserActor actor, final Long ownerId, final Integer docId) {
        return new DocsDeleteQuery(this.getClient(), actor, ownerId, docId);
    }
    
    @ApiMethod("docs.delete")
    public DocsDeleteQuery delete(final UserActor actor) {
        return new DocsDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.edit")
    public DocsEditQuery edit(final UserActor actor, final Integer docId, final String title) {
        return new DocsEditQuery(this.getClient(), actor, docId, title);
    }
    
    @ApiMethod("docs.edit")
    public DocsEditQuery edit(final UserActor actor) {
        return new DocsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.get")
    public DocsGetQuery get(final UserActor actor) {
        return new DocsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final UserActor actor, final String... docs) {
        return new DocsGetByIdQuery(this.getClient(), actor, docs);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final UserActor actor, final List<String> docs) {
        return new DocsGetByIdQuery(this.getClient(), actor, docs);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final UserActor actor) {
        return new DocsGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final GroupActor actor, final String... docs) {
        return new DocsGetByIdQuery(this.getClient(), actor, docs);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final GroupActor actor, final List<String> docs) {
        return new DocsGetByIdQuery(this.getClient(), actor, docs);
    }
    
    @ApiMethod("docs.getById")
    public DocsGetByIdQuery getById(final GroupActor actor) {
        return new DocsGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getMessagesUploadServer")
    public DocsGetMessagesUploadServerQuery getMessagesUploadServer(final UserActor actor) {
        return new DocsGetMessagesUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getMessagesUploadServer")
    public DocsGetMessagesUploadServerQuery getMessagesUploadServer(final GroupActor actor) {
        return new DocsGetMessagesUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getTypes")
    public DocsGetTypesQuery getTypes(final UserActor actor) {
        return new DocsGetTypesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getUploadServer")
    public DocsGetUploadServerQuery getUploadServer(final UserActor actor) {
        return new DocsGetUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getWallUploadServer")
    public DocsGetWallUploadServerQuery getWallUploadServer(final UserActor actor) {
        return new DocsGetWallUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.getWallUploadServer")
    public DocsGetWallUploadServerQuery getWallUploadServer(final GroupActor actor) {
        return new DocsGetWallUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.restore")
    public DocsRestoreQuery restore(final UserActor actor, final Long ownerId, final Integer docId) {
        return new DocsRestoreQuery(this.getClient(), actor, ownerId, docId);
    }
    
    @ApiMethod("docs.restore")
    public DocsRestoreQuery restore(final UserActor actor) {
        return new DocsRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.save")
    public DocsSaveQuery save(final UserActor actor, final String file) {
        return new DocsSaveQuery(this.getClient(), actor, file);
    }
    
    @ApiMethod("docs.save")
    public DocsSaveQuery save(final UserActor actor) {
        return new DocsSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.save")
    public DocsSaveQuery save(final GroupActor actor, final String file) {
        return new DocsSaveQuery(this.getClient(), actor, file);
    }
    
    @ApiMethod("docs.save")
    public DocsSaveQuery save(final GroupActor actor) {
        return new DocsSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.search")
    public DocsSearchQuery search(final UserActor actor) {
        return new DocsSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("docs.search")
    public DocsSearchQuery search(final GroupActor actor) {
        return new DocsSearchQuery(this.getClient(), actor);
    }
}
