// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsGetServerTimeQuery extends AbstractQueryBuilder<UtilsGetServerTimeQuery, Integer>
{
    public UtilsGetServerTimeQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "utils.getServerTime", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public UtilsGetServerTimeQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "utils.getServerTime", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UtilsGetServerTimeQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.getServerTime", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected UtilsGetServerTimeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
