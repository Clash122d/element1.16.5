// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Fields;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Filter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetQuery extends AbstractQueryBuilder<GroupsGetQuery, GetResponse>
{
    public GroupsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public GroupsGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public GroupsGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public GroupsGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public GroupsGetQuery filter(final Filter... value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("filter", (EnumParam[])value);
    }
    
    @ApiParam("filter")
    public GroupsGetQuery filter(final List<Filter> value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("filter", value);
    }
    
    @ApiParam("fields")
    public GroupsGetQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
