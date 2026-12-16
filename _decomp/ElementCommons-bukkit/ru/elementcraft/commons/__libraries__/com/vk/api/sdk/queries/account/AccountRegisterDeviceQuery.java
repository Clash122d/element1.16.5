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

public class AccountRegisterDeviceQuery extends AbstractQueryBuilder<AccountRegisterDeviceQuery, OkResponse>
{
    public AccountRegisterDeviceQuery(final VkApiClient client, final UserActor actor, final String token, final String deviceId) {
        super(client, "account.registerDevice", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.token(token);
        this.deviceId(deviceId);
    }
    
    public AccountRegisterDeviceQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.registerDevice", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("token")
    public AccountRegisterDeviceQuery token(final String value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("token", value);
    }
    
    @ApiParam("device_model")
    public AccountRegisterDeviceQuery deviceModel(final String value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("device_model", value);
    }
    
    @ApiParam("device_year")
    public AccountRegisterDeviceQuery deviceYear(final Integer value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("device_year", (int)value);
    }
    
    @ApiParam("device_id")
    public AccountRegisterDeviceQuery deviceId(final String value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("device_id", value);
    }
    
    @ApiParam("system_version")
    public AccountRegisterDeviceQuery systemVersion(final String value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("system_version", value);
    }
    
    @ApiParam("settings")
    public AccountRegisterDeviceQuery settings(final String value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("settings", value);
    }
    
    @ApiParam("sandbox")
    public AccountRegisterDeviceQuery sandbox(final Boolean value) {
        return ((AbstractQueryBuilder<AccountRegisterDeviceQuery, R>)this).unsafeParam("sandbox", (boolean)value);
    }
    
    @Override
    protected AccountRegisterDeviceQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("device_id", "access_token", "token");
    }
}
