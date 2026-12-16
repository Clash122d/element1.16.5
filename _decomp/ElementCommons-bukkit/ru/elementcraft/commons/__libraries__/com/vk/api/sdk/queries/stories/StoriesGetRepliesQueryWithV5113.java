// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetV5113Response;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetRepliesQueryWithV5113 extends AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, GetV5113Response>
{
    public StoriesGetRepliesQueryWithV5113(final VkApiClient client, final GroupActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.getReplies", GetV5113Response.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    public StoriesGetRepliesQueryWithV5113(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer storyId) {
        super(client, "stories.getReplies", GetV5113Response.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.storyId(storyId);
    }
    
    @ApiParam("owner_id")
    public StoriesGetRepliesQueryWithV5113 ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesGetRepliesQueryWithV5113 storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @ApiParam("access_key")
    public StoriesGetRepliesQueryWithV5113 accessKey(final String value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("extended")
    public StoriesGetRepliesQueryWithV5113 extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public StoriesGetRepliesQueryWithV5113 fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesGetRepliesQueryWithV5113 fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesGetRepliesQueryWithV5113, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesGetRepliesQueryWithV5113 getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("story_id", "owner_id", "access_token");
    }
}
