// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.prettycards;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses.GetByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PrettyCardsGetByIdQuery extends AbstractQueryBuilder<PrettyCardsGetByIdQuery, List<GetByIdResponse>>
{
    public PrettyCardsGetByIdQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer... cardIds) {
        super(client, "prettyCards.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.cardIds(cardIds);
    }
    
    public PrettyCardsGetByIdQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final List<Integer> cardIds) {
        super(client, "prettyCards.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.cardIds(cardIds);
    }
    
    public PrettyCardsGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "prettyCards.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PrettyCardsGetByIdQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PrettyCardsGetByIdQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("card_ids")
    public PrettyCardsGetByIdQuery cardIds(final Integer... value) {
        return ((AbstractQueryBuilder<PrettyCardsGetByIdQuery, R>)this).unsafeParam("card_ids", value);
    }
    
    @ApiParam("card_ids")
    public PrettyCardsGetByIdQuery cardIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<PrettyCardsGetByIdQuery, R>)this).unsafeParam("card_ids", value);
    }
    
    @Override
    protected PrettyCardsGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("card_ids", "owner_id", "access_token");
    }
}
