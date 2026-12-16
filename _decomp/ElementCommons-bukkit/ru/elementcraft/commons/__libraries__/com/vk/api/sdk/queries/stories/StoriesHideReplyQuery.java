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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesHideReplyQuery extends AbstractQueryBuilder<StoriesHideReplyQuery, OkResponse>
{
    public StoriesHideReplyQuery(final VkApiClient client, final GroupActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.hideReply", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    public StoriesHideReplyQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.hideReply", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StoriesHideReplyQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.hideReply", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    public StoriesHideReplyQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.hideReply", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StoriesHideReplyQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesHideReplyQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesHideReplyQuery storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesHideReplyQuery, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @Override
    protected StoriesHideReplyQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("story_id", "owner_id", "access_token");
    }
}
