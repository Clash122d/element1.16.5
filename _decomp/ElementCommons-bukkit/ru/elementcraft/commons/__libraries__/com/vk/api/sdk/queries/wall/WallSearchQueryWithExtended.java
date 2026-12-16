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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.SearchExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallSearchQueryWithExtended extends AbstractQueryBuilder<WallSearchQueryWithExtended, SearchExtendedResponse>
{
    public WallSearchQueryWithExtended(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public WallSearchQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "wall.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("domain")
    public WallSearchQueryWithExtended domain(final String value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("query")
    public WallSearchQueryWithExtended query(final String value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("query", value);
    }
    
    @ApiParam("owners_only")
    public WallSearchQueryWithExtended ownersOnly(final Boolean value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("owners_only", (boolean)value);
    }
    
    @ApiParam("count")
    public WallSearchQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public WallSearchQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    protected WallSearchQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public WallSearchQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallSearchQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallSearchQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
