// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.AddAddressWorkInfoStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.AddAddressResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsAddAddressQuery extends AbstractQueryBuilder<GroupsAddAddressQuery, AddAddressResponse>
{
    public GroupsAddAddressQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final String title, final String address, final Integer cityId, final Number latitude, final Number longitude) {
        super(client, "groups.addAddress", AddAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.title(title);
        this.address(address);
        this.cityId(cityId);
        this.latitude(latitude);
        this.longitude(longitude);
    }
    
    public GroupsAddAddressQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.addAddress", AddAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsAddAddressQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String title, final String address, final Integer cityId, final Number latitude, final Number longitude) {
        super(client, "groups.addAddress", AddAddressResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.title(title);
        this.address(address);
        this.cityId(cityId);
        this.latitude(latitude);
        this.longitude(longitude);
    }
    
    public GroupsAddAddressQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.addAddress", AddAddressResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsAddAddressQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("title")
    public GroupsAddAddressQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("address")
    public GroupsAddAddressQuery address(final String value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("address", value);
    }
    
    @ApiParam("additional_address")
    public GroupsAddAddressQuery additionalAddress(final String value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("additional_address", value);
    }
    
    @ApiParam("city_id")
    public GroupsAddAddressQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("metro_id")
    public GroupsAddAddressQuery metroId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("metro_id", (int)value);
    }
    
    @ApiParam("latitude")
    public GroupsAddAddressQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public GroupsAddAddressQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("phone")
    public GroupsAddAddressQuery phone(final String value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("phone", value);
    }
    
    @ApiParam("work_info_status")
    public GroupsAddAddressQuery workInfoStatus(final AddAddressWorkInfoStatus value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("work_info_status", (EnumParam)value);
    }
    
    @ApiParam("timetable")
    public GroupsAddAddressQuery timetable(final String value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("timetable", value);
    }
    
    @ApiParam("is_main_address")
    public GroupsAddAddressQuery isMainAddress(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsAddAddressQuery, R>)this).unsafeParam("is_main_address", (boolean)value);
    }
    
    @Override
    protected GroupsAddAddressQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("address", "group_id", "city_id", "longitude", "title", "latitude", "access_token");
    }
}
