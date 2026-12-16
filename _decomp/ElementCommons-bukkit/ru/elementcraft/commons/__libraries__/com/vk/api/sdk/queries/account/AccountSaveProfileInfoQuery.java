// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.SaveProfileInfoBdateVisibility;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.SaveProfileInfoRelation;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.SaveProfileInfoSex;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.SaveProfileInfoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountSaveProfileInfoQuery extends AbstractQueryBuilder<AccountSaveProfileInfoQuery, SaveProfileInfoResponse>
{
    public AccountSaveProfileInfoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.saveProfileInfo", SaveProfileInfoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("first_name")
    public AccountSaveProfileInfoQuery firstName(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("first_name", value);
    }
    
    @ApiParam("last_name")
    public AccountSaveProfileInfoQuery lastName(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("last_name", value);
    }
    
    @ApiParam("maiden_name")
    public AccountSaveProfileInfoQuery maidenName(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("maiden_name", value);
    }
    
    @ApiParam("screen_name")
    public AccountSaveProfileInfoQuery screenName(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("screen_name", value);
    }
    
    @ApiParam("cancel_request_id")
    public AccountSaveProfileInfoQuery cancelRequestId(final Integer value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("cancel_request_id", (int)value);
    }
    
    @ApiParam("sex")
    public AccountSaveProfileInfoQuery sex(final SaveProfileInfoSex value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("sex", (EnumParam)value);
    }
    
    @ApiParam("relation")
    public AccountSaveProfileInfoQuery relation(final SaveProfileInfoRelation value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("relation", (EnumParam)value);
    }
    
    @ApiParam("relation_partner_id")
    public AccountSaveProfileInfoQuery relationPartnerId(final Long value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("relation_partner_id", value);
    }
    
    @ApiParam("bdate")
    public AccountSaveProfileInfoQuery bdate(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("bdate", value);
    }
    
    @ApiParam("bdate_visibility")
    public AccountSaveProfileInfoQuery bdateVisibility(final SaveProfileInfoBdateVisibility value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("bdate_visibility", (EnumParam)value);
    }
    
    @ApiParam("home_town")
    public AccountSaveProfileInfoQuery homeTown(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("home_town", value);
    }
    
    @ApiParam("country_id")
    public AccountSaveProfileInfoQuery countryId(final Integer value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("country_id", (int)value);
    }
    
    @ApiParam("city_id")
    public AccountSaveProfileInfoQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("status")
    public AccountSaveProfileInfoQuery status(final String value) {
        return ((AbstractQueryBuilder<AccountSaveProfileInfoQuery, R>)this).unsafeParam("status", value);
    }
    
    @Override
    protected AccountSaveProfileInfoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
