// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.GetResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersGetQuery extends AbstractQueryBuilder<UsersGetQuery, List<GetResponse>>
{
    public UsersGetQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "users.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public UsersGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "users.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UsersGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "users.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name_case")
    public UsersGetQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("from_group_id")
    public UsersGetQuery fromGroupId(final Long value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("from_group_id", value);
    }
    
    @ApiParam("user_ids")
    public UsersGetQuery userIds(final String... value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public UsersGetQuery userIds(final List<String> value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("fields")
    public UsersGetQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public UsersGetQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected UsersGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
