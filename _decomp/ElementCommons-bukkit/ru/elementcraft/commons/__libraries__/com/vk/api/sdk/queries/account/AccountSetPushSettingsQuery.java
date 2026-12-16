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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountSetPushSettingsQuery extends AbstractQueryBuilder<AccountSetPushSettingsQuery, OkResponse>
{
    public AccountSetPushSettingsQuery(final VkApiClient client, final UserActor actor, final String deviceId) {
        super(client, "account.setPushSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.deviceId(deviceId);
    }
    
    public AccountSetPushSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.setPushSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("device_id")
    public AccountSetPushSettingsQuery deviceId(final String value) {
        return ((AbstractQueryBuilder<AccountSetPushSettingsQuery, R>)this).unsafeParam("device_id", value);
    }
    
    @ApiParam("settings")
    public AccountSetPushSettingsQuery settings(final String value) {
        return ((AbstractQueryBuilder<AccountSetPushSettingsQuery, R>)this).unsafeParam("settings", value);
    }
    
    @ApiParam("key")
    public AccountSetPushSettingsQuery key(final String value) {
        return ((AbstractQueryBuilder<AccountSetPushSettingsQuery, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("value")
    public AccountSetPushSettingsQuery value(final String... value) {
        return ((AbstractQueryBuilder<AccountSetPushSettingsQuery, R>)this).unsafeParam("value", value);
    }
    
    @ApiParam("value")
    public AccountSetPushSettingsQuery value(final List<String> value) {
        return ((AbstractQueryBuilder<AccountSetPushSettingsQuery, R>)this).unsafeParam("value", value);
    }
    
    @Override
    protected AccountSetPushSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("device_id", "access_token");
    }
}
