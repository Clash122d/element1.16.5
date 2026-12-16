// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.PhotoIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketSaveProductPhotoQueryWithId extends AbstractQueryBuilder<MarketSaveProductPhotoQueryWithId, PhotoIdResponse>
{
    public MarketSaveProductPhotoQueryWithId(final VkApiClient client, final UserActor actor, final String uploadResponse) {
        super(client, "market.saveProductPhoto", PhotoIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.uploadResponse(uploadResponse);
    }
    
    @ApiParam("upload_response")
    public MarketSaveProductPhotoQueryWithId uploadResponse(final String value) {
        return ((AbstractQueryBuilder<MarketSaveProductPhotoQueryWithId, R>)this).unsafeParam("upload_response", value);
    }
    
    @Override
    protected MarketSaveProductPhotoQueryWithId getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("upload_response", "access_token");
    }
}
