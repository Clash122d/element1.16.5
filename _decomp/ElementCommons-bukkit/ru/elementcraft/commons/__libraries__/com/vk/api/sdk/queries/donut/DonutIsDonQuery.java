// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DonutIsDonQuery extends AbstractQueryBuilder<DonutIsDonQuery, BoolResponse>
{
    public DonutIsDonQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "donut.isDon", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public DonutIsDonQuery(final VkApiClient client, final UserActor actor) {
        super(client, "donut.isDon", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public DonutIsDonQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DonutIsDonQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected DonutIsDonQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
