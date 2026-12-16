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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetMusiciansResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetMusiciansQuery extends AbstractQueryBuilder<AdsGetMusiciansQuery, GetMusiciansResponse>
{
    public AdsGetMusiciansQuery(final VkApiClient client, final UserActor actor, final String artistName) {
        super(client, "ads.getMusicians", GetMusiciansResponse.class);
        this.accessToken(actor.getAccessToken());
        this.artistName(artistName);
    }
    
    public AdsGetMusiciansQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getMusicians", GetMusiciansResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("artist_name")
    public AdsGetMusiciansQuery artistName(final String value) {
        return ((AbstractQueryBuilder<AdsGetMusiciansQuery, R>)this).unsafeParam("artist_name", value);
    }
    
    @Override
    protected AdsGetMusiciansQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("artist_name", "access_token");
    }
}
