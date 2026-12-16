// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsGetRecentQuery extends AbstractQueryBuilder<FriendsGetRecentQuery, List<Long>>
{
    public FriendsGetRecentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.getRecent", Utils.buildParametrizedType(List.class, Long.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public FriendsGetRecentQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FriendsGetRecentQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected FriendsGetRecentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
