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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.AddPropertyVariantResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketAddPropertyVariantQuery extends AbstractQueryBuilder<MarketAddPropertyVariantQuery, AddPropertyVariantResponse>
{
    public MarketAddPropertyVariantQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer propertyId, final String title) {
        super(client, "market.addPropertyVariant", AddPropertyVariantResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.propertyId(propertyId);
        this.title(title);
    }
    
    public MarketAddPropertyVariantQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.addPropertyVariant", AddPropertyVariantResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketAddPropertyVariantQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketAddPropertyVariantQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("property_id")
    public MarketAddPropertyVariantQuery propertyId(final Integer value) {
        return ((AbstractQueryBuilder<MarketAddPropertyVariantQuery, R>)this).unsafeParam("property_id", (int)value);
    }
    
    @ApiParam("title")
    public MarketAddPropertyVariantQuery title(final String value) {
        return ((AbstractQueryBuilder<MarketAddPropertyVariantQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected MarketAddPropertyVariantQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "title", "property_id", "access_token");
    }
}
