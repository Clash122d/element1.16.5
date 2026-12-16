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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetRegionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetRegionsQuery extends AbstractQueryBuilder<DatabaseGetRegionsQuery, GetRegionsResponse>
{
    public DatabaseGetRegionsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getRegions", GetRegionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetRegionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getRegions", GetRegionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public DatabaseGetRegionsQuery q(final String value) {
        return ((AbstractQueryBuilder<DatabaseGetRegionsQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("offset")
    public DatabaseGetRegionsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetRegionsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetRegionsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetRegionsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetRegionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
