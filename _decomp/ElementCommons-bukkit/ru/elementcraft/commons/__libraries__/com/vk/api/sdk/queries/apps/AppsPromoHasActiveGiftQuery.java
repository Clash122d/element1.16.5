// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsPromoHasActiveGiftQuery extends AbstractQueryBuilder<AppsPromoHasActiveGiftQuery, BoolResponse>
{
    public AppsPromoHasActiveGiftQuery(final VkApiClient client, final ServiceActor actor, final Integer promoId) {
        super(client, "apps.promoHasActiveGift", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.promoId(promoId);
    }
    
    public AppsPromoHasActiveGiftQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.promoHasActiveGift", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppsPromoHasActiveGiftQuery(final VkApiClient client, final UserActor actor, final Integer promoId) {
        super(client, "apps.promoHasActiveGift", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.promoId(promoId);
    }
    
    public AppsPromoHasActiveGiftQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.promoHasActiveGift", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("promo_id")
    public AppsPromoHasActiveGiftQuery promoId(final Integer value) {
        return ((AbstractQueryBuilder<AppsPromoHasActiveGiftQuery, R>)this).unsafeParam("promo_id", (int)value);
    }
    
    @ApiParam("user_id")
    public AppsPromoHasActiveGiftQuery userId(final Long value) {
        return ((AbstractQueryBuilder<AppsPromoHasActiveGiftQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected AppsPromoHasActiveGiftQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("promo_id", "access_token");
    }
}
