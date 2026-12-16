// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.GetInfoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountGetInfoQuery extends AbstractQueryBuilder<AccountGetInfoQuery, GetInfoResponse>
{
    public AccountGetInfoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.getInfo", GetInfoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("fields")
    public AccountGetInfoQuery fields(final String... value) {
        return ((AbstractQueryBuilder<AccountGetInfoQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public AccountGetInfoQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<AccountGetInfoQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AccountGetInfoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
