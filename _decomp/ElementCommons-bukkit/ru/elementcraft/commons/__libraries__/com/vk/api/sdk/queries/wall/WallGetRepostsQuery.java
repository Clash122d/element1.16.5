// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetRepostsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetRepostsQuery extends AbstractQueryBuilder<WallGetRepostsQuery, GetRepostsResponse>
{
    public WallGetRepostsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "wall.getReposts", GetRepostsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WallGetRepostsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.getReposts", GetRepostsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallGetRepostsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallGetRepostsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallGetRepostsQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetRepostsQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("offset")
    public WallGetRepostsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WallGetRepostsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WallGetRepostsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WallGetRepostsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected WallGetRepostsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
