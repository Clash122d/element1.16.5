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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetChairsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetChairsQuery extends AbstractQueryBuilder<DatabaseGetChairsQuery, GetChairsResponse>
{
    public DatabaseGetChairsQuery(final VkApiClient client, final ServiceActor actor, final Integer facultyId) {
        super(client, "database.getChairs", GetChairsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.facultyId(facultyId);
    }
    
    public DatabaseGetChairsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getChairs", GetChairsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetChairsQuery(final VkApiClient client, final UserActor actor, final Integer facultyId) {
        super(client, "database.getChairs", GetChairsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.facultyId(facultyId);
    }
    
    public DatabaseGetChairsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getChairs", GetChairsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("faculty_id")
    public DatabaseGetChairsQuery facultyId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetChairsQuery, R>)this).unsafeParam("faculty_id", (int)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetChairsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetChairsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetChairsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetChairsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetChairsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("faculty_id", "access_token");
    }
}
