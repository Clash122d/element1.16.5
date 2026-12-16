// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.SearchSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.SearchType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsSearchQuery extends AbstractQueryBuilder<GroupsSearchQuery, SearchResponse>
{
    public GroupsSearchQuery(final VkApiClient client, final UserActor actor, final String q) {
        super(client, "groups.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.q(q);
    }
    
    public GroupsSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public GroupsSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("type")
    public GroupsSearchQuery type(final SearchType value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("country_id")
    public GroupsSearchQuery countryId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("country_id", (int)value);
    }
    
    @ApiParam("city_id")
    public GroupsSearchQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("future")
    public GroupsSearchQuery future(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("future", (boolean)value);
    }
    
    @ApiParam("market")
    public GroupsSearchQuery market(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("market", (boolean)value);
    }
    
    @ApiParam("sort")
    public GroupsSearchQuery sort(final SearchSort value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public GroupsSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public GroupsSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<GroupsSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected GroupsSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("q", "access_token");
    }
}
