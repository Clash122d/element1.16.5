// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats.TrackVisitorType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StatsTrackVisitorQuery extends AbstractQueryBuilder<StatsTrackVisitorQuery, OkResponse>
{
    public StatsTrackVisitorQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stats.trackVisitor", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public StatsTrackVisitorQuery type(final TrackVisitorType value) {
        return ((AbstractQueryBuilder<StatsTrackVisitorQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @Override
    protected StatsTrackVisitorQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
