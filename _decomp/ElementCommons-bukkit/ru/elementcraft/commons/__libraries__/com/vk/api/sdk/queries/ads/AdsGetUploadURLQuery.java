// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetUploadURLAdFormat;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetUploadURLQuery extends AbstractQueryBuilder<AdsGetUploadURLQuery, String>
{
    public AdsGetUploadURLQuery(final VkApiClient client, final UserActor actor, final GetUploadURLAdFormat adFormat) {
        super(client, "ads.getUploadURL", String.class);
        this.accessToken(actor.getAccessToken());
        this.adFormat(adFormat);
    }
    
    public AdsGetUploadURLQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getUploadURL", String.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("ad_format")
    public AdsGetUploadURLQuery adFormat(final GetUploadURLAdFormat value) {
        return ((AbstractQueryBuilder<AdsGetUploadURLQuery, R>)this).unsafeParam("ad_format", (EnumParam)value);
    }
    
    @ApiParam("icon")
    public AdsGetUploadURLQuery icon(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetUploadURLQuery, R>)this).unsafeParam("icon", (int)value);
    }
    
    @Override
    protected AdsGetUploadURLQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ad_format", "access_token");
    }
}
