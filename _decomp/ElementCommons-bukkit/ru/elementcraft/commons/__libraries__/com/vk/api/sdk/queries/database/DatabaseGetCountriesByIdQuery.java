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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetCountriesByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetCountriesByIdQuery extends AbstractQueryBuilder<DatabaseGetCountriesByIdQuery, List<GetCountriesByIdResponse>>
{
    public DatabaseGetCountriesByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getCountriesById", Utils.buildParametrizedType(List.class, GetCountriesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetCountriesByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getCountriesById", Utils.buildParametrizedType(List.class, GetCountriesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("country_ids")
    public DatabaseGetCountriesByIdQuery countryIds(final Integer... value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesByIdQuery, R>)this).unsafeParam("country_ids", value);
    }
    
    @ApiParam("country_ids")
    public DatabaseGetCountriesByIdQuery countryIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesByIdQuery, R>)this).unsafeParam("country_ids", value);
    }
    
    @Override
    protected DatabaseGetCountriesByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
