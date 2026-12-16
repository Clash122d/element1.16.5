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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetLeaderboardExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetLeaderboardQueryWithExtended extends AbstractQueryBuilder<AppsGetLeaderboardQueryWithExtended, GetLeaderboardExtendedResponse>
{
    public AppsGetLeaderboardQueryWithExtended(final VkApiClient client, final UserActor actor, final GetLeaderboardType type) {
        super(client, "apps.getLeaderboard", GetLeaderboardExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.extended(true);
    }
    
    @ApiParam("type")
    public AppsGetLeaderboardQueryWithExtended type(final GetLeaderboardType value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQueryWithExtended, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("global")
    public AppsGetLeaderboardQueryWithExtended global(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQueryWithExtended, R>)this).unsafeParam("global", (boolean)value);
    }
    
    @ApiParam("extended")
    protected AppsGetLeaderboardQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetLeaderboardQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected AppsGetLeaderboardQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
