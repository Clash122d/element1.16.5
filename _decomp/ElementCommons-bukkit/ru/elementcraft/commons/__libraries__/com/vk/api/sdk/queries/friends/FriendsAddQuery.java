// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses.AddResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FriendsAddQuery extends AbstractQueryBuilder<FriendsAddQuery, AddResponse>
{
    public FriendsAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "friends.add", AddResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FriendsAddQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FriendsAddQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("text")
    public FriendsAddQuery text(final String value) {
        return ((AbstractQueryBuilder<FriendsAddQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("follow")
    public FriendsAddQuery follow(final Boolean value) {
        return ((AbstractQueryBuilder<FriendsAddQuery, R>)this).unsafeParam("follow", (boolean)value);
    }
    
    @Override
    protected FriendsAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
