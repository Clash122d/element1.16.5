// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses.ResolveScreenNameResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsResolveScreenNameQuery extends AbstractQueryBuilder<UtilsResolveScreenNameQuery, ResolveScreenNameResponse>
{
    public UtilsResolveScreenNameQuery(final VkApiClient client, final GroupActor actor, final String screenName) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
        this.screenName(screenName);
    }
    
    public UtilsResolveScreenNameQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public UtilsResolveScreenNameQuery(final VkApiClient client, final ServiceActor actor, final String screenName) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.screenName(screenName);
    }
    
    public UtilsResolveScreenNameQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UtilsResolveScreenNameQuery(final VkApiClient client, final UserActor actor, final String screenName) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
        this.screenName(screenName);
    }
    
    public UtilsResolveScreenNameQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.resolveScreenName", ResolveScreenNameResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("screen_name")
    public UtilsResolveScreenNameQuery screenName(final String value) {
        return ((AbstractQueryBuilder<UtilsResolveScreenNameQuery, R>)this).unsafeParam("screen_name", value);
    }
    
    @Override
    protected UtilsResolveScreenNameQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("screen_name", "access_token");
    }
}
