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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetCategoriesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetCategoriesQuery extends AbstractQueryBuilder<AdsGetCategoriesQuery, GetCategoriesResponse>
{
    public AdsGetCategoriesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getCategories", GetCategoriesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("lang")
    public AdsGetCategoriesQuery lang(final String value) {
        return ((AbstractQueryBuilder<AdsGetCategoriesQuery, R>)this).unsafeParam("lang", value);
    }
    
    @Override
    protected AdsGetCategoriesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
