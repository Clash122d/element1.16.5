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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetSchoolsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetSchoolsQuery extends AbstractQueryBuilder<DatabaseGetSchoolsQuery, GetSchoolsResponse>
{
    public DatabaseGetSchoolsQuery(final VkApiClient client, final ServiceActor actor, final Integer cityId) {
        super(client, "database.getSchools", GetSchoolsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.cityId(cityId);
    }
    
    public DatabaseGetSchoolsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getSchools", GetSchoolsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetSchoolsQuery(final VkApiClient client, final UserActor actor, final Integer cityId) {
        super(client, "database.getSchools", GetSchoolsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.cityId(cityId);
    }
    
    public DatabaseGetSchoolsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getSchools", GetSchoolsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public DatabaseGetSchoolsQuery q(final String value) {
        return ((AbstractQueryBuilder<DatabaseGetSchoolsQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("city_id")
    public DatabaseGetSchoolsQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetSchoolsQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetSchoolsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetSchoolsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetSchoolsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetSchoolsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetSchoolsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("city_id", "access_token");
    }
}
