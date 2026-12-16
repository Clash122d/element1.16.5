// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetMetroStationsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetMetroStationsQuery extends AbstractQueryBuilder<DatabaseGetMetroStationsQuery, GetMetroStationsResponse>
{
    public DatabaseGetMetroStationsQuery(final VkApiClient client, final ServiceActor actor, final Integer cityId) {
        super(client, "database.getMetroStations", GetMetroStationsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.cityId(cityId);
    }
    
    public DatabaseGetMetroStationsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getMetroStations", GetMetroStationsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetMetroStationsQuery(final VkApiClient client, final UserActor actor, final Integer cityId) {
        super(client, "database.getMetroStations", GetMetroStationsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.cityId(cityId);
    }
    
    public DatabaseGetMetroStationsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getMetroStations", GetMetroStationsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("city_id")
    public DatabaseGetMetroStationsQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetMetroStationsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetMetroStationsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public DatabaseGetMetroStationsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected DatabaseGetMetroStationsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("city_id", "access_token");
    }
}
