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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetViewersExtendedV5115Response;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetViewersQueryWithExtendedV5115 extends AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, GetViewersExtendedV5115Response>
{
    public StoriesGetViewersQueryWithExtendedV5115(final VkApiClient client, final GroupActor actor, final Integer storyId) {
        super(client, "stories.getViewers", GetViewersExtendedV5115Response.class);
        this.accessToken(actor.getAccessToken());
        this.storyId(storyId);
        this.extended(true);
    }
    
    public StoriesGetViewersQueryWithExtendedV5115(final VkApiClient client, final UserActor actor, final Integer storyId) {
        super(client, "stories.getViewers", GetViewersExtendedV5115Response.class);
        this.accessToken(actor.getAccessToken());
        this.storyId(storyId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public StoriesGetViewersQueryWithExtendedV5115 ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("story_id")
    public StoriesGetViewersQueryWithExtendedV5115 storyId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("story_id", (int)value);
    }
    
    @ApiParam("count")
    public StoriesGetViewersQueryWithExtendedV5115 count(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public StoriesGetViewersQueryWithExtendedV5115 offset(final Integer value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    public StoriesGetViewersQueryWithExtendedV5115 extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public StoriesGetViewersQueryWithExtendedV5115 fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesGetViewersQueryWithExtendedV5115 fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesGetViewersQueryWithExtendedV5115, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesGetViewersQueryWithExtendedV5115 getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("story_id", "access_token");
    }
}
