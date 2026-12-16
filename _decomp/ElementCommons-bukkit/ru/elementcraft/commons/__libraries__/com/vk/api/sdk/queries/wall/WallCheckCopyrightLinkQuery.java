// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallCheckCopyrightLinkQuery extends AbstractQueryBuilder<WallCheckCopyrightLinkQuery, BoolResponse>
{
    public WallCheckCopyrightLinkQuery(final VkApiClient client, final UserActor actor, final String link) {
        super(client, "wall.checkCopyrightLink", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.link(link);
    }
    
    public WallCheckCopyrightLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.checkCopyrightLink", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("link")
    public WallCheckCopyrightLinkQuery link(final String value) {
        return ((AbstractQueryBuilder<WallCheckCopyrightLinkQuery, R>)this).unsafeParam("link", value);
    }
    
    @Override
    protected WallCheckCopyrightLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("link", "access_token");
    }
}
