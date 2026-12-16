// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.CheckLinkLinkType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.CheckLinkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsCheckLinkQuery extends AbstractQueryBuilder<AdsCheckLinkQuery, CheckLinkResponse>
{
    public AdsCheckLinkQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final CheckLinkLinkType linkType, final String linkUrl) {
        super(client, "ads.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.linkType(linkType);
        this.linkUrl(linkUrl);
    }
    
    public AdsCheckLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.checkLink", CheckLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsCheckLinkQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCheckLinkQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("link_type")
    public AdsCheckLinkQuery linkType(final CheckLinkLinkType value) {
        return ((AbstractQueryBuilder<AdsCheckLinkQuery, R>)this).unsafeParam("link_type", (EnumParam)value);
    }
    
    @ApiParam("link_url")
    public AdsCheckLinkQuery linkUrl(final String value) {
        return ((AbstractQueryBuilder<AdsCheckLinkQuery, R>)this).unsafeParam("link_url", value);
    }
    
    @ApiParam("campaign_id")
    public AdsCheckLinkQuery campaignId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCheckLinkQuery, R>)this).unsafeParam("campaign_id", (int)value);
    }
    
    @Override
    protected AdsCheckLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("link_type", "link_url", "account_id", "access_token");
    }
}
