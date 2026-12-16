// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.responses.GetTagsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveGetTagsQuery extends AbstractQueryBuilder<FaveGetTagsQuery, GetTagsResponse>
{
    public FaveGetTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.getTags", GetTagsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected FaveGetTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
