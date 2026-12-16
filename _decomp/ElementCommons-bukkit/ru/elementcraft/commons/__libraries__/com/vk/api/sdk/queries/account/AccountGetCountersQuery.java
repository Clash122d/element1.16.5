// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.CountersFilter;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.GetCountersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountGetCountersQuery extends AbstractQueryBuilder<AccountGetCountersQuery, GetCountersResponse>
{
    public AccountGetCountersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.getCounters", GetCountersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("filter")
    public AccountGetCountersQuery filter(final CountersFilter... value) {
        return ((AbstractQueryBuilder<AccountGetCountersQuery, R>)this).unsafeParam("filter", (EnumParam[])value);
    }
    
    @ApiParam("filter")
    public AccountGetCountersQuery filter(final List<CountersFilter> value) {
        return ((AbstractQueryBuilder<AccountGetCountersQuery, R>)this).unsafeParam("filter", value);
    }
    
    @Override
    protected AccountGetCountersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
