// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureSetCounterQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureSetCounterQueryWithArray;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureSendSMSNotificationQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureSendNotificationQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureGiveEventStickerQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureGetUserLevelQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureGetTransactionsHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureGetSMSHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureGetAppBalanceQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureCheckTokenQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure.SecureAddAppEventQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Secure extends AbstractAction
{
    public Secure(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("secure.addAppEvent")
    public SecureAddAppEventQuery addAppEvent(final ServiceActor actor, final Integer activityId) {
        return new SecureAddAppEventQuery(this.getClient(), actor, activityId);
    }
    
    @ApiMethod("secure.addAppEvent")
    public SecureAddAppEventQuery addAppEvent(final ServiceActor actor) {
        return new SecureAddAppEventQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.checkToken")
    public SecureCheckTokenQuery checkToken(final ServiceActor actor) {
        return new SecureCheckTokenQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.getAppBalance")
    public SecureGetAppBalanceQuery getAppBalance(final ServiceActor actor) {
        return new SecureGetAppBalanceQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.getSMSHistory")
    public SecureGetSMSHistoryQuery getSMSHistory(final ServiceActor actor) {
        return new SecureGetSMSHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.getTransactionsHistory")
    public SecureGetTransactionsHistoryQuery getTransactionsHistory(final ServiceActor actor) {
        return new SecureGetTransactionsHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.getUserLevel")
    public SecureGetUserLevelQuery getUserLevel(final ServiceActor actor, final Long... userIds) {
        return new SecureGetUserLevelQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("secure.getUserLevel")
    public SecureGetUserLevelQuery getUserLevel(final ServiceActor actor, final List<Long> userIds) {
        return new SecureGetUserLevelQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("secure.getUserLevel")
    public SecureGetUserLevelQuery getUserLevel(final ServiceActor actor) {
        return new SecureGetUserLevelQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.giveEventSticker")
    public SecureGiveEventStickerQuery giveEventSticker(final ServiceActor actor, final Integer achievementId, final Long... userIds) {
        return new SecureGiveEventStickerQuery(this.getClient(), actor, achievementId, userIds);
    }
    
    @ApiMethod("secure.giveEventSticker")
    public SecureGiveEventStickerQuery giveEventSticker(final ServiceActor actor, final Integer achievementId, final List<Long> userIds) {
        return new SecureGiveEventStickerQuery(this.getClient(), actor, achievementId, userIds);
    }
    
    @ApiMethod("secure.giveEventSticker")
    public SecureGiveEventStickerQuery giveEventSticker(final ServiceActor actor) {
        return new SecureGiveEventStickerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.sendNotification")
    public SecureSendNotificationQuery sendNotification(final ServiceActor actor, final String message) {
        return new SecureSendNotificationQuery(this.getClient(), actor, message);
    }
    
    @ApiMethod("secure.sendNotification")
    public SecureSendNotificationQuery sendNotification(final ServiceActor actor) {
        return new SecureSendNotificationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.sendSMSNotification")
    public SecureSendSMSNotificationQuery sendSMSNotification(final ServiceActor actor, final Long userId, final String message) {
        return new SecureSendSMSNotificationQuery(this.getClient(), actor, userId, message);
    }
    
    @ApiMethod("secure.sendSMSNotification")
    public SecureSendSMSNotificationQuery sendSMSNotification(final ServiceActor actor) {
        return new SecureSendSMSNotificationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("secure.setCounter")
    public SecureSetCounterQueryWithArray setCounterArray(final ServiceActor actor) {
        return new SecureSetCounterQueryWithArray(this.getClient(), actor);
    }
    
    @ApiMethod("secure.setCounter")
    public SecureSetCounterQuery setCounter(final ServiceActor actor) {
        return new SecureSetCounterQuery(this.getClient(), actor);
    }
}
