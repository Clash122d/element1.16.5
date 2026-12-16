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

public class FaveRemoveVideoQuery extends AbstractQueryBuilder<FaveRemoveVideoQuery, OkResponse>
{
    public FaveRemoveVideoQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer id) {
        super(client, "fave.removeVideo", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.id(id);
    }
    
    public FaveRemoveVideoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.removeVideo", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public FaveRemoveVideoQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<FaveRemoveVideoQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("id")
    public FaveRemoveVideoQuery id(final Integer value) {
        return ((AbstractQueryBuilder<FaveRemoveVideoQuery, R>)this).unsafeParam("id", (int)value);
    }
    
    @Override
    protected FaveRemoveVideoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("id", "owner_id", "access_token");
    }
}
