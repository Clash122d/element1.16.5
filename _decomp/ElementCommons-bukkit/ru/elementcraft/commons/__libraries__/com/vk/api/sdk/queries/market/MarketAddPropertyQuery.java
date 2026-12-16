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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.AddPropertyResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketAddPropertyQuery extends AbstractQueryBuilder<MarketAddPropertyQuery, AddPropertyResponse>
{
    public MarketAddPropertyQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String title) {
        super(client, "market.addProperty", AddPropertyResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.title(title);
    }
    
    public MarketAddPropertyQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.addProperty", AddPropertyResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MarketAddPropertyQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MarketAddPropertyQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("title")
    public MarketAddPropertyQuery title(final String value) {
        return ((AbstractQueryBuilder<MarketAddPropertyQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected MarketAddPropertyQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "title", "access_token");
    }
}
