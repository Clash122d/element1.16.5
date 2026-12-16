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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.CreateTargetPixelResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsCreateTargetPixelQuery extends AbstractQueryBuilder<AdsCreateTargetPixelQuery, CreateTargetPixelResponse>
{
    public AdsCreateTargetPixelQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String name, final Integer categoryId) {
        super(client, "ads.createTargetPixel", CreateTargetPixelResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.name(name);
        this.categoryId(categoryId);
    }
    
    public AdsCreateTargetPixelQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.createTargetPixel", CreateTargetPixelResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsCreateTargetPixelQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetPixelQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsCreateTargetPixelQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetPixelQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("name")
    public AdsCreateTargetPixelQuery name(final String value) {
        return ((AbstractQueryBuilder<AdsCreateTargetPixelQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("domain")
    public AdsCreateTargetPixelQuery domain(final String value) {
        return ((AbstractQueryBuilder<AdsCreateTargetPixelQuery, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("category_id")
    public AdsCreateTargetPixelQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetPixelQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @Override
    protected AdsCreateTargetPixelQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("name", "category_id", "account_id", "access_token");
    }
}
