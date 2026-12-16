// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats.GetInterval;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats.responses.GetResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StatsGetQuery extends AbstractQueryBuilder<StatsGetQuery, List<GetResponse>>
{
    public StatsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stats.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public StatsGetQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("app_id")
    public StatsGetQuery appId(final Integer value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("app_id", (int)value);
    }
    
    @ApiParam("timestamp_from")
    public StatsGetQuery timestampFrom(final Integer value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("timestamp_from", (int)value);
    }
    
    @ApiParam("timestamp_to")
    public StatsGetQuery timestampTo(final Integer value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("timestamp_to", (int)value);
    }
    
    @ApiParam("interval")
    public StatsGetQuery interval(final GetInterval value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("interval", (EnumParam)value);
    }
    
    @ApiParam("intervals_count")
    public StatsGetQuery intervalsCount(final Integer value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("intervals_count", (int)value);
    }
    
    @ApiParam("extended")
    public StatsGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("filters")
    public StatsGetQuery filters(final String... value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public StatsGetQuery filters(final List<String> value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("stats_groups")
    public StatsGetQuery statsGroups(final String... value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("stats_groups", value);
    }
    
    @ApiParam("stats_groups")
    public StatsGetQuery statsGroups(final List<String> value) {
        return ((AbstractQueryBuilder<StatsGetQuery, R>)this).unsafeParam("stats_groups", value);
    }
    
    @Override
    protected StatsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
