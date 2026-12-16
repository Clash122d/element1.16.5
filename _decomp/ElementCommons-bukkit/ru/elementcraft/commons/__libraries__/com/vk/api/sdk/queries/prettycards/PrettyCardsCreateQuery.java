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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses.CreateResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PrettyCardsCreateQuery extends AbstractQueryBuilder<PrettyCardsCreateQuery, CreateResponse>
{
    public PrettyCardsCreateQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final String photo, final String title, final String link) {
        super(client, "prettyCards.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.photo(photo);
        this.title(title);
        this.link(link);
    }
    
    public PrettyCardsCreateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "prettyCards.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PrettyCardsCreateQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo")
    public PrettyCardsCreateQuery photo(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("title")
    public PrettyCardsCreateQuery title(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("link")
    public PrettyCardsCreateQuery link(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("link", value);
    }
    
    @ApiParam("price")
    public PrettyCardsCreateQuery price(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("price", value);
    }
    
    @ApiParam("price_old")
    public PrettyCardsCreateQuery priceOld(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("price_old", value);
    }
    
    @ApiParam("button")
    public PrettyCardsCreateQuery button(final String value) {
        return ((AbstractQueryBuilder<PrettyCardsCreateQuery, R>)this).unsafeParam("button", value);
    }
    
    @Override
    protected PrettyCardsCreateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo", "title", "owner_id", "link", "access_token");
    }
}
