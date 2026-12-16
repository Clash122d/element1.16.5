// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveRemovePageQuery extends AbstractQueryBuilder<FaveRemovePageQuery, OkResponse>
{
    public FaveRemovePageQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.removePage", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FaveRemovePageQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FaveRemovePageQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public FaveRemovePageQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<FaveRemovePageQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected FaveRemovePageQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
