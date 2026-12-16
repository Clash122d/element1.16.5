// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.CreateSubtype;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.CreateType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.CreateResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsCreateQuery extends AbstractQueryBuilder<GroupsCreateQuery, CreateResponse>
{
    public GroupsCreateQuery(final VkApiClient client, final UserActor actor, final String title) {
        super(client, "groups.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.title(title);
    }
    
    public GroupsCreateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("title")
    public GroupsCreateQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public GroupsCreateQuery description(final String value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("type")
    public GroupsCreateQuery type(final CreateType value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("public_category")
    public GroupsCreateQuery publicCategory(final Integer value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("public_category", (int)value);
    }
    
    @ApiParam("public_subcategory")
    public GroupsCreateQuery publicSubcategory(final Integer value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("public_subcategory", (int)value);
    }
    
    @ApiParam("subtype")
    public GroupsCreateQuery subtype(final CreateSubtype value) {
        return ((AbstractQueryBuilder<GroupsCreateQuery, R>)this).unsafeParam("subtype", (EnumParam)value);
    }
    
    @Override
    protected GroupsCreateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("title", "access_token");
    }
}
