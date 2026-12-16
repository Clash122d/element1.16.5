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

public class ExecuteCodeQuery extends AbstractQueryBuilder<ExecuteCodeQuery, JsonElement>
{
    public ExecuteCodeQuery(final VkApiClient client, final UserActor actor, final String code) {
        super(client, "execute", JsonElement.class);
        this.accessToken(actor.getAccessToken());
        this.code(code);
    }
    
    public ExecuteCodeQuery(final VkApiClient client, final GroupActor actor, final String code) {
        super(client, "execute", JsonElement.class);
        this.accessToken(actor.getAccessToken());
        this.code(code);
    }
    
    protected ExecuteCodeQuery code(final String value) {
        return ((AbstractQueryBuilder<ExecuteCodeQuery, R>)this).unsafeParam("code", value);
    }
    
    @Override
    protected ExecuteCodeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("code", "access_token");
    }
}
