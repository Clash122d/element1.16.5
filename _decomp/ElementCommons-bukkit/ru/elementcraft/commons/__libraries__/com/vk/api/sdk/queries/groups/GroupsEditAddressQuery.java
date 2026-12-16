// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.EditAddressWorkInfoStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.EditAddressResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsEditAddressQuery extends AbstractQueryBuilder<GroupsEditAddressQuery, EditAddressResponse>
{
    public GroupsEditAddressQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer addressId) {
        super(client, "groups.editAddress", EditAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.addressId(addressId);
    }
    
    public GroupsEditAddressQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.editAddress", EditAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsEditAddressQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer addressId) {
        super(client, "groups.editAddress", EditAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.addressId(addressId);
    }
    
    public GroupsEditAddressQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.editAddress", EditAddressResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsEditAddressQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("address_id")
    public GroupsEditAddressQuery addressId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("address_id", (int)value);
    }
    
    @ApiParam("title")
    public GroupsEditAddressQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("address")
    public GroupsEditAddressQuery address(final String value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("address", value);
    }
    
    @ApiParam("additional_address")
    public GroupsEditAddressQuery additionalAddress(final String value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("additional_address", value);
    }
    
    @ApiParam("city_id")
    public GroupsEditAddressQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("metro_id")
    public GroupsEditAddressQuery metroId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("metro_id", (int)value);
    }
    
    @ApiParam("latitude")
    public GroupsEditAddressQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public GroupsEditAddressQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("phone")
    public GroupsEditAddressQuery phone(final String value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("phone", value);
    }
    
    @ApiParam("work_info_status")
    public GroupsEditAddressQuery workInfoStatus(final EditAddressWorkInfoStatus value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("work_info_status", (EnumParam)value);
    }
    
    @ApiParam("timetable")
    public GroupsEditAddressQuery timetable(final String value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("timetable", value);
    }
    
    @ApiParam("is_main_address")
    public GroupsEditAddressQuery isMainAddress(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditAddressQuery, R>)this).unsafeParam("is_main_address", (boolean)value);
    }
    
    @Override
    protected GroupsEditAddressQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token", "address_id");
    }
}
