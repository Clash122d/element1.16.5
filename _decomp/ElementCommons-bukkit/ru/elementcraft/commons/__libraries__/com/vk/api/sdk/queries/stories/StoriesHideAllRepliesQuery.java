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

public class StoriesHideAllRepliesQuery extends AbstractQueryBuilder<StoriesHideAllRepliesQuery, OkResponse>
{
    public StoriesHideAllRepliesQuery(final VkApiClient client, final GroupActor actor, final Long ownerId) {
        super(client, "stories.hideAllReplies", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.ownerId(ownerId);
    }
    
    public StoriesHideAllRepliesQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.hideAllReplies", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public StoriesHideAllRepliesQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "stories.hideAllReplies", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public StoriesHideAllRepliesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.hideAllReplies", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StoriesHideAllRepliesQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesHideAllRepliesQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("group_id")
    public StoriesHideAllRepliesQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StoriesHideAllRepliesQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected StoriesHideAllRepliesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
