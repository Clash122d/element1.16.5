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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses.EditResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PrettyCardsEditQuery extends AbstractQueryBuilder<PrettyCardsEditQuery, EditResponse>
{
    public PrettyCardsEditQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer cardId) {
        super(client, "prettyCards.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.cardId(cardId);
    }
    
    public PrettyCardsEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "prettyCards.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PrettyCardsEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("card_id")
    public PrettyCardsEditQuery cardId(final Integer value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("card_id", (int)value);
    }
    
    @ApiParam("photo")
    public PrettyCardsEditQuery photo(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("title")
    public PrettyCardsEditQuery title(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("link")
    public PrettyCardsEditQuery link(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("link", value);
    }
    
    @ApiParam("price")
    public PrettyCardsEditQuery price(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("price", value);
    }
    
    @ApiParam("price_old")
    public PrettyCardsEditQuery priceOld(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("price_old", value);
    }
    
    @ApiParam("button")
    public PrettyCardsEditQuery button(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsEditQuery, R>)this).unsafeParam("button", value);
    }
    
    @Override
    protected PrettyCardsEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("card_id", "owner_id", "access_token");
    }
}
