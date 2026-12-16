// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.streaming;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.GetStatsInterval;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.GetStatsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.responses.GetStatsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StreamingGetStatsQuery extends AbstractQueryBuilder<StreamingGetStatsQuery, List<GetStatsResponse>>
{
    public StreamingGetStatsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "streaming.getStats", Utils.buildParametrizedType(List.class, GetStatsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("type")
    public StreamingGetStatsQuery type(final GetStatsType value) {
        return ((AbstractQueryBuilder<StreamingGetStatsQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("interval")
    public StreamingGetStatsQuery interval(final GetStatsInterval value) {
        return ((AbstractQueryBuilder<StreamingGetStatsQuery, R>)this).unsafeParam("interval", (EnumParam)value);
    }
    
    @ApiParam("start_time")
    public StreamingGetStatsQuery startTime(final Long value) {
        return ((AbstractQueryBuilder<StreamingGetStatsQuery, R>)this).unsafeParam("start_time", value);
    }
    
    @ApiParam("end_time")
    public StreamingGetStatsQuery endTime(final Long value) {
        return ((AbstractQueryBuilder<StreamingGetStatsQuery, R>)this).unsafeParam("end_time", value);
    }
    
    @Override
    protected StreamingGetStatsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
