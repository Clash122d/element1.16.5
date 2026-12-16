// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetAdUnitCodeResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetAdUnitCodeQuery extends AbstractQueryBuilder<AdswebGetAdUnitCodeQuery, GetAdUnitCodeResponse>
{
    public AdswebGetAdUnitCodeQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getAdUnitCode", GetAdUnitCodeResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected AdswebGetAdUnitCodeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
