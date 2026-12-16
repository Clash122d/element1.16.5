// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesSendInteractionQuery extends AbstractQueryBuilder<StoriesSendInteractionQuery, OkResponse>
{
    public StoriesSendInteractionQuery(final VkApiClient client, final ServiceActor actor, final String accessKey) {
        super(client, "stories.sendInteraction", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.accessKey(accessKey);
    }
    
    public StoriesSendInteractionQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "stories.sendInteraction", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("access_key")
    public StoriesSendInteractionQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<StoriesSendInteractionQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @ApiParam("message")
    public StoriesSendInteractionQuery message(final String value) {
        return ((AbstractQueryBuilder<StoriesSendInteractionQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("is_broadcast")
    public StoriesSendInteractionQuery isBroadcast(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesSendInteractionQuery, R>)this).unsafeParam("is_broadcast", (boolean)value);
    }
    
    @ApiParam("is_anonymous")
    public StoriesSendInteractionQuery isAnonymous(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesSendInteractionQuery, R>)this).unsafeParam("is_anonymous", (boolean)value);
    }
    
    @ApiParam("unseen_marker")
    public StoriesSendInteractionQuery unseenMarker(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesSendInteractionQuery, R>)this).unsafeParam("unseen_marker", (boolean)value);
    }
    
    @Override
    protected StoriesSendInteractionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_key", "access_token");
    }
}
