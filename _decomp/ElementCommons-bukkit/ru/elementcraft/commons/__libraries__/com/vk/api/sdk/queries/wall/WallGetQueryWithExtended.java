// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.GetFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetQueryWithExtended extends AbstractQueryBuilder<WallGetQueryWithExtended, GetExtendedResponse>
{
    public WallGetQueryWithExtended(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.get", GetExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public WallGetQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "wall.get", GetExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("domain")
    public WallGetQueryWithExtended domain(final String value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("offset")
    public WallGetQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WallGetQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public WallGetQueryWithExtended filter(final GetFilter value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("extended")
    protected WallGetQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public WallGetQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
