// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.GetMutualTotalCountResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetMutualQueryWithTotalCount extends AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, GetMutualTotalCountResponse>
{
    public FriendsGetMutualQueryWithTotalCount(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getMutual", GetMutualTotalCountResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("source_uid")
    public FriendsGetMutualQueryWithTotalCount sourceUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("source_uid", value);
    }
    
    @ApiParam("target_uid")
    public FriendsGetMutualQueryWithTotalCount targetUid(final Long value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("target_uid", value);
    }
    
    @ApiParam("order")
    public FriendsGetMutualQueryWithTotalCount order(final String value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("count")
    public FriendsGetMutualQueryWithTotalCount count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public FriendsGetMutualQueryWithTotalCount offset(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("need_common_count")
    public FriendsGetMutualQueryWithTotalCount needCommonCount(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("need_common_count", (boolean)value);
    }
    
    @ApiParam("target_uids")
    public FriendsGetMutualQueryWithTotalCount targetUids(final Long... value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("target_uids", value);
    }
    
    @ApiParam("target_uids")
    public FriendsGetMutualQueryWithTotalCount targetUids(final List<Long> value) {
        return ((AbstractQueryBuilder<FriendsGetMutualQueryWithTotalCount, R>)this).unsafeParam("target_uids", value);
    }
    
    @Override
    protected FriendsGetMutualQueryWithTotalCount getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
