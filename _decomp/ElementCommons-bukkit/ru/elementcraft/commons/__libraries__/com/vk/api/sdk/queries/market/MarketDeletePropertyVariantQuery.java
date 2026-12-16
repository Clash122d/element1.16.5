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

public class MarketDeletePropertyVariantQuery extends AbstractQueryBuilder<MarketDeletePropertyVariantQuery, OkResponse>
{
    public MarketDeletePropertyVariantQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer variantId) {
        super(client, "market.deletePropertyVariant", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.variantId(variantId);
    }
    
    public MarketDeletePropertyVariantQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.deletePropertyVariant", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketDeletePropertyVariantQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketDeletePropertyVariantQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("variant_id")
    public MarketDeletePropertyVariantQuery variantId(final Integer value) {
        return ((AbstractQueryBuilder<MarketDeletePropertyVariantQuery, R>)this).unsafeParam("variant_id", (int)value);
    }
    
    @Override
    protected MarketDeletePropertyVariantQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "variant_id", "access_token");
    }
}
