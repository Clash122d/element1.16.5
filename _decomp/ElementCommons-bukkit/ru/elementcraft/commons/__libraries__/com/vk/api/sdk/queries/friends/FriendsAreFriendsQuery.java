// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.AreFriendsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsAreFriendsQuery extends AbstractQueryBuilder<FriendsAreFriendsQuery, List<AreFriendsResponse>>
{
    public FriendsAreFriendsQuery(final VkApiClient client, final UserActor actor, final Long... userIds) {
        super(client, "friends.areFriends", Utils.buildParametrizedType(List.class, AreFriendsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userIds(userIds);
    }
    
    public FriendsAreFriendsQuery(final VkApiClient client, final UserActor actor, final List<Long> userIds) {
        super(client, "friends.areFriends", Utils.buildParametrizedType(List.class, AreFriendsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userIds(userIds);
    }
    
    public FriendsAreFriendsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.areFriends", Utils.buildParametrizedType(List.class, AreFriendsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("need_sign")
    public FriendsAreFriendsQuery needSign(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQuery, R>)this).unsafeParam("need_sign", (boolean)value);
    }
    
    @ApiParam("extended")
    public FriendsAreFriendsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    public FriendsAreFriendsQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public FriendsAreFriendsQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected FriendsAreFriendsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "access_token");
    }
}
