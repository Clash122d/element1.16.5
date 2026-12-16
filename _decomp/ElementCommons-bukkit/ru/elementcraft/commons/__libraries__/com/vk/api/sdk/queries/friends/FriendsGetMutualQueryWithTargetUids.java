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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetMutualTargetUidsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetMutualQueryWithTargetUids extends AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, List<GetMutualTargetUidsResponse>>
{
    public FriendsGetMutualQueryWithTargetUids(final VkApiClient client, final UserActor actor, final Long... targetUids) {
        super(client, "friends.getMutual", Utils.buildParametrizedType(List.class, GetMutualTargetUidsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.targetUids(targetUids);
    }
    
    public FriendsGetMutualQueryWithTargetUids(final VkApiClient client, final UserActor actor, final List<Long> targetUids) {
        super(client, "friends.getMutual", Utils.buildParametrizedType(List.class, GetMutualTargetUidsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.targetUids(targetUids);
    }
    
    @ApiParam("source_uid")
    public FriendsGetMutualQueryWithTargetUids sourceUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("source_uid", value);
    }
    
    @ApiParam("target_uid")
    public FriendsGetMutualQueryWithTargetUids targetUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("target_uid", value);
    }
    
    @ApiParam("order")
    public FriendsGetMutualQueryWithTargetUids order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetMutualQueryWithTargetUids count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetMutualQueryWithTargetUids offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("need_common_count")
    public FriendsGetMutualQueryWithTargetUids needCommonCount(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("need_common_count", (boolean)value);
    }
    
    @ApiParam("target_uids")
    protected FriendsGetMutualQueryWithTargetUids targetUids(final Long... value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("target_uids", value);
    }
    
    @ApiParam("target_uids")
    protected FriendsGetMutualQueryWithTargetUids targetUids(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTargetUids, R>)this).unsafeParam("target_uids", value);
    }
    
    @Override
    protected FriendsGetMutualQueryWithTargetUids getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
