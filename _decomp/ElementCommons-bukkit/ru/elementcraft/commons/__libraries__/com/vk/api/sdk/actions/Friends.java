// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetSuggestionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetRequestsQueryWithNeedMutual;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetRequestsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetRequestsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetRecentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetOnlineQueryWithOnlineMobileExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetOnlineQueryWithOnlineMobile;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetOnlineQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetOnlineQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetMutualQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetMutualQueryWithTotalCount;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetMutualQueryWithTargetUids;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetListsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetAppUsersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsEditListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsDeleteListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsDeleteAllRequestsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsAreFriendsQueryWithExtended;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsAreFriendsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsAddListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.friends.FriendsAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Friends extends AbstractAction
{
    public Friends(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("friends.add")
    public FriendsAddQuery add(final UserActor actor) {
        return new FriendsAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.addList")
    public FriendsAddListQuery addList(final UserActor actor, final String name) {
        return new FriendsAddListQuery(this.getClient(), actor, name);
    }
    
    @ApiMethod("friends.addList")
    public FriendsAddListQuery addList(final UserActor actor) {
        return new FriendsAddListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.areFriends")
    public FriendsAreFriendsQuery areFriends(final UserActor actor, final Long... userIds) {
        return new FriendsAreFriendsQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("friends.areFriends")
    public FriendsAreFriendsQuery areFriends(final UserActor actor, final List<Long> userIds) {
        return new FriendsAreFriendsQuery(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("friends.areFriends")
    public FriendsAreFriendsQuery areFriends(final UserActor actor) {
        return new FriendsAreFriendsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.areFriends")
    public FriendsAreFriendsQueryWithExtended areFriendsExtended(final UserActor actor, final Long... userIds) {
        return new FriendsAreFriendsQueryWithExtended(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("friends.areFriends")
    public FriendsAreFriendsQueryWithExtended areFriendsExtended(final UserActor actor, final List<Long> userIds) {
        return new FriendsAreFriendsQueryWithExtended(this.getClient(), actor, userIds);
    }
    
    @ApiMethod("friends.delete")
    public FriendsDeleteQuery delete(final UserActor actor) {
        return new FriendsDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.deleteAllRequests")
    public FriendsDeleteAllRequestsQuery deleteAllRequests(final UserActor actor) {
        return new FriendsDeleteAllRequestsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.deleteList")
    public FriendsDeleteListQuery deleteList(final UserActor actor, final Integer listId) {
        return new FriendsDeleteListQuery(this.getClient(), actor, listId);
    }
    
    @ApiMethod("friends.deleteList")
    public FriendsDeleteListQuery deleteList(final UserActor actor) {
        return new FriendsDeleteListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.edit")
    public FriendsEditQuery edit(final UserActor actor, final Long userId) {
        return new FriendsEditQuery(this.getClient(), actor, userId);
    }
    
    @ApiMethod("friends.edit")
    public FriendsEditQuery edit(final UserActor actor) {
        return new FriendsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.editList")
    public FriendsEditListQuery editList(final UserActor actor, final Integer listId) {
        return new FriendsEditListQuery(this.getClient(), actor, listId);
    }
    
    @ApiMethod("friends.editList")
    public FriendsEditListQuery editList(final UserActor actor) {
        return new FriendsEditListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.get")
    public FriendsGetQuery get(final UserActor actor) {
        return new FriendsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.get")
    public FriendsGetQuery get(final ServiceActor actor) {
        return new FriendsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.get")
    public FriendsGetQueryWithFields getWithFields(final UserActor actor, final Fields... fields) {
        return new FriendsGetQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("friends.get")
    public FriendsGetQueryWithFields getWithFields(final ServiceActor actor, final Fields... fields) {
        return new FriendsGetQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("friends.getAppUsers")
    public FriendsGetAppUsersQuery getAppUsers(final UserActor actor) {
        return new FriendsGetAppUsersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getLists")
    public FriendsGetListsQuery getLists(final UserActor actor) {
        return new FriendsGetListsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getMutual")
    public FriendsGetMutualQueryWithTargetUids getMutualWithTargetUids(final UserActor actor, final Long... targetUids) {
        return new FriendsGetMutualQueryWithTargetUids(this.getClient(), actor, targetUids);
    }
    
    @ApiMethod("friends.getMutual")
    public FriendsGetMutualQueryWithTotalCount getMutualTotalCount(final UserActor actor) {
        return new FriendsGetMutualQueryWithTotalCount(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getMutual")
    public FriendsGetMutualQuery getMutual(final UserActor actor) {
        return new FriendsGetMutualQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getOnline")
    public FriendsGetOnlineQuery getOnline(final UserActor actor) {
        return new FriendsGetOnlineQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getOnline")
    public FriendsGetOnlineQueryWithExtended getOnlineExtended(final UserActor actor) {
        return new FriendsGetOnlineQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getOnline")
    public FriendsGetOnlineQueryWithOnlineMobile getOnlineWithOnlineMobile(final UserActor actor, final Boolean onlineMobile) {
        return new FriendsGetOnlineQueryWithOnlineMobile(this.getClient(), actor, onlineMobile);
    }
    
    @ApiMethod("friends.getOnline")
    public FriendsGetOnlineQueryWithOnlineMobileExtended getOnlineOnlineMobileExtended(final UserActor actor) {
        return new FriendsGetOnlineQueryWithOnlineMobileExtended(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getRecent")
    public FriendsGetRecentQuery getRecent(final UserActor actor) {
        return new FriendsGetRecentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getRequests")
    public FriendsGetRequestsQueryWithExtended getRequestsExtended(final UserActor actor) {
        return new FriendsGetRequestsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getRequests")
    public FriendsGetRequestsQuery getRequests(final UserActor actor) {
        return new FriendsGetRequestsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.getRequests")
    public FriendsGetRequestsQueryWithNeedMutual getRequestsWithNeedMutual(final UserActor actor, final Boolean needMutual) {
        return new FriendsGetRequestsQueryWithNeedMutual(this.getClient(), actor, needMutual);
    }
    
    @ApiMethod("friends.getSuggestions")
    public FriendsGetSuggestionsQuery getSuggestions(final UserActor actor) {
        return new FriendsGetSuggestionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("friends.search")
    public FriendsSearchQuery search(final UserActor actor) {
        return new FriendsSearchQuery(this.getClient(), actor);
    }
}
