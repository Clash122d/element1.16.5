// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.SetInfoName;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountSetInfoQuery extends AbstractQueryBuilder<AccountSetInfoQuery, OkResponse>
{
    public AccountSetInfoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.setInfo", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name")
    public AccountSetInfoQuery name(final SetInfoName value) {
        return ((AbstractQueryBuilder<AccountSetInfoQuery, R>)this).unsafeParam("name", (EnumParam)value);
    }
    
    @ApiParam("value")
    public AccountSetInfoQuery value(final String value) {
        return ((AbstractQueryBuilder<AccountSetInfoQuery, R>)this).unsafeParam("value", value);
    }
    
    @Override
    protected AccountSetInfoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
