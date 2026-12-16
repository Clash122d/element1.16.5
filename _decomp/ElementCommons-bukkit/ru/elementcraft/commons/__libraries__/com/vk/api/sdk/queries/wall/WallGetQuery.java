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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetQuery extends AbstractQueryBuilder<WallGetQuery, GetResponse>
{
    public WallGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WallGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("domain")
    public WallGetQuery domain(final String value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("offset")
    public WallGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WallGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public WallGetQuery filter(final GetFilter value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public WallGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public WallGetQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
