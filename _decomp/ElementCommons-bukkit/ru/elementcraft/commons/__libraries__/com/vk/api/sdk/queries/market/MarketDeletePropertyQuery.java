// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketDeletePropertyQuery extends AbstractQueryBuilder<MarketDeletePropertyQuery, OkResponse>
{
    public MarketDeletePropertyQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer propertyId) {
        super(client, "market.deleteProperty", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.propertyId(propertyId);
    }
    
    public MarketDeletePropertyQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.deleteProperty", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketDeletePropertyQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketDeletePropertyQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("property_id")
    public MarketDeletePropertyQuery propertyId(final Integer value) {
        return ((AbstractQueryBuilder<MarketDeletePropertyQuery, R>)this).unsafeParam("property_id", (int)value);
    }
    
    @Override
    protected MarketDeletePropertyQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "property_id", "access_token");
    }
}
