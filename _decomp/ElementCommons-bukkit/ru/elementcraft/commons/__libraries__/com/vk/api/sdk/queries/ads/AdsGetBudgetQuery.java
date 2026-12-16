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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetBudgetQuery extends AbstractQueryBuilder<AdsGetBudgetQuery, String>
{
    public AdsGetBudgetQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getBudget", String.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetBudgetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getBudget", String.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetBudgetQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetBudgetQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @Override
    protected AdsGetBudgetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
