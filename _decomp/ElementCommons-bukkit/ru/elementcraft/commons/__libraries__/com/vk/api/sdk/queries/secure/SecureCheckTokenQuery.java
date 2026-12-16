// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.CheckTokenResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureCheckTokenQuery extends AbstractSecureQueryBuilder<SecureCheckTokenQuery, CheckTokenResponse>
{
    public SecureCheckTokenQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.checkToken", CheckTokenResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("token")
    public SecureCheckTokenQuery token(final String value) {
        return ((AbstractQueryBuilder<SecureCheckTokenQuery, R>)this).unsafeParam("token", value);
    }
    
    @ApiParam("ip")
    public SecureCheckTokenQuery ip(final String value) {
        return ((AbstractQueryBuilder<SecureCheckTokenQuery, R>)this).unsafeParam("ip", value);
    }
    
    @Override
    protected SecureCheckTokenQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
