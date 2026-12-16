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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetObjectExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetQueryWithObjectExtended extends AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, GetObjectExtendedResponse>
{
    public GroupsGetQueryWithObjectExtended(final VkApiClient client, final UserActor actor) {
        super(client, "groups.get", GetObjectExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("user_id")
    public GroupsGetQueryWithObjectExtended userId(final Long value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("extended")
    public GroupsGetQueryWithObjectExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("offset")
    public GroupsGetQueryWithObjectExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsGetQueryWithObjectExtended count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public GroupsGetQueryWithObjectExtended filter(final Filter... value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("filter", (EnumParam[])value);
    }
    
    @ApiParam("filter")
    public GroupsGetQueryWithObjectExtended filter(final List<Filter> value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("filter", value);
    }
    
    @ApiParam("fields")
    public GroupsGetQueryWithObjectExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public GroupsGetQueryWithObjectExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<GroupsGetQueryWithObjectExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected GroupsGetQueryWithObjectExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
