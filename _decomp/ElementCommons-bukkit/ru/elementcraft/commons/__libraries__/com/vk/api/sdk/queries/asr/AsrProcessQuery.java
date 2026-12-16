// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.asr;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr.ProcessModel;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr.responses.ProcessResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AsrProcessQuery extends AbstractQueryBuilder<AsrProcessQuery, ProcessResponse>
{
    public AsrProcessQuery(final VkApiClient client, final ServiceActor actor, final String audio, final ProcessModel model) {
        super(client, "asr.process", ProcessResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.audio(audio);
        this.model(model);
    }
    
    public AsrProcessQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "asr.process", ProcessResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("audio")
    public AsrProcessQuery audio(final String value) {
        return ((AbstractQueryBuilder<AsrProcessQuery, R>)this).unsafeParam("audio", value);
    }
    
    @ApiParam("model")
    public AsrProcessQuery model(final ProcessModel value) {
        return ((AbstractQueryBuilder<AsrProcessQuery, R>)this).unsafeParam("model", (EnumParam)value);
    }
    
    @Override
    protected AsrProcessQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("model", "audio", "access_token");
    }
}
