// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallDeleteQuery extends AbstractQueryBuilder<WallDeleteQuery, OkResponse>
{
    public WallDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallDeleteQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallDeleteQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @Override
    protected WallDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
