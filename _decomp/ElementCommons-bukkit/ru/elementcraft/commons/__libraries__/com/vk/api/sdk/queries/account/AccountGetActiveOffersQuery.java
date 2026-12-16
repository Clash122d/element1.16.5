// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.GetActiveOffersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountGetActiveOffersQuery extends AbstractQueryBuilder<AccountGetActiveOffersQuery, GetActiveOffersResponse>
{
    public AccountGetActiveOffersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.getActiveOffers", GetActiveOffersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public AccountGetActiveOffersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AccountGetActiveOffersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public AccountGetActiveOffersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AccountGetActiveOffersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected AccountGetActiveOffersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
