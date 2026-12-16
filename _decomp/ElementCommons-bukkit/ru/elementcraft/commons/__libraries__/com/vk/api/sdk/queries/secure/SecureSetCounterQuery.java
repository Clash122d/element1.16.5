// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureSetCounterQuery extends AbstractSecureQueryBuilder<SecureSetCounterQuery, BoolResponse>
{
    public SecureSetCounterQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.setCounter", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureSetCounterQuery userId(final Long value) {
        return ((AbstractQueryBuilder<SecureSetCounterQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("counter")
    public SecureSetCounterQuery counter(final Integer value) {
        return ((AbstractQueryBuilder<SecureSetCounterQuery, R>)this).unsafeParam("counter", (int)value);
    }
    
    @ApiParam("increment")
    public SecureSetCounterQuery increment(final Boolean value) {
        return ((AbstractQueryBuilder<SecureSetCounterQuery, R>)this).unsafeParam("increment", (boolean)value);
    }
    
    @ApiParam("counters")
    public SecureSetCounterQuery counters(final String... value) {
        return ((AbstractQueryBuilder<SecureSetCounterQuery, R>)this).unsafeParam("counters", value);
    }
    
    @ApiParam("counters")
    public SecureSetCounterQuery counters(final List<String> value) {
        return ((AbstractQueryBuilder<SecureSetCounterQuery, R>)this).unsafeParam("counters", value);
    }
    
    @Override
    protected SecureSetCounterQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
