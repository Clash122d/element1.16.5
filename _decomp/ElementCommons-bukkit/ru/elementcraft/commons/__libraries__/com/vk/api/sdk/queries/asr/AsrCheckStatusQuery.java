// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.asr;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr.responses.CheckStatusResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AsrCheckStatusQuery extends AbstractQueryBuilder<AsrCheckStatusQuery, CheckStatusResponse>
{
    public AsrCheckStatusQuery(final VkApiClient client, final ServiceActor actor, final String taskId) {
        super(client, "asr.checkStatus", CheckStatusResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.taskId(taskId);
    }
    
    public AsrCheckStatusQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "asr.checkStatus", CheckStatusResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("task_id")
    public AsrCheckStatusQuery taskId(final String value) {
        return ((AbstractQueryBuilder<AsrCheckStatusQuery, R>)this).unsafeParam("task_id", value);
    }
    
    @Override
    protected AsrCheckStatusQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("task_id", "access_token");
    }
}
