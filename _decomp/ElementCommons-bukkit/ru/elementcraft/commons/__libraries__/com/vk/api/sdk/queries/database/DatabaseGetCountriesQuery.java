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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetCountriesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetCountriesQuery extends AbstractQueryBuilder<DatabaseGetCountriesQuery, GetCountriesResponse>
{
    public DatabaseGetCountriesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getCountries", GetCountriesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("need_all")
    public DatabaseGetCountriesQuery needAll(final Boolean value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesQuery, R>)this).unsafeParam("need_all", (boolean)value);
    }
    
    @ApiParam("code")
    public DatabaseGetCountriesQuery code(final String value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesQuery, R>)this).unsafeParam("code", value);
    }
    
    @ApiParam("offset")
    public DatabaseGetCountriesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetCountriesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetCountriesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetCountriesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
