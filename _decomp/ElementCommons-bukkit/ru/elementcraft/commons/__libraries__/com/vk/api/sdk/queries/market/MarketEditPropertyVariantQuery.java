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

public class MarketEditPropertyVariantQuery extends AbstractQueryBuilder<MarketEditPropertyVariantQuery, OkResponse>
{
    public MarketEditPropertyVariantQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer variantId, final String title) {
        super(client, "market.editPropertyVariant", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.variantId(variantId);
        this.title(title);
    }
    
    public MarketEditPropertyVariantQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.editPropertyVariant", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketEditPropertyVariantQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketEditPropertyVariantQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("variant_id")
    public MarketEditPropertyVariantQuery variantId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditPropertyVariantQuery, R>)this).unsafeParam("variant_id", (int)value);
    }
    
    @ApiParam("title")
    public MarketEditPropertyVariantQuery title(final String value) {
        return ((AbstractQueryBuilder<MarketEditPropertyVariantQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected MarketEditPropertyVariantQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "variant_id", "title", "access_token");
    }
}
