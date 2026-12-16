// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveAddLinkQuery extends AbstractQueryBuilder<FaveAddLinkQuery, OkResponse>
{
    public FaveAddLinkQuery(final VkApiClient client, final UserActor actor, final String link) {
        super(client, "fave.addLink", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.link(link);
    }
    
    public FaveAddLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.addLink", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("link")
    public FaveAddLinkQuery link(final String value) {
        return ((AbstractQueryBuilder<FaveAddLinkQuery, R>)this).unsafeParam("link", value);
    }
    
    @Override
    protected FaveAddLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("link", "access_token");
    }
}
