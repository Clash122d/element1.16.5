// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.database;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses.GetSchoolClassesNewResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DatabaseGetSchoolClassesQueryWithNew extends AbstractQueryBuilder<DatabaseGetSchoolClassesQueryWithNew, List<GetSchoolClassesNewResponse>>
{
    public DatabaseGetSchoolClassesQueryWithNew(final VkApiClient client, final ServiceActor actor) {
        super(client, "database.getSchoolClasses", Utils.buildParametrizedType(List.class, GetSchoolClassesNewResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public DatabaseGetSchoolClassesQueryWithNew(final VkApiClient client, final UserActor actor) {
        super(client, "database.getSchoolClasses", Utils.buildParametrizedType(List.class, GetSchoolClassesNewResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("country_id")
    public DatabaseGetSchoolClassesQueryWithNew countryId(final Integer value) {
        return ((AbstractQueryBuilder<DatabaseGetSchoolClassesQueryWithNew, R>)this).unsafeParam("country_id", (int)value);
    }
    
    @Override
    protected DatabaseGetSchoolClassesQueryWithNew getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
