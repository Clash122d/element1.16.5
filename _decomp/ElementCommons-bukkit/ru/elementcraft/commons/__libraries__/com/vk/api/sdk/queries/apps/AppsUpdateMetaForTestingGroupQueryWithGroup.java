// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.CreatedGroupResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsUpdateMetaForTestingGroupQueryWithGroup extends AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, CreatedGroupResponse>
{
    public AppsUpdateMetaForTestingGroupQueryWithGroup(final VkApiClient client, final ServiceActor actor, final String webview, final String name, final String... platforms) {
        super(client, "apps.updateMetaForTestingGroup", CreatedGroupResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.webview(webview);
        this.name(name);
        this.platforms(platforms);
    }
    
    public AppsUpdateMetaForTestingGroupQueryWithGroup(final VkApiClient client, final ServiceActor actor, final String webview, final String name, final List<String> platforms) {
        super(client, "apps.updateMetaForTestingGroup", CreatedGroupResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.webview(webview);
        this.name(name);
        this.platforms(platforms);
    }
    
    @ApiParam("group_id")
    public AppsUpdateMetaForTestingGroupQueryWithGroup groupId(final Long value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("webview")
    public AppsUpdateMetaForTestingGroupQueryWithGroup webview(final String value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("webview", value);
    }
    
    @ApiParam("name")
    public AppsUpdateMetaForTestingGroupQueryWithGroup name(final String value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("platforms")
    public AppsUpdateMetaForTestingGroupQueryWithGroup platforms(final String... value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("platforms", value);
    }
    
    @ApiParam("platforms")
    public AppsUpdateMetaForTestingGroupQueryWithGroup platforms(final List<String> value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("platforms", value);
    }
    
    @ApiParam("user_ids")
    public AppsUpdateMetaForTestingGroupQueryWithGroup userIds(final Long... value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public AppsUpdateMetaForTestingGroupQueryWithGroup userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<AppsUpdateMetaForTestingGroupQueryWithGroup, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected AppsUpdateMetaForTestingGroupQueryWithGroup getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("platforms", "name", "webview", "access_token");
    }
}
