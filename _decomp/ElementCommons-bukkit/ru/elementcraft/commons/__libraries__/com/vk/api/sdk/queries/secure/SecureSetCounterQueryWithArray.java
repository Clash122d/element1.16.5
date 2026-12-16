// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.SetCounterArrayResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureSetCounterQueryWithArray extends AbstractSecureQueryBuilder<SecureSetCounterQueryWithArray, List<SetCounterArrayResponse>>
{
    public SecureSetCounterQueryWithArray(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.setCounter", Utils.buildParametrizedType(List.class, SetCounterArrayResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureSetCounterQueryWithArray userId(final Long value) {
        return ((AbstractQueryBuilder<SecureSetCounterQueryWithArray, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("counter")
    public SecureSetCounterQueryWithArray counter(final Integer value) {
        return ((AbstractQueryBuilder<SecureSetCounterQueryWithArray, R>)this).unsafeParam("counter", (int)value);
    }
    
    @ApiParam("increment")
    public SecureSetCounterQueryWithArray increment(final Boolean value) {
        return ((AbstractQueryBuilder<SecureSetCounterQueryWithArray, R>)this).unsafeParam("increment", (boolean)value);
    }
    
    @ApiParam("counters")
    public SecureSetCounterQueryWithArray counters(final String... value) {
        return ((AbstractQueryBuilder<SecureSetCounterQueryWithArray, R>)this).unsafeParam("counters", value);
    }
    
    @ApiParam("counters")
    public SecureSetCounterQueryWithArray counters(final List<String> value) {
        return ((AbstractQueryBuilder<SecureSetCounterQueryWithArray, R>)this).unsafeParam("counters", value);
    }
    
    @Override
    protected SecureSetCounterQueryWithArray getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
