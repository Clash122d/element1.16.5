// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetMetroStationsByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetMetroStationsByIdQuery extends AbstractQueryBuilder<DatabaseGetMetroStationsByIdQuery, List<GetMetroStationsByIdResponse>>
{
    public DatabaseGetMetroStationsByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getMetroStationsById", Utils.buildParametrizedType(List.class, GetMetroStationsByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetMetroStationsByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getMetroStationsById", Utils.buildParametrizedType(List.class, GetMetroStationsByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("station_ids")
    public DatabaseGetMetroStationsByIdQuery stationIds(final Integer... value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsByIdQuery, R>)this).unsafeParam("station_ids", value);
    }
    
    @ApiParam("station_ids")
    public DatabaseGetMetroStationsByIdQuery stationIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<DatabaseGetMetroStationsByIdQuery, R>)this).unsafeParam("station_ids", value);
    }
    
    @Override
    protected DatabaseGetMetroStationsByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
