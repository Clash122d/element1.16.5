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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PrettyCardsGetQuery extends AbstractQueryBuilder<PrettyCardsGetQuery, GetResponse>
{
    public PrettyCardsGetQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "prettyCards.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public PrettyCardsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "prettyCards.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PrettyCardsGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PrettyCardsGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public PrettyCardsGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PrettyCardsGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PrettyCardsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PrettyCardsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected PrettyCardsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
