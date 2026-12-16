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

public class FaveAddPageQuery extends AbstractQueryBuilder<FaveAddPageQuery, OkResponse>
{
    public FaveAddPageQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.addPage", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FaveAddPageQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FaveAddPageQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public FaveAddPageQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<FaveAddPageQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected FaveAddPageQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
