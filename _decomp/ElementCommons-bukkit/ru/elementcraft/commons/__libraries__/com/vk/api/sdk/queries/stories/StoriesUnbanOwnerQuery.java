// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesUnbanOwnerQuery extends AbstractQueryBuilder<StoriesUnbanOwnerQuery, OkResponse>
{
    public StoriesUnbanOwnerQuery(final VkApiClient client, final UserActor actor, final Long... ownersIds) {
        super(client, "stories.unbanOwner", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownersIds(ownersIds);
    }
    
    public StoriesUnbanOwnerQuery(final VkApiClient client, final UserActor actor, final List<Long> ownersIds) {
        super(client, "stories.unbanOwner", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownersIds(ownersIds);
    }
    
    public StoriesUnbanOwnerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.unbanOwner", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owners_ids")
    public StoriesUnbanOwnerQuery ownersIds(final Long... value) {
        return ((AbstractQueryBuilder<StoriesUnbanOwnerQuery, R>)this).unsafeParam("owners_ids", value);
    }
    
    @ApiParam("owners_ids")
    public StoriesUnbanOwnerQuery ownersIds(final List<Long> value) {
        return ((AbstractQueryBuilder<StoriesUnbanOwnerQuery, R>)this).unsafeParam("owners_ids", value);
    }
    
    @Override
    protected StoriesUnbanOwnerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owners_ids", "access_token");
    }
}
