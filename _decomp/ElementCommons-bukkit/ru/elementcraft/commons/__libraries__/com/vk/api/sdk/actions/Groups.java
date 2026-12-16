// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsUnbanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsToggleMarketQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.ToggleMarketState;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsTagUpdateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsTagDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsTagBindQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.TagBindAct;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsTagAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSetUserNoteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSetSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSetLongPollSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSetCallbackSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsReorderLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsRemoveUserQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsLeaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsJoinQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsIsMemberQueryWithUserIds;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsIsMemberQueryWithUserIdsExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsIsMemberQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsIsMemberQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsInviteQueryWithUserIdsList;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsInviteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetTokenPermissionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetTagListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetRequestsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetRequestsQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetOnlineStatusQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetMembersQueryWithFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GetMembersFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetMembersQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetMembersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetLongPollSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetLongPollServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetInvitesQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetInvitesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetInvitedUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetCatalogInfoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetCatalogInfoQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetCallbackSettingsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetCallbackServersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetCallbackConfirmationCodeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetByIdQueryWithObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetBannedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetAddressesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetQueryWithObjectExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEnableOnlineQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEditManagerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEditLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEditCallbackServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEditAddressQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsDisableOnlineQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsDeleteLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsDeleteCallbackServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsDeleteAddressQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsCreateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsBanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsApproveRequestQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsAddLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsAddCallbackServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups.GroupsAddAddressQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Groups extends AbstractAction
{
    public Groups(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("groups.addAddress")
    public GroupsAddAddressQuery addAddress(final UserActor actor, final Long groupId, final String title, final String address, final Integer cityId, final Number latitude, final Number longitude) {
        return new GroupsAddAddressQuery(this.getClient(), actor, groupId, title, address, cityId, latitude, longitude);
    }
    
    @ApiMethod("groups.addAddress")
    public GroupsAddAddressQuery addAddress(final UserActor actor) {
        return new GroupsAddAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.addAddress")
    public GroupsAddAddressQuery addAddress(final GroupActor actor, final Long groupId, final String title, final String address, final Integer cityId, final Number latitude, final Number longitude) {
        return new GroupsAddAddressQuery(this.getClient(), actor, groupId, title, address, cityId, latitude, longitude);
    }
    
    @ApiMethod("groups.addAddress")
    public GroupsAddAddressQuery addAddress(final GroupActor actor) {
        return new GroupsAddAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.addCallbackServer")
    public GroupsAddCallbackServerQuery addCallbackServer(final UserActor actor, final Long groupId, final String url, final String title) {
        return new GroupsAddCallbackServerQuery(this.getClient(), actor, groupId, url, title);
    }
    
    @ApiMethod("groups.addCallbackServer")
    public GroupsAddCallbackServerQuery addCallbackServer(final UserActor actor) {
        return new GroupsAddCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.addCallbackServer")
    public GroupsAddCallbackServerQuery addCallbackServer(final GroupActor actor, final Long groupId, final String url, final String title) {
        return new GroupsAddCallbackServerQuery(this.getClient(), actor, groupId, url, title);
    }
    
    @ApiMethod("groups.addCallbackServer")
    public GroupsAddCallbackServerQuery addCallbackServer(final GroupActor actor) {
        return new GroupsAddCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.addLink")
    public GroupsAddLinkQuery addLink(final UserActor actor, final Long groupId, final String link) {
        return new GroupsAddLinkQuery(this.getClient(), actor, groupId, link);
    }
    
    @ApiMethod("groups.addLink")
    public GroupsAddLinkQuery addLink(final UserActor actor) {
        return new GroupsAddLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.approveRequest")
    public GroupsApproveRequestQuery approveRequest(final UserActor actor, final Long groupId, final Long userId) {
        return new GroupsApproveRequestQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("groups.approveRequest")
    public GroupsApproveRequestQuery approveRequest(final UserActor actor) {
        return new GroupsApproveRequestQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.ban")
    public GroupsBanQuery ban(final UserActor actor, final Long groupId) {
        return new GroupsBanQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.ban")
    public GroupsBanQuery ban(final UserActor actor) {
        return new GroupsBanQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.create")
    public GroupsCreateQuery create(final UserActor actor, final String title) {
        return new GroupsCreateQuery(this.getClient(), actor, title);
    }
    
    @ApiMethod("groups.create")
    public GroupsCreateQuery create(final UserActor actor) {
        return new GroupsCreateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.deleteAddress")
    public GroupsDeleteAddressQuery deleteAddress(final UserActor actor, final Long groupId, final Integer addressId) {
        return new GroupsDeleteAddressQuery(this.getClient(), actor, groupId, addressId);
    }
    
    @ApiMethod("groups.deleteAddress")
    public GroupsDeleteAddressQuery deleteAddress(final UserActor actor) {
        return new GroupsDeleteAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.deleteAddress")
    public GroupsDeleteAddressQuery deleteAddress(final GroupActor actor, final Long groupId, final Integer addressId) {
        return new GroupsDeleteAddressQuery(this.getClient(), actor, groupId, addressId);
    }
    
    @ApiMethod("groups.deleteAddress")
    public GroupsDeleteAddressQuery deleteAddress(final GroupActor actor) {
        return new GroupsDeleteAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.deleteCallbackServer")
    public GroupsDeleteCallbackServerQuery deleteCallbackServer(final UserActor actor, final Long groupId, final Integer serverId) {
        return new GroupsDeleteCallbackServerQuery(this.getClient(), actor, groupId, serverId);
    }
    
    @ApiMethod("groups.deleteCallbackServer")
    public GroupsDeleteCallbackServerQuery deleteCallbackServer(final UserActor actor) {
        return new GroupsDeleteCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.deleteCallbackServer")
    public GroupsDeleteCallbackServerQuery deleteCallbackServer(final GroupActor actor, final Long groupId, final Integer serverId) {
        return new GroupsDeleteCallbackServerQuery(this.getClient(), actor, groupId, serverId);
    }
    
    @ApiMethod("groups.deleteCallbackServer")
    public GroupsDeleteCallbackServerQuery deleteCallbackServer(final GroupActor actor) {
        return new GroupsDeleteCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.deleteLink")
    public GroupsDeleteLinkQuery deleteLink(final UserActor actor, final Long groupId, final Integer linkId) {
        return new GroupsDeleteLinkQuery(this.getClient(), actor, groupId, linkId);
    }
    
    @ApiMethod("groups.deleteLink")
    public GroupsDeleteLinkQuery deleteLink(final UserActor actor) {
        return new GroupsDeleteLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.disableOnline")
    public GroupsDisableOnlineQuery disableOnline(final UserActor actor, final Long groupId) {
        return new GroupsDisableOnlineQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.disableOnline")
    public GroupsDisableOnlineQuery disableOnline(final UserActor actor) {
        return new GroupsDisableOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.disableOnline")
    public GroupsDisableOnlineQuery disableOnline(final GroupActor actor, final Long groupId) {
        return new GroupsDisableOnlineQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.disableOnline")
    public GroupsDisableOnlineQuery disableOnline(final GroupActor actor) {
        return new GroupsDisableOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.edit")
    public GroupsEditQuery edit(final UserActor actor, final Long groupId) {
        return new GroupsEditQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.edit")
    public GroupsEditQuery edit(final UserActor actor) {
        return new GroupsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.edit")
    public GroupsEditQuery edit(final GroupActor actor, final Long groupId) {
        return new GroupsEditQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.edit")
    public GroupsEditQuery edit(final GroupActor actor) {
        return new GroupsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editAddress")
    public GroupsEditAddressQuery editAddress(final UserActor actor, final Long groupId, final Integer addressId) {
        return new GroupsEditAddressQuery(this.getClient(), actor, groupId, addressId);
    }
    
    @ApiMethod("groups.editAddress")
    public GroupsEditAddressQuery editAddress(final UserActor actor) {
        return new GroupsEditAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editAddress")
    public GroupsEditAddressQuery editAddress(final GroupActor actor, final Long groupId, final Integer addressId) {
        return new GroupsEditAddressQuery(this.getClient(), actor, groupId, addressId);
    }
    
    @ApiMethod("groups.editAddress")
    public GroupsEditAddressQuery editAddress(final GroupActor actor) {
        return new GroupsEditAddressQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editCallbackServer")
    public GroupsEditCallbackServerQuery editCallbackServer(final UserActor actor, final Long groupId, final Integer serverId, final String url, final String title) {
        return new GroupsEditCallbackServerQuery(this.getClient(), actor, groupId, serverId, url, title);
    }
    
    @ApiMethod("groups.editCallbackServer")
    public GroupsEditCallbackServerQuery editCallbackServer(final UserActor actor) {
        return new GroupsEditCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editCallbackServer")
    public GroupsEditCallbackServerQuery editCallbackServer(final GroupActor actor, final Long groupId, final Integer serverId, final String url, final String title) {
        return new GroupsEditCallbackServerQuery(this.getClient(), actor, groupId, serverId, url, title);
    }
    
    @ApiMethod("groups.editCallbackServer")
    public GroupsEditCallbackServerQuery editCallbackServer(final GroupActor actor) {
        return new GroupsEditCallbackServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editLink")
    public GroupsEditLinkQuery editLink(final UserActor actor, final Long groupId, final Integer linkId) {
        return new GroupsEditLinkQuery(this.getClient(), actor, groupId, linkId);
    }
    
    @ApiMethod("groups.editLink")
    public GroupsEditLinkQuery editLink(final UserActor actor) {
        return new GroupsEditLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.editManager")
    public GroupsEditManagerQuery editManager(final UserActor actor, final Long groupId, final Long userId) {
        return new GroupsEditManagerQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("groups.editManager")
    public GroupsEditManagerQuery editManager(final UserActor actor) {
        return new GroupsEditManagerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.enableOnline")
    public GroupsEnableOnlineQuery enableOnline(final UserActor actor, final Long groupId) {
        return new GroupsEnableOnlineQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.enableOnline")
    public GroupsEnableOnlineQuery enableOnline(final UserActor actor) {
        return new GroupsEnableOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.enableOnline")
    public GroupsEnableOnlineQuery enableOnline(final GroupActor actor, final Long groupId) {
        return new GroupsEnableOnlineQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.enableOnline")
    public GroupsEnableOnlineQuery enableOnline(final GroupActor actor) {
        return new GroupsEnableOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.get")
    public GroupsGetQuery get(final UserActor actor) {
        return new GroupsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.get")
    public GroupsGetQueryWithObjectExtended getObjectExtended(final UserActor actor) {
        return new GroupsGetQueryWithObjectExtended(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getAddresses")
    public GroupsGetAddressesQuery getAddresses(final UserActor actor, final Long groupId) {
        return new GroupsGetAddressesQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getAddresses")
    public GroupsGetAddressesQuery getAddresses(final UserActor actor) {
        return new GroupsGetAddressesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getAddresses")
    public GroupsGetAddressesQuery getAddresses(final ServiceActor actor, final Long groupId) {
        return new GroupsGetAddressesQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getAddresses")
    public GroupsGetAddressesQuery getAddresses(final ServiceActor actor) {
        return new GroupsGetAddressesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getBanned")
    public GroupsGetBannedQuery getBanned(final UserActor actor, final Long groupId) {
        return new GroupsGetBannedQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getBanned")
    public GroupsGetBannedQuery getBanned(final UserActor actor) {
        return new GroupsGetBannedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getBanned")
    public GroupsGetBannedQuery getBanned(final GroupActor actor, final Long groupId) {
        return new GroupsGetBannedQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getBanned")
    public GroupsGetBannedQuery getBanned(final GroupActor actor) {
        return new GroupsGetBannedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getById")
    public GroupsGetByIdQueryWithObject getByIdObject(final UserActor actor) {
        return new GroupsGetByIdQueryWithObject(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getById")
    public GroupsGetByIdQueryWithObject getByIdObject(final GroupActor actor) {
        return new GroupsGetByIdQueryWithObject(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getById")
    public GroupsGetByIdQueryWithObject getByIdObject(final ServiceActor actor) {
        return new GroupsGetByIdQueryWithObject(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackConfirmationCode")
    public GroupsGetCallbackConfirmationCodeQuery getCallbackConfirmationCode(final UserActor actor, final Long groupId) {
        return new GroupsGetCallbackConfirmationCodeQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackConfirmationCode")
    public GroupsGetCallbackConfirmationCodeQuery getCallbackConfirmationCode(final UserActor actor) {
        return new GroupsGetCallbackConfirmationCodeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackConfirmationCode")
    public GroupsGetCallbackConfirmationCodeQuery getCallbackConfirmationCode(final GroupActor actor, final Long groupId) {
        return new GroupsGetCallbackConfirmationCodeQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackConfirmationCode")
    public GroupsGetCallbackConfirmationCodeQuery getCallbackConfirmationCode(final GroupActor actor) {
        return new GroupsGetCallbackConfirmationCodeQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackServers")
    public GroupsGetCallbackServersQuery getCallbackServers(final UserActor actor, final Long groupId) {
        return new GroupsGetCallbackServersQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackServers")
    public GroupsGetCallbackServersQuery getCallbackServers(final UserActor actor) {
        return new GroupsGetCallbackServersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackServers")
    public GroupsGetCallbackServersQuery getCallbackServers(final GroupActor actor, final Long groupId) {
        return new GroupsGetCallbackServersQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackServers")
    public GroupsGetCallbackServersQuery getCallbackServers(final GroupActor actor) {
        return new GroupsGetCallbackServersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackSettings")
    public GroupsGetCallbackSettingsQuery getCallbackSettings(final UserActor actor, final Long groupId) {
        return new GroupsGetCallbackSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackSettings")
    public GroupsGetCallbackSettingsQuery getCallbackSettings(final UserActor actor) {
        return new GroupsGetCallbackSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCallbackSettings")
    public GroupsGetCallbackSettingsQuery getCallbackSettings(final GroupActor actor, final Long groupId) {
        return new GroupsGetCallbackSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getCallbackSettings")
    public GroupsGetCallbackSettingsQuery getCallbackSettings(final GroupActor actor) {
        return new GroupsGetCallbackSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCatalogInfo")
    public GroupsGetCatalogInfoQueryWithExtended getCatalogInfoExtended(final UserActor actor) {
        return new GroupsGetCatalogInfoQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getCatalogInfo")
    public GroupsGetCatalogInfoQuery getCatalogInfo(final UserActor actor) {
        return new GroupsGetCatalogInfoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getInvitedUsers")
    public GroupsGetInvitedUsersQuery getInvitedUsers(final UserActor actor, final Long groupId) {
        return new GroupsGetInvitedUsersQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getInvitedUsers")
    public GroupsGetInvitedUsersQuery getInvitedUsers(final UserActor actor) {
        return new GroupsGetInvitedUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getInvites")
    public GroupsGetInvitesQuery getInvites(final UserActor actor) {
        return new GroupsGetInvitesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getInvites")
    public GroupsGetInvitesQueryWithExtended getInvitesExtended(final UserActor actor) {
        return new GroupsGetInvitesQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getLongPollServer")
    public GroupsGetLongPollServerQuery getLongPollServer(final UserActor actor, final Long groupId) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getLongPollServer")
    public GroupsGetLongPollServerQuery getLongPollServer(final UserActor actor) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getLongPollServer")
    public GroupsGetLongPollServerQuery getLongPollServer(final GroupActor actor, final Long groupId) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getLongPollServer")
    public GroupsGetLongPollServerQuery getLongPollServer(final GroupActor actor) {
        return new GroupsGetLongPollServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getLongPollSettings")
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final UserActor actor, final Long groupId) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getLongPollSettings")
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final UserActor actor) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getLongPollSettings")
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final GroupActor actor, final Long groupId) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getLongPollSettings")
    public GroupsGetLongPollSettingsQuery getLongPollSettings(final GroupActor actor) {
        return new GroupsGetLongPollSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQuery getMembers(final UserActor actor) {
        return new GroupsGetMembersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQuery getMembers(final GroupActor actor) {
        return new GroupsGetMembersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQuery getMembers(final ServiceActor actor) {
        return new GroupsGetMembersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFields getMembersWithFields(final UserActor actor, final Fields... fields) {
        return new GroupsGetMembersQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFields getMembersWithFields(final GroupActor actor, final Fields... fields) {
        return new GroupsGetMembersQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFields getMembersWithFields(final ServiceActor actor, final Fields... fields) {
        return new GroupsGetMembersQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFilter getMembersWithFilter(final UserActor actor, final GetMembersFilter filter) {
        return new GroupsGetMembersQueryWithFilter(this.getClient(), actor, filter);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFilter getMembersWithFilter(final GroupActor actor, final GetMembersFilter filter) {
        return new GroupsGetMembersQueryWithFilter(this.getClient(), actor, filter);
    }
    
    @ApiMethod("groups.getMembers")
    public GroupsGetMembersQueryWithFilter getMembersWithFilter(final ServiceActor actor, final GetMembersFilter filter) {
        return new GroupsGetMembersQueryWithFilter(this.getClient(), actor, filter);
    }
    
    @ApiMethod("groups.getOnlineStatus")
    public GroupsGetOnlineStatusQuery getOnlineStatus(final UserActor actor, final Long groupId) {
        return new GroupsGetOnlineStatusQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getOnlineStatus")
    public GroupsGetOnlineStatusQuery getOnlineStatus(final UserActor actor) {
        return new GroupsGetOnlineStatusQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getOnlineStatus")
    public GroupsGetOnlineStatusQuery getOnlineStatus(final GroupActor actor, final Long groupId) {
        return new GroupsGetOnlineStatusQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getOnlineStatus")
    public GroupsGetOnlineStatusQuery getOnlineStatus(final GroupActor actor) {
        return new GroupsGetOnlineStatusQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getRequests")
    public GroupsGetRequestsQueryWithFields getRequestsWithFields(final UserActor actor, final Long groupId, final Fields... fields) {
        return new GroupsGetRequestsQueryWithFields(this.getClient(), actor, groupId, fields);
    }
    
    @ApiMethod("groups.getRequests")
    public GroupsGetRequestsQuery getRequests(final UserActor actor, final Long groupId) {
        return new GroupsGetRequestsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getRequests")
    public GroupsGetRequestsQuery getRequests(final UserActor actor) {
        return new GroupsGetRequestsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getSettings")
    public GroupsGetSettingsQuery getSettings(final UserActor actor, final String groupId) {
        return new GroupsGetSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getSettings")
    public GroupsGetSettingsQuery getSettings(final UserActor actor) {
        return new GroupsGetSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getTagList")
    public GroupsGetTagListQuery getTagList(final UserActor actor, final Long groupId) {
        return new GroupsGetTagListQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getTagList")
    public GroupsGetTagListQuery getTagList(final UserActor actor) {
        return new GroupsGetTagListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getTagList")
    public GroupsGetTagListQuery getTagList(final GroupActor actor, final Long groupId) {
        return new GroupsGetTagListQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.getTagList")
    public GroupsGetTagListQuery getTagList(final GroupActor actor) {
        return new GroupsGetTagListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.getTokenPermissions")
    public GroupsGetTokenPermissionsQuery getTokenPermissions(final GroupActor actor) {
        return new GroupsGetTokenPermissionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.invite")
    public GroupsInviteQuery invite(final UserActor actor, final Long groupId) {
        return new GroupsInviteQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.invite")
    public GroupsInviteQuery invite(final UserActor actor) {
        return new GroupsInviteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.invite")
    public GroupsInviteQueryWithUserIdsList inviteWithUserIdsList(final UserActor actor, final Long groupId, final Long... userIdsList) {
        return new GroupsInviteQueryWithUserIdsList(this.getClient(), actor, groupId, userIdsList);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithExtended isMemberExtended(final UserActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithExtended isMemberExtended(final GroupActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithExtended isMemberExtended(final ServiceActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final UserActor actor, final String groupId) {
        return new GroupsIsMemberQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final UserActor actor) {
        return new GroupsIsMemberQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final GroupActor actor, final String groupId) {
        return new GroupsIsMemberQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final GroupActor actor) {
        return new GroupsIsMemberQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final ServiceActor actor, final String groupId) {
        return new GroupsIsMemberQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQuery isMember(final ServiceActor actor) {
        return new GroupsIsMemberQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIdsExtended isMemberUserIdsExtended(final UserActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithUserIdsExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIdsExtended isMemberUserIdsExtended(final GroupActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithUserIdsExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIdsExtended isMemberUserIdsExtended(final ServiceActor actor, final String groupId) {
        return new GroupsIsMemberQueryWithUserIdsExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIds isMemberWithUserIds(final UserActor actor, final String groupId, final Long... userIds) {
        return new GroupsIsMemberQueryWithUserIds(this.getClient(), actor, groupId, userIds);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIds isMemberWithUserIds(final GroupActor actor, final String groupId, final Long... userIds) {
        return new GroupsIsMemberQueryWithUserIds(this.getClient(), actor, groupId, userIds);
    }
    
    @ApiMethod("groups.isMember")
    public GroupsIsMemberQueryWithUserIds isMemberWithUserIds(final ServiceActor actor, final String groupId, final Long... userIds) {
        return new GroupsIsMemberQueryWithUserIds(this.getClient(), actor, groupId, userIds);
    }
    
    @ApiMethod("groups.join")
    public GroupsJoinQuery join(final UserActor actor, final Long groupId) {
        return new GroupsJoinQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.join")
    public GroupsJoinQuery join(final UserActor actor) {
        return new GroupsJoinQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.leave")
    public GroupsLeaveQuery leave(final UserActor actor, final Long groupId) {
        return new GroupsLeaveQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.leave")
    public GroupsLeaveQuery leave(final UserActor actor) {
        return new GroupsLeaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.removeUser")
    public GroupsRemoveUserQuery removeUser(final UserActor actor, final Long groupId, final Long userId) {
        return new GroupsRemoveUserQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("groups.removeUser")
    public GroupsRemoveUserQuery removeUser(final UserActor actor) {
        return new GroupsRemoveUserQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.reorderLink")
    public GroupsReorderLinkQuery reorderLink(final UserActor actor, final Long groupId, final Integer linkId) {
        return new GroupsReorderLinkQuery(this.getClient(), actor, groupId, linkId);
    }
    
    @ApiMethod("groups.reorderLink")
    public GroupsReorderLinkQuery reorderLink(final UserActor actor) {
        return new GroupsReorderLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.search")
    public GroupsSearchQuery search(final UserActor actor, final String q) {
        return new GroupsSearchQuery(this.getClient(), actor, q);
    }
    
    @ApiMethod("groups.search")
    public GroupsSearchQuery search(final UserActor actor) {
        return new GroupsSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setCallbackSettings")
    public GroupsSetCallbackSettingsQuery setCallbackSettings(final UserActor actor, final Long groupId) {
        return new GroupsSetCallbackSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setCallbackSettings")
    public GroupsSetCallbackSettingsQuery setCallbackSettings(final UserActor actor) {
        return new GroupsSetCallbackSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setCallbackSettings")
    public GroupsSetCallbackSettingsQuery setCallbackSettings(final GroupActor actor, final Long groupId) {
        return new GroupsSetCallbackSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setCallbackSettings")
    public GroupsSetCallbackSettingsQuery setCallbackSettings(final GroupActor actor) {
        return new GroupsSetCallbackSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setLongPollSettings")
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final UserActor actor, final Long groupId) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setLongPollSettings")
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final UserActor actor) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setLongPollSettings")
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final GroupActor actor, final Long groupId) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setLongPollSettings")
    public GroupsSetLongPollSettingsQuery setLongPollSettings(final GroupActor actor) {
        return new GroupsSetLongPollSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setSettings")
    public GroupsSetSettingsQuery setSettings(final UserActor actor, final Long groupId) {
        return new GroupsSetSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setSettings")
    public GroupsSetSettingsQuery setSettings(final UserActor actor) {
        return new GroupsSetSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setSettings")
    public GroupsSetSettingsQuery setSettings(final GroupActor actor, final Long groupId) {
        return new GroupsSetSettingsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.setSettings")
    public GroupsSetSettingsQuery setSettings(final GroupActor actor) {
        return new GroupsSetSettingsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setUserNote")
    public GroupsSetUserNoteQuery setUserNote(final UserActor actor, final Long groupId, final Long userId) {
        return new GroupsSetUserNoteQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("groups.setUserNote")
    public GroupsSetUserNoteQuery setUserNote(final UserActor actor) {
        return new GroupsSetUserNoteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.setUserNote")
    public GroupsSetUserNoteQuery setUserNote(final GroupActor actor, final Long groupId, final Long userId) {
        return new GroupsSetUserNoteQuery(this.getClient(), actor, groupId, userId);
    }
    
    @ApiMethod("groups.setUserNote")
    public GroupsSetUserNoteQuery setUserNote(final GroupActor actor) {
        return new GroupsSetUserNoteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagAdd")
    public GroupsTagAddQuery tagAdd(final UserActor actor, final Long groupId, final String tagName) {
        return new GroupsTagAddQuery(this.getClient(), actor, groupId, tagName);
    }
    
    @ApiMethod("groups.tagAdd")
    public GroupsTagAddQuery tagAdd(final UserActor actor) {
        return new GroupsTagAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagAdd")
    public GroupsTagAddQuery tagAdd(final GroupActor actor, final Long groupId, final String tagName) {
        return new GroupsTagAddQuery(this.getClient(), actor, groupId, tagName);
    }
    
    @ApiMethod("groups.tagAdd")
    public GroupsTagAddQuery tagAdd(final GroupActor actor) {
        return new GroupsTagAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagBind")
    public GroupsTagBindQuery tagBind(final UserActor actor, final Long groupId, final Integer tagId, final Long userId, final TagBindAct act) {
        return new GroupsTagBindQuery(this.getClient(), actor, groupId, tagId, userId, act);
    }
    
    @ApiMethod("groups.tagBind")
    public GroupsTagBindQuery tagBind(final UserActor actor) {
        return new GroupsTagBindQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagBind")
    public GroupsTagBindQuery tagBind(final GroupActor actor, final Long groupId, final Integer tagId, final Long userId, final TagBindAct act) {
        return new GroupsTagBindQuery(this.getClient(), actor, groupId, tagId, userId, act);
    }
    
    @ApiMethod("groups.tagBind")
    public GroupsTagBindQuery tagBind(final GroupActor actor) {
        return new GroupsTagBindQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagDelete")
    public GroupsTagDeleteQuery tagDelete(final UserActor actor, final Long groupId, final Integer tagId) {
        return new GroupsTagDeleteQuery(this.getClient(), actor, groupId, tagId);
    }
    
    @ApiMethod("groups.tagDelete")
    public GroupsTagDeleteQuery tagDelete(final UserActor actor) {
        return new GroupsTagDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagDelete")
    public GroupsTagDeleteQuery tagDelete(final GroupActor actor, final Long groupId, final Integer tagId) {
        return new GroupsTagDeleteQuery(this.getClient(), actor, groupId, tagId);
    }
    
    @ApiMethod("groups.tagDelete")
    public GroupsTagDeleteQuery tagDelete(final GroupActor actor) {
        return new GroupsTagDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagUpdate")
    public GroupsTagUpdateQuery tagUpdate(final UserActor actor, final Long groupId, final Integer tagId, final String tagName) {
        return new GroupsTagUpdateQuery(this.getClient(), actor, groupId, tagId, tagName);
    }
    
    @ApiMethod("groups.tagUpdate")
    public GroupsTagUpdateQuery tagUpdate(final UserActor actor) {
        return new GroupsTagUpdateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.tagUpdate")
    public GroupsTagUpdateQuery tagUpdate(final GroupActor actor, final Long groupId, final Integer tagId, final String tagName) {
        return new GroupsTagUpdateQuery(this.getClient(), actor, groupId, tagId, tagName);
    }
    
    @ApiMethod("groups.tagUpdate")
    public GroupsTagUpdateQuery tagUpdate(final GroupActor actor) {
        return new GroupsTagUpdateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.toggleMarket")
    public GroupsToggleMarketQuery toggleMarket(final UserActor actor, final Long groupId, final ToggleMarketState state) {
        return new GroupsToggleMarketQuery(this.getClient(), actor, groupId, state);
    }
    
    @ApiMethod("groups.toggleMarket")
    public GroupsToggleMarketQuery toggleMarket(final UserActor actor) {
        return new GroupsToggleMarketQuery(this.getClient(), actor);
    }
    
    @ApiMethod("groups.unban")
    public GroupsUnbanQuery unban(final UserActor actor, final Long groupId) {
        return new GroupsUnbanQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("groups.unban")
    public GroupsUnbanQuery unban(final UserActor actor) {
        return new GroupsUnbanQuery(this.getClient(), actor);
    }
}
