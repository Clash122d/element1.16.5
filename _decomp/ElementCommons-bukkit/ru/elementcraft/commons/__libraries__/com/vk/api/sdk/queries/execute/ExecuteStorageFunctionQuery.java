// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.execute;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class ExecuteStorageFunctionQuery extends AbstractQueryBuilder<ExecuteStorageFunctionQuery, JsonElement>
{
    public ExecuteStorageFunctionQuery(final VkApiClient client, final UserActor actor, final String storageFunctionName) {
        super(client, "execute." + storageFunctionName, JsonElement.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public ExecuteStorageFunctionQuery(final VkApiClient client, final GroupActor actor, final String storageFunctionName) {
        super(client, "execute." + storageFunctionName, JsonElement.class);
        this.accessToken(actor.getAccessToken());
    }
    
    protected ExecuteStorageFunctionQuery funcV(final Integer value) {
        return ((AbstractQueryBuilder<ExecuteStorageFunctionQuery, R>)this).unsafeParam("func_v", (int)value);
    }
    
    @Override
    protected ExecuteStorageFunctionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
