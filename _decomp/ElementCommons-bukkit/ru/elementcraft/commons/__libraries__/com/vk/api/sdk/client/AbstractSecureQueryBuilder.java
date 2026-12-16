// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import java.lang.reflect.Type;

public abstract class AbstractSecureQueryBuilder<T, R> extends AbstractQueryBuilder<T, R>
{
    public AbstractSecureQueryBuilder(final VkApiClient client, final String endpoint, final String method, final Type type) {
        super(client, endpoint, method, type);
    }
    
    public AbstractSecureQueryBuilder(final VkApiClient client, final String method, final Type type) {
        super(client, method, type);
    }
    
    @Override
    protected T clientSecret(final String value) {
        return this.unsafeParam("client_secret", value);
    }
}
