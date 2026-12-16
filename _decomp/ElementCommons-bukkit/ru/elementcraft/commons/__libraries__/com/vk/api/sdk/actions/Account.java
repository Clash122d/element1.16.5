// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountUnregisterDeviceQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountUnbanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSetSilenceModeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSetPushSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSetOnlineQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSetOfflineQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSetInfoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountSaveProfileInfoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountRegisterDeviceQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetPushSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetProfileInfoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetInfoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetCountersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetBannedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetAppPermissionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountGetActiveOffersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountChangePasswordQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account.AccountBanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Account extends AbstractAction
{
    public Account(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("account.ban")
    public AccountBanQuery ban(final UserActor actor) {
        return new AccountBanQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.changePassword")
    public AccountChangePasswordQuery changePassword(final UserActor actor, final String newPassword) {
        return new AccountChangePasswordQuery(this.getClient(), actor, newPassword);
    }
    
    @ApiMethod("account.changePassword")
    public AccountChangePasswordQuery changePassword(final UserActor actor) {
        return new AccountChangePasswordQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getActiveOffers")
    public AccountGetActiveOffersQuery getActiveOffers(final UserActor actor) {
        return new AccountGetActiveOffersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getAppPermissions")
    public AccountGetAppPermissionsQuery getAppPermissions(final UserActor actor) {
        return new AccountGetAppPermissionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getBanned")
    public AccountGetBannedQuery getBanned(final UserActor actor) {
        return new AccountGetBannedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getCounters")
    public AccountGetCountersQuery getCounters(final UserActor actor) {
        return new AccountGetCountersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getInfo")
    public AccountGetInfoQuery getInfo(final UserActor actor) {
        return new AccountGetInfoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getProfileInfo")
    public AccountGetProfileInfoQuery getProfileInfo(final UserActor actor) {
        return new AccountGetProfileInfoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.getPushSettings")
    public AccountGetPushSettingsQuery getPushSettings(final UserActor actor) {
        return new AccountGetPushSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.registerDevice")
    public AccountRegisterDeviceQuery registerDevice(final UserActor actor, final String token, final String deviceId) {
        return new AccountRegisterDeviceQuery(this.getClient(), actor, token, deviceId);
    }
    
    @ApiMethod("account.registerDevice")
    public AccountRegisterDeviceQuery registerDevice(final UserActor actor) {
        return new AccountRegisterDeviceQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.saveProfileInfo")
    public AccountSaveProfileInfoQuery saveProfileInfo(final UserActor actor) {
        return new AccountSaveProfileInfoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.setInfo")
    public AccountSetInfoQuery setInfo(final UserActor actor) {
        return new AccountSetInfoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.setOffline")
    public AccountSetOfflineQuery setOffline(final UserActor actor) {
        return new AccountSetOfflineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.setOnline")
    public AccountSetOnlineQuery setOnline(final UserActor actor) {
        return new AccountSetOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.setPushSettings")
    public AccountSetPushSettingsQuery setPushSettings(final UserActor actor, final String deviceId) {
        return new AccountSetPushSettingsQuery(this.getClient(), actor, deviceId);
    }
    
    @ApiMethod("account.setPushSettings")
    public AccountSetPushSettingsQuery setPushSettings(final UserActor actor) {
        return new AccountSetPushSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.setSilenceMode")
    public AccountSetSilenceModeQuery setSilenceMode(final UserActor actor) {
        return new AccountSetSilenceModeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.unban")
    public AccountUnbanQuery unban(final UserActor actor) {
        return new AccountUnbanQuery(this.getClient(), actor);
    }
    
    @ApiMethod("account.unregisterDevice")
    public AccountUnregisterDeviceQuery unregisterDevice(final UserActor actor) {
        return new AccountUnregisterDeviceQuery(this.getClient(), actor);
    }
}
