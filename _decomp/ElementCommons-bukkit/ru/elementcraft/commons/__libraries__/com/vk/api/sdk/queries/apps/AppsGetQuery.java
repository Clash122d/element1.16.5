// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.AppFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetPlatform;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetQuery extends AbstractQueryBuilder<AppsGetQuery, GetResponse>
{
    public AppsGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("app_id")
    public AppsGetQuery appId(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("app_id", (int)value);
    }
    
    @ApiParam("platform")
    public AppsGetQuery platform(final GetPlatform value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("platform", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public AppsGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("return_friends")
    public AppsGetQuery returnFriends(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("return_friends", (boolean)value);
    }
    
    @ApiParam("name_case")
    public AppsGetQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("app_ids")
    public AppsGetQuery appIds(final Integer... value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("app_ids", value);
    }
    
    @ApiParam("app_ids")
    public AppsGetQuery appIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("app_ids", value);
    }
    
    @ApiParam("fields")
    public AppsGetQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public AppsGetQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("app_fields")
    public AppsGetQuery appFields(final AppFields... value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("app_fields", (EnumParam[])value);
    }
    
    @ApiParam("app_fields")
    public AppsGetQuery appFields(final List<AppFields> value) {
        return ((AbstractQueryBuilder<AppsGetQuery, R>)this).unsafeParam("app_fields", value);
    }
    
    @Override
    protected AppsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
