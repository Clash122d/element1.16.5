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
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetMutualQuery extends AbstractQueryBuilder<FriendsGetMutualQuery, List<Long>>
{
    public FriendsGetMutualQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getMutual", Utils.buildParametrizedType(List.class, Long.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("source_uid")
    public FriendsGetMutualQuery sourceUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("source_uid", value);
    }
    
    @ApiParam("target_uid")
    public FriendsGetMutualQuery targetUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("target_uid", value);
    }
    
    @ApiParam("order")
    public FriendsGetMutualQuery order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetMutualQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetMutualQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("need_common_count")
    public FriendsGetMutualQuery needCommonCount(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("need_common_count", (boolean)value);
    }
    
    @ApiParam("target_uids")
    public FriendsGetMutualQuery targetUids(final Long... value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("target_uids", value);
    }
    
    @ApiParam("target_uids")
    public FriendsGetMutualQuery targetUids(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQuery, R>)this).unsafeParam("target_uids", value);
    }
    
    @Override
    protected FriendsGetMutualQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
