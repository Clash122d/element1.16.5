// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedUnsubscribeQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.UnsubscribeType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedUnignoreItemQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedSearchQueryWithStrict;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedSearchQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedSearchQueryWithExtendedStrict;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedSaveListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedIgnoreItemQueryWithItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.IgnoreItemType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetSuggestedSourcesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetRecommendedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetMentionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetListsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetListsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetBannedQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetBannedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedDeleteListQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedDeleteBanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed.NewsfeedAddBanQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Newsfeed extends AbstractAction
{
    public Newsfeed(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("newsfeed.addBan")
    public NewsfeedAddBanQuery addBan(final UserActor actor) {
        return new NewsfeedAddBanQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.deleteBan")
    public NewsfeedDeleteBanQuery deleteBan(final UserActor actor) {
        return new NewsfeedDeleteBanQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.deleteList")
    public NewsfeedDeleteListQuery deleteList(final UserActor actor, final Integer listId) {
        return new NewsfeedDeleteListQuery(this.getClient(), actor, listId);
    }
    
    @ApiMethod("newsfeed.deleteList")
    public NewsfeedDeleteListQuery deleteList(final UserActor actor) {
        return new NewsfeedDeleteListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.get")
    public NewsfeedGetQuery get(final UserActor actor) {
        return new NewsfeedGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getBanned")
    public NewsfeedGetBannedQuery getBanned(final UserActor actor) {
        return new NewsfeedGetBannedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getBanned")
    public NewsfeedGetBannedQueryWithExtended getBannedExtended(final UserActor actor) {
        return new NewsfeedGetBannedQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getComments")
    public NewsfeedGetCommentsQuery getComments(final UserActor actor) {
        return new NewsfeedGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getLists")
    public NewsfeedGetListsQueryWithExtended getListsExtended(final UserActor actor) {
        return new NewsfeedGetListsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getLists")
    public NewsfeedGetListsQuery getLists(final UserActor actor) {
        return new NewsfeedGetListsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getMentions")
    public NewsfeedGetMentionsQuery getMentions(final UserActor actor) {
        return new NewsfeedGetMentionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getRecommended")
    public NewsfeedGetRecommendedQuery getRecommended(final UserActor actor) {
        return new NewsfeedGetRecommendedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.getSuggestedSources")
    public NewsfeedGetSuggestedSourcesQuery getSuggestedSources(final UserActor actor) {
        return new NewsfeedGetSuggestedSourcesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.ignoreItem")
    public NewsfeedIgnoreItemQueryWithItem ignoreItemItem(final UserActor actor, final IgnoreItemType type) {
        return new NewsfeedIgnoreItemQueryWithItem(this.getClient(), actor, type);
    }
    
    @ApiMethod("newsfeed.saveList")
    public NewsfeedSaveListQuery saveList(final UserActor actor, final String title, final Long... sourceIds) {
        return new NewsfeedSaveListQuery(this.getClient(), actor, title, sourceIds);
    }
    
    @ApiMethod("newsfeed.saveList")
    public NewsfeedSaveListQuery saveList(final UserActor actor, final String title, final List<Long> sourceIds) {
        return new NewsfeedSaveListQuery(this.getClient(), actor, title, sourceIds);
    }
    
    @ApiMethod("newsfeed.saveList")
    public NewsfeedSaveListQuery saveList(final UserActor actor) {
        return new NewsfeedSaveListQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithExtendedStrict searchExtendedStrict(final UserActor actor) {
        return new NewsfeedSearchQueryWithExtendedStrict(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithExtendedStrict searchExtendedStrict(final ServiceActor actor) {
        return new NewsfeedSearchQueryWithExtendedStrict(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQuery search(final UserActor actor) {
        return new NewsfeedSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQuery search(final ServiceActor actor) {
        return new NewsfeedSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithExtended searchExtended(final UserActor actor) {
        return new NewsfeedSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithExtended searchExtended(final ServiceActor actor) {
        return new NewsfeedSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithStrict searchStrict(final UserActor actor) {
        return new NewsfeedSearchQueryWithStrict(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.search")
    public NewsfeedSearchQueryWithStrict searchStrict(final ServiceActor actor) {
        return new NewsfeedSearchQueryWithStrict(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.unignoreItem")
    public NewsfeedUnignoreItemQuery unignoreItem(final UserActor actor, final IgnoreItemType type) {
        return new NewsfeedUnignoreItemQuery(this.getClient(), actor, type);
    }
    
    @ApiMethod("newsfeed.unignoreItem")
    public NewsfeedUnignoreItemQuery unignoreItem(final UserActor actor) {
        return new NewsfeedUnignoreItemQuery(this.getClient(), actor);
    }
    
    @ApiMethod("newsfeed.unsubscribe")
    public NewsfeedUnsubscribeQuery unsubscribe(final UserActor actor, final UnsubscribeType type, final Integer itemId) {
        return new NewsfeedUnsubscribeQuery(this.getClient(), actor, type, itemId);
    }
    
    @ApiMethod("newsfeed.unsubscribe")
    public NewsfeedUnsubscribeQuery unsubscribe(final UserActor actor) {
        return new NewsfeedUnsubscribeQuery(this.getClient(), actor);
    }
}
