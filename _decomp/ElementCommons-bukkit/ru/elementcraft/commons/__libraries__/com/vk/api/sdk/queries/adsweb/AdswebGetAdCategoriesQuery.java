// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetAdCategoriesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetAdCategoriesQuery extends AbstractQueryBuilder<AdswebGetAdCategoriesQuery, GetAdCategoriesResponse>
{
    public AdswebGetAdCategoriesQuery(final VkApiClient client, final UserActor actor, final Integer officeId) {
        super(client, "adsweb.getAdCategories", GetAdCategoriesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.officeId(officeId);
    }
    
    public AdswebGetAdCategoriesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getAdCategories", GetAdCategoriesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("office_id")
    public AdswebGetAdCategoriesQuery officeId(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetAdCategoriesQuery, R>)this).unsafeParam("office_id", (int)value);
    }
    
    @Override
    protected AdswebGetAdCategoriesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("office_id", "access_token");
    }
}
