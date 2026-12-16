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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.AreFriendsExtendedResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsAreFriendsQueryWithExtended extends AbstractQueryBuilder<FriendsAreFriendsQueryWithExtended, List<AreFriendsExtendedResponse>>
{
    public FriendsAreFriendsQueryWithExtended(final VkApiClient client, final UserActor actor, final Long... userIds) {
        super(client, "friends.areFriends", Utils.buildParametrizedType(List.class, AreFriendsExtendedResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userIds(userIds);
        this.extended(true);
    }
    
    public FriendsAreFriendsQueryWithExtended(final VkApiClient client, final UserActor actor, final List<Long> userIds) {
        super(client, "friends.areFriends", Utils.buildParametrizedType(List.class, AreFriendsExtendedResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userIds(userIds);
        this.extended(true);
    }
    
    @ApiParam("need_sign")
    public FriendsAreFriendsQueryWithExtended needSign(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQueryWithExtended, R>)this).unsafeParam("need_sign", (boolean)value);
    }
    
    @ApiParam("extended")
    protected FriendsAreFriendsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("user_ids")
    public FriendsAreFriendsQueryWithExtended userIds(final Long... value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQueryWithExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public FriendsAreFriendsQueryWithExtended userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsAreFriendsQueryWithExtended, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected FriendsAreFriendsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "access_token");
    }
}
