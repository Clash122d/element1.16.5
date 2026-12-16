// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetStatsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetStatsQuery extends AbstractQueryBuilder<StoriesGetStatsQuery, GetStatsResponse>
{
    public StoriesGetStatsQuery(final VkApiClient client, final GroupActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.getStats", GetStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    public StoriesGetStatsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.getStats", GetStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StoriesGetStatsQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.getStats", GetStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    public StoriesGetStatsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.getStats", GetStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StoriesGetStatsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetStatsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesGetStatsQuery storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetStatsQuery, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @Override
    protected StoriesGetStatsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("story_id", "owner_id", "access_token");
    }
}
