// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses.DeleteResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PrettyCardsDeleteQuery extends AbstractQueryBuilder<PrettyCardsDeleteQuery, DeleteResponse>
{
    public PrettyCardsDeleteQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer cardId) {
        super(client, "prettyCards.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.cardId(cardId);
    }
    
    public PrettyCardsDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "prettyCards.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PrettyCardsDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PrettyCardsDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("card_id")
    public PrettyCardsDeleteQuery cardId(final Integer value) {
        return ((AbstractQueryBuilder<PrettyCardsDeleteQuery, R>)this).unsafeParam("card_id", (int)value);
    }
    
    @Override
    protected PrettyCardsDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("card_id", "owner_id", "access_token");
    }
}
