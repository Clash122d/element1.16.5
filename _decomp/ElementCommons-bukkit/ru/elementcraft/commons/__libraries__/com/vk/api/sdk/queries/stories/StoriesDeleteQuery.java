// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesDeleteQuery extends AbstractQueryBuilder<StoriesDeleteQuery, OkResponse>
{
    public StoriesDeleteQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StoriesDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StoriesDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesDeleteQuery storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesDeleteQuery, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @ApiParam("stories")
    public StoriesDeleteQuery stories(final String... value) {
        return ((AbstractQueryBuilder<StoriesDeleteQuery, R>)this).unsafeParam("stories", value);
    }
    
    @ApiParam("stories")
    public StoriesDeleteQuery stories(final List<String> value) {
        return ((AbstractQueryBuilder<StoriesDeleteQuery, R>)this).unsafeParam("stories", value);
    }
    
    @Override
    protected StoriesDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
