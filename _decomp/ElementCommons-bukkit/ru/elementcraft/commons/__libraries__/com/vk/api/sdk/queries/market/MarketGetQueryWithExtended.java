// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetQueryWithExtended extends AbstractQueryBuilder<MarketGetQueryWithExtended, GetExtendedResponse>
{
    public MarketGetQueryWithExtended(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "market.get", GetExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public MarketGetQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketGetQueryWithExtended albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public MarketGetQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    protected MarketGetQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("date_from")
    public MarketGetQueryWithExtended dateFrom(final String value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public MarketGetQueryWithExtended dateTo(final String value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("date_to", value);
    }
    
    @ApiParam("need_variants")
    public MarketGetQueryWithExtended needVariants(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("need_variants", (boolean)value);
    }
    
    @ApiParam("with_disabled")
    public MarketGetQueryWithExtended withDisabled(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("with_disabled", (boolean)value);
    }
    
    @ApiParam("fields")
    public MarketGetQueryWithExtended fields(final String... value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public MarketGetQueryWithExtended fields(final List<String> value) {
        return ((AbstractQueryBuilder<MarketGetQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MarketGetQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
