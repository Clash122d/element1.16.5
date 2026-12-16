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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetCitiesByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetCitiesByIdQuery extends AbstractQueryBuilder<DatabaseGetCitiesByIdQuery, List<GetCitiesByIdResponse>>
{
    public DatabaseGetCitiesByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getCitiesById", Utils.buildParametrizedType(List.class, GetCitiesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetCitiesByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getCitiesById", Utils.buildParametrizedType(List.class, GetCitiesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("city_ids")
    public DatabaseGetCitiesByIdQuery cityIds(final Integer... value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesByIdQuery, R>)this).unsafeParam("city_ids", value);
    }
    
    @ApiParam("city_ids")
    public DatabaseGetCitiesByIdQuery cityIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<DatabaseGetCitiesByIdQuery, R>)this).unsafeParam("city_ids", value);
    }
    
    @Override
    protected DatabaseGetCitiesByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
