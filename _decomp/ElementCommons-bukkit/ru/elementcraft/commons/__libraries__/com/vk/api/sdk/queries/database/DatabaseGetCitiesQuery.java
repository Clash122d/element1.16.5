// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetCitiesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetCitiesQuery extends AbstractQueryBuilder<DatabaseGetCitiesQuery, GetCitiesResponse>
{
    public DatabaseGetCitiesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getCities", GetCitiesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("region_id")
    public DatabaseGetCitiesQuery regionId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesQuery, R>)this).unsafeParam("region_id", (int)value);
    }
    
    @ApiParam("q")
    public DatabaseGetCitiesQuery q(final String value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("need_all")
    public DatabaseGetCitiesQuery needAll(final Boolean value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesQuery, R>)this).unsafeParam("need_all", (boolean)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetCitiesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetCitiesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetCitiesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
