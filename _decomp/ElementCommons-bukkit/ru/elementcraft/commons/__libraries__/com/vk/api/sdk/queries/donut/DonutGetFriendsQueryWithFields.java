// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetMembersFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DonutGetFriendsQueryWithFields extends AbstractQueryBuilder<DonutGetFriendsQueryWithFields, GetMembersFieldsResponse>
{
    public DonutGetFriendsQueryWithFields(final VkApiClient client, final UserActor actor, final Long ownerId, final String... fields) {
        super(client, "donut.getFriends", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.fields(fields);
    }
    
    public DonutGetFriendsQueryWithFields(final VkApiClient client, final UserActor actor, final Long ownerId, final List<String> fields) {
        super(client, "donut.getFriends", GetMembersFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.fields(fields);
    }
    
    @ApiParam("owner_id")
    public DonutGetFriendsQueryWithFields ownerId(final Long value) {
        return ((AbstractQueryBuilder<DonutGetFriendsQueryWithFields, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public DonutGetFriendsQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<DonutGetFriendsQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public DonutGetFriendsQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<DonutGetFriendsQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    protected DonutGetFriendsQueryWithFields fields(final String... value) {
        return ((AbstractQueryBuilder<DonutGetFriendsQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    protected DonutGetFriendsQueryWithFields fields(final List<String> value) {
        return ((AbstractQueryBuilder<DonutGetFriendsQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected DonutGetFriendsQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
