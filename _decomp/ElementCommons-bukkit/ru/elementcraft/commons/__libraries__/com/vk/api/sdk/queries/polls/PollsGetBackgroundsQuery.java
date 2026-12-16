// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.GetBackgroundsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsGetBackgroundsQuery extends AbstractQueryBuilder<PollsGetBackgroundsQuery, List<GetBackgroundsResponse>>
{
    public PollsGetBackgroundsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.getBackgrounds", Utils.buildParametrizedType(List.class, GetBackgroundsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected PollsGetBackgroundsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
