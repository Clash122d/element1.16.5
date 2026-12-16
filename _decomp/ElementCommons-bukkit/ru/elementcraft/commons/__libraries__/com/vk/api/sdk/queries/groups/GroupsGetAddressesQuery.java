// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.address.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetAddressesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetAddressesQuery extends AbstractQueryBuilder<GroupsGetAddressesQuery, GetAddressesResponse>
{
    public GroupsGetAddressesQuery(final VkApiClient client, final ServiceActor actor, final Long groupId) {
        super(client, "groups.getAddresses", GetAddressesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
    }
    
    public GroupsGetAddressesQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "groups.getAddresses", GetAddressesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public GroupsGetAddressesQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.getAddresses", GetAddressesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsGetAddressesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getAddresses", GetAddressesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsGetAddressesQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("latitude")
    public GroupsGetAddressesQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public GroupsGetAddressesQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("offset")
    public GroupsGetAddressesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetAddressesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("address_ids")
    public GroupsGetAddressesQuery addressIds(final Integer... value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("address_ids", value);
    }
    
    @ApiParam("address_ids")
    public GroupsGetAddressesQuery addressIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("address_ids", value);
    }
    
    @ApiParam("fields")
    public GroupsGetAddressesQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetAddressesQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetAddressesQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetAddressesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
