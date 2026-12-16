// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.asr.AsrProcessQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr.ProcessModel;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.asr.AsrGetUploadUrlQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.asr.AsrCheckStatusQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Asr extends AbstractAction
{
    public Asr(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("asr.checkStatus")
    public AsrCheckStatusQuery checkStatus(final ServiceActor actor, final String taskId) {
        return new AsrCheckStatusQuery(this.getClient(), actor, taskId);
    }
    
    @ApiMethod("asr.checkStatus")
    public AsrCheckStatusQuery checkStatus(final ServiceActor actor) {
        return new AsrCheckStatusQuery(this.getClient(), actor);
    }
    
    @ApiMethod("asr.getUploadUrl")
    public AsrGetUploadUrlQuery getUploadUrl(final ServiceActor actor) {
        return new AsrGetUploadUrlQuery(this.getClient(), actor);
    }
    
    @ApiMethod("asr.process")
    public AsrProcessQuery process(final ServiceActor actor, final String audio, final ProcessModel model) {
        return new AsrProcessQuery(this.getClient(), actor, audio, model);
    }
    
    @ApiMethod("asr.process")
    public AsrProcessQuery process(final ServiceActor actor) {
        return new AsrProcessQuery(this.getClient(), actor);
    }
}
