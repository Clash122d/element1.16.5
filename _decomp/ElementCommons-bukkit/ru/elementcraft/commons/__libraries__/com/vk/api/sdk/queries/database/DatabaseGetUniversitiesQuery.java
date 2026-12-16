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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetUniversitiesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetUniversitiesQuery extends AbstractQueryBuilder<DatabaseGetUniversitiesQuery, GetUniversitiesResponse>
{
    public DatabaseGetUniversitiesQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getUniversities", GetUniversitiesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetUniversitiesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getUniversities", GetUniversitiesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public DatabaseGetUniversitiesQuery q(final String value) {
        return ((AbstractQueryBuilder<DatabaseGetUniversitiesQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("city_id")
    public DatabaseGetUniversitiesQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetUniversitiesQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetUniversitiesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetUniversitiesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetUniversitiesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetUniversitiesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetUniversitiesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
