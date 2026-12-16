// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallSearchQuery extends AbstractQueryBuilder<WallSearchQuery, SearchResponse>
{
    public WallSearchQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WallSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("domain")
    public WallSearchQuery domain(final String value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("query")
    public WallSearchQuery query(final String value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("query", value);
    }
    
    @ApiParam("owners_only")
    public WallSearchQuery ownersOnly(final Boolean value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("owners_only", (boolean)value);
    }
    
    @ApiParam("count")
    public WallSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public WallSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    public WallSearchQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public WallSearchQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallSearchQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
