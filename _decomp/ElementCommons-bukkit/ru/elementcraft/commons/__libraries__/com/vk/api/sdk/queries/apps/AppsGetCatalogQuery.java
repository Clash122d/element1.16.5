// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetCatalogFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.GetCatalogSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.GetCatalogResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsGetCatalogQuery extends AbstractQueryBuilder<AppsGetCatalogQuery, GetCatalogResponse>
{
    public AppsGetCatalogQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.getCatalog", GetCatalogResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppsGetCatalogQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.getCatalog", GetCatalogResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("sort")
    public AppsGetCatalogQuery sort(final GetCatalogSort value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public AppsGetCatalogQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public AppsGetCatalogQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("platform")
    public AppsGetCatalogQuery platform(final String value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("platform", value);
    }
    
    @ApiParam("extended")
    public AppsGetCatalogQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("return_friends")
    public AppsGetCatalogQuery returnFriends(final Boolean value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("return_friends", (boolean)value);
    }
    
    @ApiParam("name_case")
    public AppsGetCatalogQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("q")
    public AppsGetCatalogQuery q(final String value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("genre_id")
    public AppsGetCatalogQuery genreId(final Integer value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("genre_id", (int)value);
    }
    
    @ApiParam("filter")
    public AppsGetCatalogQuery filter(final GetCatalogFilter value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public AppsGetCatalogQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public AppsGetCatalogQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<AppsGetCatalogQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AppsGetCatalogQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
