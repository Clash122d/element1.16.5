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

public class AccountSetSilenceModeQuery extends AbstractQueryBuilder<AccountSetSilenceModeQuery, OkResponse>
{
    public AccountSetSilenceModeQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.setSilenceMode", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("device_id")
    public AccountSetSilenceModeQuery deviceId(final String value) {
        return ((AbstractQueryBuilder<AccountSetSilenceModeQuery, R>)this).unsafeParam("device_id", value);
    }
    
    @ApiParam("time")
    public AccountSetSilenceModeQuery time(final Integer value) {
        return ((AbstractQueryBuilder<AccountSetSilenceModeQuery, R>)this).unsafeParam("time", (int)value);
    }
    
    @ApiParam("peer_id")
    public AccountSetSilenceModeQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<AccountSetSilenceModeQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("sound")
    public AccountSetSilenceModeQuery sound(final Integer value) {
        return ((AbstractQueryBuilder<AccountSetSilenceModeQuery, R>)this).unsafeParam("sound", (int)value);
    }
    
    @Override
    protected AccountSetSilenceModeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
