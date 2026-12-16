// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetMusiciansResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetMusiciansByIdsQuery extends AbstractQueryBuilder<AdsGetMusiciansByIdsQuery, GetMusiciansResponse>
{
    public AdsGetMusiciansByIdsQuery(final VkApiClient client, final UserActor actor, final Long... ids) {
        super(client, "ads.getMusiciansByIds", GetMusiciansResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ids(ids);
    }
    
    public AdsGetMusiciansByIdsQuery(final VkApiClient client, final UserActor actor, final List<Long> ids) {
        super(client, "ads.getMusiciansByIds", GetMusiciansResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ids(ids);
    }
    
    public AdsGetMusiciansByIdsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getMusiciansByIds", GetMusiciansResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("ids")
    public AdsGetMusiciansByIdsQuery ids(final Long... value) {
        return ((AbstractQueryBuilder<AdsGetMusiciansByIdsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("ids")
    public AdsGetMusiciansByIdsQuery ids(final List<Long> value) {
        return ((AbstractQueryBuilder<AdsGetMusiciansByIdsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @Override
    protected AdsGetMusiciansByIdsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids", "access_token");
    }
}
