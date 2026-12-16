// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class PromoteChatMember extends BaseRequest<PromoteChatMember, BaseResponse>
{
    public PromoteChatMember(final Object chatId, final long userId) {
        super(BaseResponse.class);
        ((BaseRequest<PromoteChatMember, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
    
    public PromoteChatMember isAnonymous(final boolean isAnonymous) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("is_anonymous", isAnonymous);
    }
    
    public PromoteChatMember canManageChat(final boolean canManageChat) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_manage_chat", canManageChat);
    }
    
    public PromoteChatMember canChangeInfo(final boolean canChangeInfo) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_change_info", canChangeInfo);
    }
    
    public PromoteChatMember canPostMessages(final boolean canPostMessages) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_post_messages", canPostMessages);
    }
    
    public PromoteChatMember canEditMessages(final boolean canEditMessages) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_edit_messages", canEditMessages);
    }
    
    public PromoteChatMember canDeleteMessages(final boolean canDeleteMessages) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_delete_messages", canDeleteMessages);
    }
    
    public PromoteChatMember canPostStories(final boolean canPostStories) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_post_stories", canPostStories);
    }
    
    public PromoteChatMember canEditStories(final boolean canEditStories) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_edit_stories", canEditStories);
    }
    
    public PromoteChatMember canDeleteStories(final boolean canDeleteStories) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_delete_stories", canDeleteStories);
    }
    
    @Deprecated
    public PromoteChatMember canManageVoiceChats(final boolean canManageVoiceChats) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_manage_video_chats", canManageVoiceChats);
    }
    
    public PromoteChatMember canManageVideoChats(final boolean canManageVideoChats) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_manage_video_chats", canManageVideoChats);
    }
    
    public PromoteChatMember canInviteUsers(final boolean canInviteUsers) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_invite_users", canInviteUsers);
    }
    
    public PromoteChatMember canRestrictMembers(final boolean canRestrictMembers) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_restrict_members", canRestrictMembers);
    }
    
    public PromoteChatMember canPinMessages(final boolean canPinMessages) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_pin_messages", canPinMessages);
    }
    
    public PromoteChatMember canManageTopics(final boolean canManageTopics) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_manage_topics", canManageTopics);
    }
    
    public PromoteChatMember canPromoteMembers(final boolean canPromoteMembers) {
        return ((BaseRequest<PromoteChatMember, R>)this).add("can_promote_members", canPromoteMembers);
    }
}
