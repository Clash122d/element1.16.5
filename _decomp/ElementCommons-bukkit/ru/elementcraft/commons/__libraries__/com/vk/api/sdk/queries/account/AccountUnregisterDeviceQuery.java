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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountUnregisterDeviceQuery extends AbstractQueryBuilder<AccountUnregisterDeviceQuery, OkResponse>
{
    public AccountUnregisterDeviceQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.unregisterDevice", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("device_id")
    public AccountUnregisterDeviceQuery deviceId(final String value) {
        return ((AbstractQueryBuilder<AccountUnregisterDeviceQuery, R>)this).unsafeParam("device_id", value);
    }
    
    @ApiParam("sandbox")
    public AccountUnregisterDeviceQuery sandbox(final Boolean value) {
        return ((AbstractQueryBuilder<AccountUnregisterDeviceQuery, R>)this).unsafeParam("sandbox", (boolean)value);
    }
    
    @Override
    protected AccountUnregisterDeviceQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
