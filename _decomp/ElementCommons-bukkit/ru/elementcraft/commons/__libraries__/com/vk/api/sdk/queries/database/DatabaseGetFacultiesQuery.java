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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetFacultiesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetFacultiesQuery extends AbstractQueryBuilder<DatabaseGetFacultiesQuery, GetFacultiesResponse>
{
    public DatabaseGetFacultiesQuery(final VkApiClient client, final ServiceActor actor, final Integer universityId) {
        super(client, "database.getFaculties", GetFacultiesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.universityId(universityId);
    }
    
    public DatabaseGetFacultiesQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getFaculties", GetFacultiesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetFacultiesQuery(final VkApiClient client, final UserActor actor, final Integer universityId) {
        super(client, "database.getFaculties", GetFacultiesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.universityId(universityId);
    }
    
    public DatabaseGetFacultiesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "database.getFaculties", GetFacultiesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("university_id")
    public DatabaseGetFacultiesQuery universityId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetFacultiesQuery, R>)this).unsafeParam("university_id", (int)value);
    }
    
    @ApiParam("offset")
    public DatabaseGetFacultiesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetFacultiesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DatabaseGetFacultiesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetFacultiesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected DatabaseGetFacultiesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("university_id", "access_token");
    }
}
