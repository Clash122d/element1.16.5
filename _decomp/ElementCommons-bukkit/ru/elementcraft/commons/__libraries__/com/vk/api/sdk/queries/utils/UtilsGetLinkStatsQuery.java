// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.GetLinkStatsInterval;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.GetLinkStatsSource;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses.GetLinkStatsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsGetLinkStatsQuery extends AbstractQueryBuilder<UtilsGetLinkStatsQuery, GetLinkStatsResponse>
{
    public UtilsGetLinkStatsQuery(final VkApiClient client, final GroupActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
    }
    
    public UtilsGetLinkStatsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public UtilsGetLinkStatsQuery(final VkApiClient client, final ServiceActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.key(key);
    }
    
    public UtilsGetLinkStatsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UtilsGetLinkStatsQuery(final VkApiClient client, final UserActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
    }
    
    public UtilsGetLinkStatsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.getLinkStats", GetLinkStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("key")
    public UtilsGetLinkStatsQuery key(final String value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("source")
    public UtilsGetLinkStatsQuery source(final GetLinkStatsSource value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("source", (EnumParam)value);
    }
    
    @ApiParam("access_key")
    public UtilsGetLinkStatsQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("interval")
    public UtilsGetLinkStatsQuery interval(final GetLinkStatsInterval value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("interval", (EnumParam)value);
    }
    
    @ApiParam("intervals_count")
    public UtilsGetLinkStatsQuery intervalsCount(final Integer value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("intervals_count", (int)value);
    }
    
    @ApiParam("extended")
    public UtilsGetLinkStatsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected UtilsGetLinkStatsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("key", "access_token");
    }
}
