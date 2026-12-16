// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetStatsV5200Response;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetDetailedStatsQueryWithV5200 extends AbstractQueryBuilder<StoriesGetDetailedStatsQueryWithV5200, GetStatsV5200Response>
{
    public StoriesGetDetailedStatsQueryWithV5200(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.getDetailedStats", GetStatsV5200Response.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    @ApiParam("owner_id")
    public StoriesGetDetailedStatsQueryWithV5200 ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetDetailedStatsQueryWithV5200, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesGetDetailedStatsQueryWithV5200 storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetDetailedStatsQueryWithV5200, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @Override
    protected StoriesGetDetailedStatsQueryWithV5200 getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("story_id", "owner_id", "access_token");
    }
}
