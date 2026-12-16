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

public class StoriesGetQueryWithV5113 extends AbstractQueryBuilder<StoriesGetQueryWithV5113, GetV5113Response>
{
    public StoriesGetQueryWithV5113(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.get", GetV5113Response.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StoriesGetQueryWithV5113(final VkApiClient client, final UserActor actor) {
        super(client, "stories.get", GetV5113Response.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StoriesGetQueryWithV5113 ownerId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetQueryWithV5113, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("extended")
    public StoriesGetQueryWithV5113 extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetQueryWithV5113, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public StoriesGetQueryWithV5113 fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesGetQueryWithV5113, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesGetQueryWithV5113 fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesGetQueryWithV5113, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesGetQueryWithV5113 getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
