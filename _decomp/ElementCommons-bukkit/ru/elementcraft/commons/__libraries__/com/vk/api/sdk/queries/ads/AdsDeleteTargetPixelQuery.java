// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.UndefinedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsDeleteTargetPixelQuery extends AbstractQueryBuilder<AdsDeleteTargetPixelQuery, UndefinedResponse>
{
    public AdsDeleteTargetPixelQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetPixelId) {
        super(client, "ads.deleteTargetPixel", UndefinedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetPixelId(targetPixelId);
    }
    
    public AdsDeleteTargetPixelQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.deleteTargetPixel", UndefinedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsDeleteTargetPixelQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetPixelQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsDeleteTargetPixelQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetPixelQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_pixel_id")
    public AdsDeleteTargetPixelQuery targetPixelId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetPixelQuery, R>)this).unsafeParam("target_pixel_id", (int)value);
    }
    
    @Override
    protected AdsDeleteTargetPixelQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("target_pixel_id", "account_id", "access_token");
    }
}
