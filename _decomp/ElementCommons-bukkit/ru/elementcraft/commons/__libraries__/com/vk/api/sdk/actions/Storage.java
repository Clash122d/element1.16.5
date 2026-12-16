// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage.StorageSetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage.StorageGetKeysQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage.StorageGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Storage extends AbstractAction
{
    public Storage(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("storage.get")
    public StorageGetQuery get(final UserActor actor) {
        return new StorageGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.get")
    public StorageGetQuery get(final GroupActor actor) {
        return new StorageGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.get")
    public StorageGetQuery get(final ServiceActor actor) {
        return new StorageGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.getKeys")
    public StorageGetKeysQuery getKeys(final UserActor actor) {
        return new StorageGetKeysQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.getKeys")
    public StorageGetKeysQuery getKeys(final GroupActor actor) {
        return new StorageGetKeysQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.getKeys")
    public StorageGetKeysQuery getKeys(final ServiceActor actor) {
        return new StorageGetKeysQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final UserActor actor, final String key) {
        return new StorageSetQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final UserActor actor) {
        return new StorageSetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final GroupActor actor, final String key) {
        return new StorageSetQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final GroupActor actor) {
        return new StorageSetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final ServiceActor actor, final String key) {
        return new StorageSetQuery(this.getClient(), actor, key);
    }
    
    @ApiMethod("storage.set")
    public StorageSetQuery set(final ServiceActor actor) {
        return new StorageSetQuery(this.getClient(), actor);
    }
}
