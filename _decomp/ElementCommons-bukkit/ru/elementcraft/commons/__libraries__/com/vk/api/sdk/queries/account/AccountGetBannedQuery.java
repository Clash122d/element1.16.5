// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.GetBannedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountGetBannedQuery extends AbstractQueryBuilder<AccountGetBannedQuery, GetBannedResponse>
{
    public AccountGetBannedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public AccountGetBannedQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AccountGetBannedQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public AccountGetBannedQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AccountGetBannedQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public AccountGetBannedQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<AccountGetBannedQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public AccountGetBannedQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<AccountGetBannedQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AccountGetBannedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
