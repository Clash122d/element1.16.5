// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.ChatInviteLinkResponse;

public class CreateChatSubscriptionInviteLink extends BaseRequest<CreateChatSubscriptionInviteLink, ChatInviteLinkResponse>
{
    public CreateChatSubscriptionInviteLink(final Object chatId, final Integer subscriptionPeriod, final Integer subscriptionPrice) {
        super(ChatInviteLinkResponse.class);
        this.add("chat_id", chatId);
        this.add("subscription_period", subscriptionPeriod);
        this.add("subscription_price", subscriptionPrice);
    }
    
    public CreateChatSubscriptionInviteLink name(final String name) {
        return ((BaseRequest<CreateChatSubscriptionInviteLink, R>)this).add("name", name);
    }
}
