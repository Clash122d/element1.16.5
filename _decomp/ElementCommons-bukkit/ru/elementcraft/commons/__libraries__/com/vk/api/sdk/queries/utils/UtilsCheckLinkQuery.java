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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses.CheckLinkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsCheckLinkQuery extends AbstractQueryBuilder<UtilsCheckLinkQuery, CheckLinkResponse>
{
    public UtilsCheckLinkQuery(final VkApiClient client, final GroupActor actor, final String url) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.url(url);
    }
    
    public UtilsCheckLinkQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public UtilsCheckLinkQuery(final VkApiClient client, final ServiceActor actor, final String url) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.url(url);
    }
    
    public UtilsCheckLinkQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public UtilsCheckLinkQuery(final VkApiClient client, final UserActor actor, final String url) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.url(url);
    }
    
    public UtilsCheckLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("url")
    public UtilsCheckLinkQuery url(final String value) {
        return ((AbstractQueryBuilder<UtilsCheckLinkQuery, R>)this).unsafeParam("url", value);
    }
    
    @Override
    protected UtilsCheckLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("url", "access_token");
    }
}
