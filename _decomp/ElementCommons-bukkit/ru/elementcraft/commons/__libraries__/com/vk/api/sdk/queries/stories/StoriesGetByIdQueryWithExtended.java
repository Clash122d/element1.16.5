// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetByIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetByIdQueryWithExtended extends AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, GetByIdExtendedResponse>
{
    public StoriesGetByIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final String... stories) {
        super(client, "stories.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stories(stories);
        this.extended(true);
    }
    
    public StoriesGetByIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final List<String> stories) {
        super(client, "stories.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stories(stories);
        this.extended(true);
    }
    
    public StoriesGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final String... stories) {
        super(client, "stories.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stories(stories);
        this.extended(true);
    }
    
    public StoriesGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final List<String> stories) {
        super(client, "stories.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.stories(stories);
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected StoriesGetByIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("stories")
    public StoriesGetByIdQueryWithExtended stories(final String... value) {
        return ((AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, R>)this).unsafeParam("stories", value);
    }
    
    @ApiParam("stories")
    public StoriesGetByIdQueryWithExtended stories(final List<String> value) {
        return ((AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, R>)this).unsafeParam("stories", value);
    }
    
    @ApiParam("fields")
    public StoriesGetByIdQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesGetByIdQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesGetByIdQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesGetByIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("stories", "access_token");
    }
}
