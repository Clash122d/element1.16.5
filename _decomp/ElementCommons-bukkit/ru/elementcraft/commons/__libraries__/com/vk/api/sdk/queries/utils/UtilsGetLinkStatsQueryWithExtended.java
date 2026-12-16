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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses.GetLinkStatsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsGetLinkStatsQueryWithExtended extends AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, GetLinkStatsExtendedResponse>
{
    public UtilsGetLinkStatsQueryWithExtended(final VkApiClient client, final GroupActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
        this.extended(true);
    }
    
    public UtilsGetLinkStatsQueryWithExtended(final VkApiClient client, final ServiceActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.key(key);
        this.extended(true);
    }
    
    public UtilsGetLinkStatsQueryWithExtended(final VkApiClient client, final UserActor actor, final String key) {
        super(client, "utils.getLinkStats", GetLinkStatsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
        this.extended(true);
    }
    
    @ApiParam("key")
    public UtilsGetLinkStatsQueryWithExtended key(final String value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("source")
    public UtilsGetLinkStatsQueryWithExtended source(final GetLinkStatsSource value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("source", (EnumParam)value);
    }
    
    @ApiParam("access_key")
    public UtilsGetLinkStatsQueryWithExtended accessKey(final String value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("interval")
    public UtilsGetLinkStatsQueryWithExtended interval(final GetLinkStatsInterval value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("interval", (EnumParam)value);
    }
    
    @ApiParam("intervals_count")
    public UtilsGetLinkStatsQueryWithExtended intervalsCount(final Integer value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("intervals_count", (int)value);
    }
    
    @ApiParam("extended")
    protected UtilsGetLinkStatsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<UtilsGetLinkStatsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected UtilsGetLinkStatsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("key", "access_token");
    }
}
