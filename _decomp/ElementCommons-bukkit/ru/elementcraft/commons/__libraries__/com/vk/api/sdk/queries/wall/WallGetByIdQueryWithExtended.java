// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetByIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetByIdQueryWithExtended extends AbstractQueryBuilder<WallGetByIdQueryWithExtended, GetByIdExtendedResponse>
{
    public WallGetByIdQueryWithExtended(final VkApiClient client, final ServiceActor actor, final String... posts) {
        super(client, "wall.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.posts(posts);
        this.extended(true);
    }
    
    public WallGetByIdQueryWithExtended(final VkApiClient client, final ServiceActor actor, final List<String> posts) {
        super(client, "wall.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.posts(posts);
        this.extended(true);
    }
    
    public WallGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final String... posts) {
        super(client, "wall.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.posts(posts);
        this.extended(true);
    }
    
    public WallGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final List<String> posts) {
        super(client, "wall.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.posts(posts);
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected WallGetByIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("copy_history_depth")
    public WallGetByIdQueryWithExtended copyHistoryDepth(final Integer value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("copy_history_depth", (int)value);
    }
    
    @ApiParam("posts")
    public WallGetByIdQueryWithExtended posts(final String... value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("posts", value);
    }
    
    @ApiParam("posts")
    public WallGetByIdQueryWithExtended posts(final List<String> value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("posts", value);
    }
    
    @ApiParam("fields")
    public WallGetByIdQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetByIdQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetByIdQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetByIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("posts", "access_token");
    }
}
