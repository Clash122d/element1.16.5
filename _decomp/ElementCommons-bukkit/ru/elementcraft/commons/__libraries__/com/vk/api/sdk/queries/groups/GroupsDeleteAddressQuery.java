// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsDeleteAddressQuery extends AbstractQueryBuilder<GroupsDeleteAddressQuery, OkResponse>
{
    public GroupsDeleteAddressQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer addressId) {
        super(client, "groups.deleteAddress", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.addressId(addressId);
    }
    
    public GroupsDeleteAddressQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.deleteAddress", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsDeleteAddressQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer addressId) {
        super(client, "groups.deleteAddress", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.addressId(addressId);
    }
    
    public GroupsDeleteAddressQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.deleteAddress", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsDeleteAddressQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsDeleteAddressQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("address_id")
    public GroupsDeleteAddressQuery addressId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsDeleteAddressQuery, R>)this).unsafeParam("address_id", (int)value);
    }
    
    @Override
    protected GroupsDeleteAddressQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token", "address_id");
    }
}
