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

public class AdsUpdateTargetPixelQuery extends AbstractQueryBuilder<AdsUpdateTargetPixelQuery, UndefinedResponse>
{
    public AdsUpdateTargetPixelQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetPixelId, final String name, final Integer categoryId) {
        super(client, "ads.updateTargetPixel", UndefinedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetPixelId(targetPixelId);
        this.name(name);
        this.categoryId(categoryId);
    }
    
    public AdsUpdateTargetPixelQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.updateTargetPixel", UndefinedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsUpdateTargetPixelQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsUpdateTargetPixelQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_pixel_id")
    public AdsUpdateTargetPixelQuery targetPixelId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("target_pixel_id", (int)value);
    }
    
    @ApiParam("name")
    public AdsUpdateTargetPixelQuery name(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("domain")
    public AdsUpdateTargetPixelQuery domain(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("category_id")
    public AdsUpdateTargetPixelQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetPixelQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @Override
    protected AdsUpdateTargetPixelQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("name", "category_id", "target_pixel_id", "account_id", "access_token");
    }
}
