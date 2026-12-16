// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsGetUploadURLQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards.PrettyCardsCreateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class PrettyCards extends AbstractAction
{
    public PrettyCards(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("prettyCards.create")
    public PrettyCardsCreateQuery create(final UserActor actor, final Long ownerId, final String photo, final String title, final String link) {
        return new PrettyCardsCreateQuery(this.getClient(), actor, ownerId, photo, title, link);
    }
    
    @ApiMethod("prettyCards.create")
    public PrettyCardsCreateQuery create(final UserActor actor) {
        return new PrettyCardsCreateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("prettyCards.delete")
    public PrettyCardsDeleteQuery delete(final UserActor actor, final Long ownerId, final Integer cardId) {
        return new PrettyCardsDeleteQuery(this.getClient(), actor, ownerId, cardId);
    }
    
    @ApiMethod("prettyCards.delete")
    public PrettyCardsDeleteQuery delete(final UserActor actor) {
        return new PrettyCardsDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("prettyCards.edit")
    public PrettyCardsEditQuery edit(final UserActor actor, final Long ownerId, final Integer cardId) {
        return new PrettyCardsEditQuery(this.getClient(), actor, ownerId, cardId);
    }
    
    @ApiMethod("prettyCards.edit")
    public PrettyCardsEditQuery edit(final UserActor actor) {
        return new PrettyCardsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("prettyCards.get")
    public PrettyCardsGetQuery get(final UserActor actor, final Long ownerId) {
        return new PrettyCardsGetQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("prettyCards.get")
    public PrettyCardsGetQuery get(final UserActor actor) {
        return new PrettyCardsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("prettyCards.getById")
    public PrettyCardsGetByIdQuery getById(final UserActor actor, final Long ownerId, final Integer... cardIds) {
        return new PrettyCardsGetByIdQuery(this.getClient(), actor, ownerId, cardIds);
    }
    
    @ApiMethod("prettyCards.getById")
    public PrettyCardsGetByIdQuery getById(final UserActor actor, final Long ownerId, final List<Integer> cardIds) {
        return new PrettyCardsGetByIdQuery(this.getClient(), actor, ownerId, cardIds);
    }
    
    @ApiMethod("prettyCards.getById")
    public PrettyCardsGetByIdQuery getById(final UserActor actor) {
        return new PrettyCardsGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("prettyCards.getUploadURL")
    public PrettyCardsGetUploadURLQuery getUploadURL(final UserActor actor) {
        return new PrettyCardsGetUploadURLQuery(this.getClient(), actor);
    }
}
