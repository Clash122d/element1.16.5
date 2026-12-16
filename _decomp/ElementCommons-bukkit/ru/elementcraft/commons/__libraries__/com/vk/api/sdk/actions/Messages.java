// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesUnpinQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSetChatPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSetActivityQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSendReactionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSendMessageEventAnswerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSendQueryWithDeprecated;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSendQueryWithUserIds;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSearchConversationsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSearchConversationsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSearchQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesRemoveChatUserQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesPinQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesMarkReactionsAsReadQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesMarkAsReadQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesMarkAsImportantConversationQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesMarkAsImportantQueryWithDeprecated;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesMarkAsAnsweredConversationQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesJoinChatByInviteLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesIsMessagesFromGroupAllowedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetReactionsAssetsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetReactedPeersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetMessagesReactionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetLongPollServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetLongPollHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetLastActivityQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetInviteLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetInviteLinkQueryWithByOwner;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetIntentUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetIntentUsersIntent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetImportantMessagesQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetImportantMessagesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetHistoryAttachmentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetHistoryQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetHistoryQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetConversationsByIdQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetConversationsByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetConversationsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetConversationMembersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetChatPreviewQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetChatQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetChatQueryWithChatIds;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetChatQueryWithChatIdsFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetChatQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetByIdQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetByConversationMessageIdQueryWithExtended;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesGetByConversationMessageIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesEditChatQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesDenyMessagesFromGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesDeleteReactionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesDeleteConversationQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesDeleteChatPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesDeleteQueryWithFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesCreateChatQueryWithWithpeerids;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesAllowMessagesFromGroupQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesAddChatUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages.MessagesAddChatUserQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Messages extends AbstractAction
{
    public Messages(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("messages.addChatUser")
    public MessagesAddChatUserQuery addChatUser(final UserActor actor, final Integer chatId) {
        return new MessagesAddChatUserQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.addChatUser")
    public MessagesAddChatUserQuery addChatUser(final UserActor actor) {
        return new MessagesAddChatUserQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.addChatUsers")
    public MessagesAddChatUsersQuery addChatUsers(final UserActor actor) {
        return new MessagesAddChatUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.allowMessagesFromGroup")
    public MessagesAllowMessagesFromGroupQuery allowMessagesFromGroup(final UserActor actor, final Long groupId) {
        return new MessagesAllowMessagesFromGroupQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("messages.allowMessagesFromGroup")
    public MessagesAllowMessagesFromGroupQuery allowMessagesFromGroup(final UserActor actor) {
        return new MessagesAllowMessagesFromGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.createChat")
    public MessagesCreateChatQueryWithWithpeerids createChatWithpeerids(final UserActor actor) {
        return new MessagesCreateChatQueryWithWithpeerids(this.getClient(), actor);
    }
    
    @ApiMethod("messages.createChat")
    public MessagesCreateChatQueryWithWithpeerids createChatWithpeerids(final GroupActor actor) {
        return new MessagesCreateChatQueryWithWithpeerids(this.getClient(), actor);
    }
    
    @ApiMethod("messages.delete")
    public MessagesDeleteQueryWithFull deleteFull(final UserActor actor) {
        return new MessagesDeleteQueryWithFull(this.getClient(), actor);
    }
    
    @ApiMethod("messages.delete")
    public MessagesDeleteQueryWithFull deleteFull(final GroupActor actor) {
        return new MessagesDeleteQueryWithFull(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteChatPhoto")
    public MessagesDeleteChatPhotoQuery deleteChatPhoto(final UserActor actor, final Integer chatId) {
        return new MessagesDeleteChatPhotoQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.deleteChatPhoto")
    public MessagesDeleteChatPhotoQuery deleteChatPhoto(final UserActor actor) {
        return new MessagesDeleteChatPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteChatPhoto")
    public MessagesDeleteChatPhotoQuery deleteChatPhoto(final GroupActor actor, final Integer chatId) {
        return new MessagesDeleteChatPhotoQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.deleteChatPhoto")
    public MessagesDeleteChatPhotoQuery deleteChatPhoto(final GroupActor actor) {
        return new MessagesDeleteChatPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteConversation")
    public MessagesDeleteConversationQuery deleteConversation(final UserActor actor) {
        return new MessagesDeleteConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteConversation")
    public MessagesDeleteConversationQuery deleteConversation(final GroupActor actor) {
        return new MessagesDeleteConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteReaction")
    public MessagesDeleteReactionQuery deleteReaction(final UserActor actor, final Long peerId, final Integer cmid) {
        return new MessagesDeleteReactionQuery(this.getClient(), actor, peerId, cmid);
    }
    
    @ApiMethod("messages.deleteReaction")
    public MessagesDeleteReactionQuery deleteReaction(final UserActor actor) {
        return new MessagesDeleteReactionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.deleteReaction")
    public MessagesDeleteReactionQuery deleteReaction(final GroupActor actor, final Long peerId, final Integer cmid) {
        return new MessagesDeleteReactionQuery(this.getClient(), actor, peerId, cmid);
    }
    
    @ApiMethod("messages.deleteReaction")
    public MessagesDeleteReactionQuery deleteReaction(final GroupActor actor) {
        return new MessagesDeleteReactionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.denyMessagesFromGroup")
    public MessagesDenyMessagesFromGroupQuery denyMessagesFromGroup(final UserActor actor, final Long groupId) {
        return new MessagesDenyMessagesFromGroupQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("messages.denyMessagesFromGroup")
    public MessagesDenyMessagesFromGroupQuery denyMessagesFromGroup(final UserActor actor) {
        return new MessagesDenyMessagesFromGroupQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.edit")
    public MessagesEditQuery edit(final UserActor actor, final Long peerId) {
        return new MessagesEditQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.edit")
    public MessagesEditQuery edit(final UserActor actor) {
        return new MessagesEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.edit")
    public MessagesEditQuery edit(final GroupActor actor, final Long peerId) {
        return new MessagesEditQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.edit")
    public MessagesEditQuery edit(final GroupActor actor) {
        return new MessagesEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.editChat")
    public MessagesEditChatQuery editChat(final UserActor actor, final Integer chatId) {
        return new MessagesEditChatQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.editChat")
    public MessagesEditChatQuery editChat(final UserActor actor) {
        return new MessagesEditChatQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.editChat")
    public MessagesEditChatQuery editChat(final GroupActor actor, final Integer chatId) {
        return new MessagesEditChatQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.editChat")
    public MessagesEditChatQuery editChat(final GroupActor actor) {
        return new MessagesEditChatQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final UserActor actor, final Long peerId, final Integer... conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final UserActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final UserActor actor) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final GroupActor actor, final Long peerId, final Integer... conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final GroupActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQuery getByConversationMessageId(final GroupActor actor) {
        return new MessagesGetByConversationMessageIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQueryWithExtended getByConversationMessageIdExtended(final UserActor actor, final Long peerId, final Integer... conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQueryWithExtended(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQueryWithExtended getByConversationMessageIdExtended(final UserActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQueryWithExtended(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQueryWithExtended getByConversationMessageIdExtended(final GroupActor actor, final Long peerId, final Integer... conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQueryWithExtended(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getByConversationMessageId")
    public MessagesGetByConversationMessageIdQueryWithExtended getByConversationMessageIdExtended(final GroupActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        return new MessagesGetByConversationMessageIdQueryWithExtended(this.getClient(), actor, peerId, conversationMessageIds);
    }
    
    @ApiMethod("messages.getById")
    public MessagesGetByIdQuery getById(final UserActor actor) {
        return new MessagesGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getById")
    public MessagesGetByIdQuery getById(final GroupActor actor) {
        return new MessagesGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getById")
    public MessagesGetByIdQueryWithExtended getByIdExtended(final UserActor actor) {
        return new MessagesGetByIdQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getById")
    public MessagesGetByIdQueryWithExtended getByIdExtended(final GroupActor actor) {
        return new MessagesGetByIdQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getChat")
    public MessagesGetChatQuery getChat(final UserActor actor) {
        return new MessagesGetChatQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getChat")
    public MessagesGetChatQueryWithChatIdsFields getChatChatIdsFields(final UserActor actor) {
        return new MessagesGetChatQueryWithChatIdsFields(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getChat")
    public MessagesGetChatQueryWithChatIds getChatWithChatIds(final UserActor actor, final List<Integer> chatIds) {
        return new MessagesGetChatQueryWithChatIds(this.getClient(), actor, chatIds);
    }
    
    @ApiMethod("messages.getChat")
    public MessagesGetChatQueryWithFields getChatWithFields(final UserActor actor, final List<Fields> fields) {
        return new MessagesGetChatQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("messages.getChatPreview")
    public MessagesGetChatPreviewQuery getChatPreview(final UserActor actor) {
        return new MessagesGetChatPreviewQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversationMembers")
    public MessagesGetConversationMembersQuery getConversationMembers(final UserActor actor, final Long peerId) {
        return new MessagesGetConversationMembersQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getConversationMembers")
    public MessagesGetConversationMembersQuery getConversationMembers(final UserActor actor) {
        return new MessagesGetConversationMembersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversationMembers")
    public MessagesGetConversationMembersQuery getConversationMembers(final GroupActor actor, final Long peerId) {
        return new MessagesGetConversationMembersQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getConversationMembers")
    public MessagesGetConversationMembersQuery getConversationMembers(final GroupActor actor) {
        return new MessagesGetConversationMembersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversations")
    public MessagesGetConversationsQuery getConversations(final UserActor actor) {
        return new MessagesGetConversationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversations")
    public MessagesGetConversationsQuery getConversations(final GroupActor actor) {
        return new MessagesGetConversationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final UserActor actor, final Long... peerIds) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final UserActor actor, final List<Long> peerIds) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final UserActor actor) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final GroupActor actor, final Long... peerIds) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final GroupActor actor, final List<Long> peerIds) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQuery getConversationsById(final GroupActor actor) {
        return new MessagesGetConversationsByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQueryWithExtended getConversationsByIdExtended(final UserActor actor, final Long... peerIds) {
        return new MessagesGetConversationsByIdQueryWithExtended(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQueryWithExtended getConversationsByIdExtended(final UserActor actor, final List<Long> peerIds) {
        return new MessagesGetConversationsByIdQueryWithExtended(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQueryWithExtended getConversationsByIdExtended(final GroupActor actor, final Long... peerIds) {
        return new MessagesGetConversationsByIdQueryWithExtended(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getConversationsById")
    public MessagesGetConversationsByIdQueryWithExtended getConversationsByIdExtended(final GroupActor actor, final List<Long> peerIds) {
        return new MessagesGetConversationsByIdQueryWithExtended(this.getClient(), actor, peerIds);
    }
    
    @ApiMethod("messages.getHistory")
    public MessagesGetHistoryQuery getHistory(final UserActor actor) {
        return new MessagesGetHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getHistory")
    public MessagesGetHistoryQuery getHistory(final GroupActor actor) {
        return new MessagesGetHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getHistory")
    public MessagesGetHistoryQueryWithExtended getHistoryExtended(final UserActor actor) {
        return new MessagesGetHistoryQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getHistory")
    public MessagesGetHistoryQueryWithExtended getHistoryExtended(final GroupActor actor) {
        return new MessagesGetHistoryQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getHistoryAttachments")
    public MessagesGetHistoryAttachmentsQuery getHistoryAttachments(final UserActor actor) {
        return new MessagesGetHistoryAttachmentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getHistoryAttachments")
    public MessagesGetHistoryAttachmentsQuery getHistoryAttachments(final GroupActor actor) {
        return new MessagesGetHistoryAttachmentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getImportantMessages")
    public MessagesGetImportantMessagesQuery getImportantMessages(final UserActor actor) {
        return new MessagesGetImportantMessagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getImportantMessages")
    public MessagesGetImportantMessagesQuery getImportantMessages(final GroupActor actor) {
        return new MessagesGetImportantMessagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getImportantMessages")
    public MessagesGetImportantMessagesQueryWithExtended getImportantMessagesExtended(final UserActor actor) {
        return new MessagesGetImportantMessagesQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getImportantMessages")
    public MessagesGetImportantMessagesQueryWithExtended getImportantMessagesExtended(final GroupActor actor) {
        return new MessagesGetImportantMessagesQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getIntentUsers")
    public MessagesGetIntentUsersQuery getIntentUsers(final GroupActor actor, final GetIntentUsersIntent intent) {
        return new MessagesGetIntentUsersQuery(this.getClient(), actor, intent);
    }
    
    @ApiMethod("messages.getIntentUsers")
    public MessagesGetIntentUsersQuery getIntentUsers(final GroupActor actor) {
        return new MessagesGetIntentUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQueryWithByOwner getInviteLinkByOwner(final UserActor actor, final Long peerId) {
        return new MessagesGetInviteLinkQueryWithByOwner(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQueryWithByOwner getInviteLinkByOwner(final GroupActor actor, final Long peerId) {
        return new MessagesGetInviteLinkQueryWithByOwner(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQuery getInviteLink(final UserActor actor, final Long peerId) {
        return new MessagesGetInviteLinkQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQuery getInviteLink(final UserActor actor) {
        return new MessagesGetInviteLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQuery getInviteLink(final GroupActor actor, final Long peerId) {
        return new MessagesGetInviteLinkQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.getInviteLink")
    public MessagesGetInviteLinkQuery getInviteLink(final GroupActor actor) {
        return new MessagesGetInviteLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getLastActivity")
    public MessagesGetLastActivityQuery getLastActivity(final UserActor actor, final Long userId) {
        return new MessagesGetLastActivityQuery(this.getClient(), actor, userId);
    }
    
    @ApiMethod("messages.getLastActivity")
    public MessagesGetLastActivityQuery getLastActivity(final UserActor actor) {
        return new MessagesGetLastActivityQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getLongPollHistory")
    public MessagesGetLongPollHistoryQuery getLongPollHistory(final UserActor actor) {
        return new MessagesGetLongPollHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getLongPollHistory")
    public MessagesGetLongPollHistoryQuery getLongPollHistory(final GroupActor actor) {
        return new MessagesGetLongPollHistoryQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getLongPollServer")
    public MessagesGetLongPollServerQuery getLongPollServer(final UserActor actor) {
        return new MessagesGetLongPollServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getLongPollServer")
    public MessagesGetLongPollServerQuery getLongPollServer(final GroupActor actor) {
        return new MessagesGetLongPollServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final UserActor actor, final Long peerId, final Integer... cmids) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor, peerId, cmids);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final UserActor actor, final Long peerId, final List<Integer> cmids) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor, peerId, cmids);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final UserActor actor) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final GroupActor actor, final Long peerId, final Integer... cmids) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor, peerId, cmids);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final GroupActor actor, final Long peerId, final List<Integer> cmids) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor, peerId, cmids);
    }
    
    @ApiMethod("messages.getMessagesReactions")
    public MessagesGetMessagesReactionsQuery getMessagesReactions(final GroupActor actor) {
        return new MessagesGetMessagesReactionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getReactedPeers")
    public MessagesGetReactedPeersQuery getReactedPeers(final UserActor actor, final Long peerId, final Integer cmid) {
        return new MessagesGetReactedPeersQuery(this.getClient(), actor, peerId, cmid);
    }
    
    @ApiMethod("messages.getReactedPeers")
    public MessagesGetReactedPeersQuery getReactedPeers(final UserActor actor) {
        return new MessagesGetReactedPeersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getReactedPeers")
    public MessagesGetReactedPeersQuery getReactedPeers(final GroupActor actor, final Long peerId, final Integer cmid) {
        return new MessagesGetReactedPeersQuery(this.getClient(), actor, peerId, cmid);
    }
    
    @ApiMethod("messages.getReactedPeers")
    public MessagesGetReactedPeersQuery getReactedPeers(final GroupActor actor) {
        return new MessagesGetReactedPeersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.getReactionsAssets")
    public MessagesGetReactionsAssetsQuery getReactionsAssets(final UserActor actor) {
        return new MessagesGetReactionsAssetsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.isMessagesFromGroupAllowed")
    public MessagesIsMessagesFromGroupAllowedQuery isMessagesFromGroupAllowed(final UserActor actor, final Long groupId, final Long userId) {
        return new MessagesIsMessagesFromGroupAllowedQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("messages.isMessagesFromGroupAllowed")
    public MessagesIsMessagesFromGroupAllowedQuery isMessagesFromGroupAllowed(final UserActor actor) {
        return new MessagesIsMessagesFromGroupAllowedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.isMessagesFromGroupAllowed")
    public MessagesIsMessagesFromGroupAllowedQuery isMessagesFromGroupAllowed(final GroupActor actor, final Long groupId, final Long userId) {
        return new MessagesIsMessagesFromGroupAllowedQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("messages.isMessagesFromGroupAllowed")
    public MessagesIsMessagesFromGroupAllowedQuery isMessagesFromGroupAllowed(final GroupActor actor) {
        return new MessagesIsMessagesFromGroupAllowedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.joinChatByInviteLink")
    public MessagesJoinChatByInviteLinkQuery joinChatByInviteLink(final UserActor actor, final String link) {
        return new MessagesJoinChatByInviteLinkQuery(this.getClient(), actor, link);
    }
    
    @ApiMethod("messages.joinChatByInviteLink")
    public MessagesJoinChatByInviteLinkQuery joinChatByInviteLink(final UserActor actor) {
        return new MessagesJoinChatByInviteLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsAnsweredConversation")
    public MessagesMarkAsAnsweredConversationQuery markAsAnsweredConversation(final UserActor actor, final Long peerId) {
        return new MessagesMarkAsAnsweredConversationQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.markAsAnsweredConversation")
    public MessagesMarkAsAnsweredConversationQuery markAsAnsweredConversation(final UserActor actor) {
        return new MessagesMarkAsAnsweredConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsAnsweredConversation")
    public MessagesMarkAsAnsweredConversationQuery markAsAnsweredConversation(final GroupActor actor, final Long peerId) {
        return new MessagesMarkAsAnsweredConversationQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.markAsAnsweredConversation")
    public MessagesMarkAsAnsweredConversationQuery markAsAnsweredConversation(final GroupActor actor) {
        return new MessagesMarkAsAnsweredConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsImportant")
    public MessagesMarkAsImportantQueryWithDeprecated markAsImportantDeprecated(final UserActor actor) {
        return new MessagesMarkAsImportantQueryWithDeprecated(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsImportantConversation")
    public MessagesMarkAsImportantConversationQuery markAsImportantConversation(final UserActor actor, final Long peerId) {
        return new MessagesMarkAsImportantConversationQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.markAsImportantConversation")
    public MessagesMarkAsImportantConversationQuery markAsImportantConversation(final UserActor actor) {
        return new MessagesMarkAsImportantConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsImportantConversation")
    public MessagesMarkAsImportantConversationQuery markAsImportantConversation(final GroupActor actor, final Long peerId) {
        return new MessagesMarkAsImportantConversationQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.markAsImportantConversation")
    public MessagesMarkAsImportantConversationQuery markAsImportantConversation(final GroupActor actor) {
        return new MessagesMarkAsImportantConversationQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsRead")
    public MessagesMarkAsReadQuery markAsRead(final UserActor actor) {
        return new MessagesMarkAsReadQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markAsRead")
    public MessagesMarkAsReadQuery markAsRead(final GroupActor actor) {
        return new MessagesMarkAsReadQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.markReactionsAsRead")
    public MessagesMarkReactionsAsReadQuery markReactionsAsRead(final UserActor actor, final Long peerId) {
        return new MessagesMarkReactionsAsReadQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.markReactionsAsRead")
    public MessagesMarkReactionsAsReadQuery markReactionsAsRead(final UserActor actor) {
        return new MessagesMarkReactionsAsReadQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.pin")
    public MessagesPinQuery pin(final UserActor actor, final Long peerId) {
        return new MessagesPinQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.pin")
    public MessagesPinQuery pin(final UserActor actor) {
        return new MessagesPinQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.pin")
    public MessagesPinQuery pin(final GroupActor actor, final Long peerId) {
        return new MessagesPinQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.pin")
    public MessagesPinQuery pin(final GroupActor actor) {
        return new MessagesPinQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.removeChatUser")
    public MessagesRemoveChatUserQuery removeChatUser(final UserActor actor, final Integer chatId) {
        return new MessagesRemoveChatUserQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.removeChatUser")
    public MessagesRemoveChatUserQuery removeChatUser(final UserActor actor) {
        return new MessagesRemoveChatUserQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.removeChatUser")
    public MessagesRemoveChatUserQuery removeChatUser(final GroupActor actor, final Integer chatId) {
        return new MessagesRemoveChatUserQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("messages.removeChatUser")
    public MessagesRemoveChatUserQuery removeChatUser(final GroupActor actor) {
        return new MessagesRemoveChatUserQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.restore")
    public MessagesRestoreQuery restore(final UserActor actor) {
        return new MessagesRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.restore")
    public MessagesRestoreQuery restore(final GroupActor actor) {
        return new MessagesRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.search")
    public MessagesSearchQuery search(final UserActor actor) {
        return new MessagesSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.search")
    public MessagesSearchQuery search(final GroupActor actor) {
        return new MessagesSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.search")
    public MessagesSearchQueryWithExtended searchExtended(final UserActor actor) {
        return new MessagesSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.search")
    public MessagesSearchQueryWithExtended searchExtended(final GroupActor actor) {
        return new MessagesSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.searchConversations")
    public MessagesSearchConversationsQueryWithExtended searchConversationsExtended(final UserActor actor) {
        return new MessagesSearchConversationsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.searchConversations")
    public MessagesSearchConversationsQueryWithExtended searchConversationsExtended(final GroupActor actor) {
        return new MessagesSearchConversationsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("messages.searchConversations")
    public MessagesSearchConversationsQuery searchConversations(final UserActor actor) {
        return new MessagesSearchConversationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.searchConversations")
    public MessagesSearchConversationsQuery searchConversations(final GroupActor actor) {
        return new MessagesSearchConversationsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.send")
    public MessagesSendQueryWithUserIds sendUserIds(final UserActor actor) {
        return new MessagesSendQueryWithUserIds(this.getClient(), actor);
    }
    
    @ApiMethod("messages.send")
    public MessagesSendQueryWithUserIds sendUserIds(final GroupActor actor) {
        return new MessagesSendQueryWithUserIds(this.getClient(), actor);
    }
    
    @ApiMethod("messages.send")
    public MessagesSendQueryWithDeprecated sendDeprecated(final UserActor actor) {
        return new MessagesSendQueryWithDeprecated(this.getClient(), actor);
    }
    
    @ApiMethod("messages.send")
    public MessagesSendQueryWithDeprecated sendDeprecated(final GroupActor actor) {
        return new MessagesSendQueryWithDeprecated(this.getClient(), actor);
    }
    
    @ApiMethod("messages.sendMessageEventAnswer")
    public MessagesSendMessageEventAnswerQuery sendMessageEventAnswer(final GroupActor actor, final String eventId, final Long userId, final Long peerId) {
        return new MessagesSendMessageEventAnswerQuery(this.getClient(), actor, eventId, userId, peerId);
    }
    
    @ApiMethod("messages.sendMessageEventAnswer")
    public MessagesSendMessageEventAnswerQuery sendMessageEventAnswer(final GroupActor actor) {
        return new MessagesSendMessageEventAnswerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.sendReaction")
    public MessagesSendReactionQuery sendReaction(final UserActor actor, final Long peerId, final Integer cmid, final Integer reactionId) {
        return new MessagesSendReactionQuery(this.getClient(), actor, peerId, cmid, reactionId);
    }
    
    @ApiMethod("messages.sendReaction")
    public MessagesSendReactionQuery sendReaction(final UserActor actor) {
        return new MessagesSendReactionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.sendReaction")
    public MessagesSendReactionQuery sendReaction(final GroupActor actor, final Long peerId, final Integer cmid, final Integer reactionId) {
        return new MessagesSendReactionQuery(this.getClient(), actor, peerId, cmid, reactionId);
    }
    
    @ApiMethod("messages.sendReaction")
    public MessagesSendReactionQuery sendReaction(final GroupActor actor) {
        return new MessagesSendReactionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.setActivity")
    public MessagesSetActivityQuery setActivity(final UserActor actor) {
        return new MessagesSetActivityQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.setActivity")
    public MessagesSetActivityQuery setActivity(final GroupActor actor) {
        return new MessagesSetActivityQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.setChatPhoto")
    public MessagesSetChatPhotoQuery setChatPhoto(final UserActor actor, final String file) {
        return new MessagesSetChatPhotoQuery(this.getClient(), actor, file);
    }
    
    @ApiMethod("messages.setChatPhoto")
    public MessagesSetChatPhotoQuery setChatPhoto(final UserActor actor) {
        return new MessagesSetChatPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.setChatPhoto")
    public MessagesSetChatPhotoQuery setChatPhoto(final GroupActor actor, final String file) {
        return new MessagesSetChatPhotoQuery(this.getClient(), actor, file);
    }
    
    @ApiMethod("messages.setChatPhoto")
    public MessagesSetChatPhotoQuery setChatPhoto(final GroupActor actor) {
        return new MessagesSetChatPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.unpin")
    public MessagesUnpinQuery unpin(final UserActor actor, final Long peerId) {
        return new MessagesUnpinQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.unpin")
    public MessagesUnpinQuery unpin(final UserActor actor) {
        return new MessagesUnpinQuery(this.getClient(), actor);
    }
    
    @ApiMethod("messages.unpin")
    public MessagesUnpinQuery unpin(final GroupActor actor, final Long peerId) {
        return new MessagesUnpinQuery(this.getClient(), actor, peerId);
    }
    
    @ApiMethod("messages.unpin")
    public MessagesUnpinQuery unpin(final GroupActor actor) {
        return new MessagesUnpinQuery(this.getClient(), actor);
    }
}
