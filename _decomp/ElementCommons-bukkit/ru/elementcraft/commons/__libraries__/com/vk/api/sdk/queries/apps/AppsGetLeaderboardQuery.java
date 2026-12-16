// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetLeaderboardType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetLeaderboardResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetLeaderboardQuery extends AbstractQueryBuilder<AppsGetLeaderboardQuery, GetLeaderboardResponse>
{
    public AppsGetLeaderboardQuery(final VkApiClient client, final UserActor actor, final GetLeaderboardType type) {
        super(client, "apps.getLeaderboard", GetLeaderboardResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
    }
    
    public AppsGetLeaderboardQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getLeaderboard", GetLeaderboardResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public AppsGetLeaderboardQuery type(final GetLeaderboardType value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("global")
    public AppsGetLeaderboardQuery global(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQuery, R>)this).unsafeParam("global", (boolean)value);
    }
    
    @ApiParam("extended")
    public AppsGetLeaderboardQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected AppsGetLeaderboardQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
