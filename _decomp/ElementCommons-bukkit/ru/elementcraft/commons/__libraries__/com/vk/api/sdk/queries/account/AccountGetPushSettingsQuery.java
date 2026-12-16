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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.GetPushSettingsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountGetPushSettingsQuery extends AbstractQueryBuilder<AccountGetPushSettingsQuery, GetPushSettingsResponse>
{
    public AccountGetPushSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.getPushSettings", GetPushSettingsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("device_id")
    public AccountGetPushSettingsQuery deviceId(final String value) {
        return ((AbstractQueryBuilder<AccountGetPushSettingsQuery, R>)this).unsafeParam("device_id", value);
    }
    
    @Override
    protected AccountGetPushSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
