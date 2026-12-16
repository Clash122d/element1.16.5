// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedAddBanQuery extends AbstractQueryBuilder<NewsfeedAddBanQuery, BoolResponse>
{
    public NewsfeedAddBanQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.addBan", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_ids")
    public NewsfeedAddBanQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<NewsfeedAddBanQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public NewsfeedAddBanQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<NewsfeedAddBanQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("group_ids")
    public NewsfeedAddBanQuery groupIds(final Long... value) {
        return ((AbstractQueryBuilder<NewsfeedAddBanQuery, R>)this).unsafeParam("group_ids", value);
    }
    
    @ApiParam("group_ids")
    public NewsfeedAddBanQuery groupIds(final List<Long> value) {
        return ((AbstractQueryBuilder<NewsfeedAddBanQuery, R>)this).unsafeParam("group_ids", value);
    }
    
    @Override
    protected NewsfeedAddBanQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
