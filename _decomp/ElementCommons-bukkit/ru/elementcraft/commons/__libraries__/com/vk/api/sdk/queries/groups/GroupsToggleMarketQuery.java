// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.ToggleMarketState;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsToggleMarketQuery extends AbstractQueryBuilder<GroupsToggleMarketQuery, OkResponse>
{
    public GroupsToggleMarketQuery(final VkApiClient client, final UserActor actor, final Long groupId, final ToggleMarketState state) {
        super(client, "groups.toggleMarket", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.state(state);
    }
    
    public GroupsToggleMarketQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.toggleMarket", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsToggleMarketQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsToggleMarketQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("state")
    public GroupsToggleMarketQuery state(final ToggleMarketState value) {
        return ((AbstractQueryBuilder<GroupsToggleMarketQuery, R>)this).unsafeParam("state", (EnumParam)value);
    }
    
    @ApiParam("ref")
    public GroupsToggleMarketQuery ref(final String value) {
        return ((AbstractQueryBuilder<GroupsToggleMarketQuery, R>)this).unsafeParam("ref", value);
    }
    
    @Override
    protected GroupsToggleMarketQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("state", "group_id", "access_token");
    }
}
