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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallOpenCommentsQuery extends AbstractQueryBuilder<WallOpenCommentsQuery, BoolResponse>
{
    public WallOpenCommentsQuery(final VkApiClient client, final GroupActor actor, final Long ownerId, final Integer postId) {
        super(client, "wall.openComments", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.postId(postId);
    }
    
    public WallOpenCommentsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "wall.openComments", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public WallOpenCommentsQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer postId) {
        super(client, "wall.openComments", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.postId(postId);
    }
    
    public WallOpenCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.openComments", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallOpenCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallOpenCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallOpenCommentsQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallOpenCommentsQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @Override
    protected WallOpenCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_id", "owner_id", "access_token");
    }
}
