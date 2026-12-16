// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetStatisticsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetSitesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetFraudHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetAdUnitsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetAdUnitCodeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb.AdswebGetAdCategoriesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Adsweb extends AbstractAction
{
    public Adsweb(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("adsweb.getAdCategories")
    public AdswebGetAdCategoriesQuery getAdCategories(final UserActor actor, final Integer officeId) {
        return new AdswebGetAdCategoriesQuery(this.getClient(), actor, officeId);
    }
    
    @ApiMethod("adsweb.getAdCategories")
    public AdswebGetAdCategoriesQuery getAdCategories(final UserActor actor) {
        return new AdswebGetAdCategoriesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("adsweb.getAdUnitCode")
    public AdswebGetAdUnitCodeQuery getAdUnitCode(final UserActor actor) {
        return new AdswebGetAdUnitCodeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("adsweb.getAdUnits")
    public AdswebGetAdUnitsQuery getAdUnits(final UserActor actor, final Integer officeId) {
        return new AdswebGetAdUnitsQuery(this.getClient(), actor, officeId);
    }
    
    @ApiMethod("adsweb.getAdUnits")
    public AdswebGetAdUnitsQuery getAdUnits(final UserActor actor) {
        return new AdswebGetAdUnitsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("adsweb.getFraudHistory")
    public AdswebGetFraudHistoryQuery getFraudHistory(final UserActor actor, final Integer officeId) {
        return new AdswebGetFraudHistoryQuery(this.getClient(), actor, officeId);
    }
    
    @ApiMethod("adsweb.getFraudHistory")
    public AdswebGetFraudHistoryQuery getFraudHistory(final UserActor actor) {
        return new AdswebGetFraudHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("adsweb.getSites")
    public AdswebGetSitesQuery getSites(final UserActor actor, final Integer officeId) {
        return new AdswebGetSitesQuery(this.getClient(), actor, officeId);
    }
    
    @ApiMethod("adsweb.getSites")
    public AdswebGetSitesQuery getSites(final UserActor actor) {
        return new AdswebGetSitesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("adsweb.getStatistics")
    public AdswebGetStatisticsQuery getStatistics(final UserActor actor, final Integer officeId, final String idsType, final String ids, final String period, final String dateFrom, final String dateTo) {
        return new AdswebGetStatisticsQuery(this.getClient(), actor, officeId, idsType, ids, period, dateFrom, dateTo);
    }
    
    @ApiMethod("adsweb.getStatistics")
    public AdswebGetStatisticsQuery getStatistics(final UserActor actor) {
        return new AdswebGetStatisticsQuery(this.getClient(), actor);
    }
}
