// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesUnbanOwnerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesSendInteractionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesSearchQueryWithV5113;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesSaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesHideReplyQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesHideAllRepliesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetViewersQueryWithExtendedV5115;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetVideoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetStatsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetRepliesQueryWithV5113;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetPhotoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetDetailedStatsQueryWithV5200;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetByIdQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetBannedQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetBannedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesGetQueryWithV5113;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesDeleteQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories.StoriesBanOwnerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Stories extends AbstractAction
{
    public Stories(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("stories.banOwner")
    public StoriesBanOwnerQuery banOwner(final UserActor actor, final Long... ownersIds) {
        return new StoriesBanOwnerQuery(this.getClient(), actor, ownersIds);
    }
    
    @ApiMethod("stories.banOwner")
    public StoriesBanOwnerQuery banOwner(final UserActor actor, final List<Long> ownersIds) {
        return new StoriesBanOwnerQuery(this.getClient(), actor, ownersIds);
    }
    
    @ApiMethod("stories.banOwner")
    public StoriesBanOwnerQuery banOwner(final UserActor actor) {
        return new StoriesBanOwnerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.delete")
    public StoriesDeleteQuery delete(final UserActor actor) {
        return new StoriesDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.delete")
    public StoriesDeleteQuery delete(final GroupActor actor) {
        return new StoriesDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.get")
    public StoriesGetQueryWithV5113 getV5113(final UserActor actor) {
        return new StoriesGetQueryWithV5113(this.getClient(), actor);
    }
    
    @ApiMethod("stories.get")
    public StoriesGetQueryWithV5113 getV5113(final GroupActor actor) {
        return new StoriesGetQueryWithV5113(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getBanned")
    public StoriesGetBannedQuery getBanned(final UserActor actor) {
        return new StoriesGetBannedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getBanned")
    public StoriesGetBannedQueryWithExtended getBannedExtended(final UserActor actor) {
        return new StoriesGetBannedQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getById")
    public StoriesGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final String... stories) {
        return new StoriesGetByIdQueryWithExtended(this.getClient(), actor, stories);
    }
    
    @ApiMethod("stories.getById")
    public StoriesGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final List<String> stories) {
        return new StoriesGetByIdQueryWithExtended(this.getClient(), actor, stories);
    }
    
    @ApiMethod("stories.getById")
    public StoriesGetByIdQueryWithExtended getByIdExtended(final GroupActor actor, final String... stories) {
        return new StoriesGetByIdQueryWithExtended(this.getClient(), actor, stories);
    }
    
    @ApiMethod("stories.getById")
    public StoriesGetByIdQueryWithExtended getByIdExtended(final GroupActor actor, final List<String> stories) {
        return new StoriesGetByIdQueryWithExtended(this.getClient(), actor, stories);
    }
    
    @ApiMethod("stories.getDetailedStats")
    public StoriesGetDetailedStatsQueryWithV5200 getDetailedStatsV5200(final UserActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesGetDetailedStatsQueryWithV5200(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.getPhotoUploadServer")
    public StoriesGetPhotoUploadServerQuery getPhotoUploadServer(final UserActor actor) {
        return new StoriesGetPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getPhotoUploadServer")
    public StoriesGetPhotoUploadServerQuery getPhotoUploadServer(final GroupActor actor) {
        return new StoriesGetPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getReplies")
    public StoriesGetRepliesQueryWithV5113 getRepliesV5113(final UserActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesGetRepliesQueryWithV5113(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.getReplies")
    public StoriesGetRepliesQueryWithV5113 getRepliesV5113(final GroupActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesGetRepliesQueryWithV5113(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.getStats")
    public StoriesGetStatsQuery getStats(final UserActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesGetStatsQuery(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.getStats")
    public StoriesGetStatsQuery getStats(final UserActor actor) {
        return new StoriesGetStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getStats")
    public StoriesGetStatsQuery getStats(final GroupActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesGetStatsQuery(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.getStats")
    public StoriesGetStatsQuery getStats(final GroupActor actor) {
        return new StoriesGetStatsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getVideoUploadServer")
    public StoriesGetVideoUploadServerQuery getVideoUploadServer(final UserActor actor) {
        return new StoriesGetVideoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getVideoUploadServer")
    public StoriesGetVideoUploadServerQuery getVideoUploadServer(final GroupActor actor) {
        return new StoriesGetVideoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.getViewers")
    public StoriesGetViewersQueryWithExtendedV5115 getViewersExtendedV5115(final UserActor actor, final Integer storyId) {
        return new StoriesGetViewersQueryWithExtendedV5115(this.getClient(), actor, storyId);
    }
    
    @ApiMethod("stories.getViewers")
    public StoriesGetViewersQueryWithExtendedV5115 getViewersExtendedV5115(final GroupActor actor, final Integer storyId) {
        return new StoriesGetViewersQueryWithExtendedV5115(this.getClient(), actor, storyId);
    }
    
    @ApiMethod("stories.hideAllReplies")
    public StoriesHideAllRepliesQuery hideAllReplies(final UserActor actor, final Long ownerId) {
        return new StoriesHideAllRepliesQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("stories.hideAllReplies")
    public StoriesHideAllRepliesQuery hideAllReplies(final UserActor actor) {
        return new StoriesHideAllRepliesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.hideAllReplies")
    public StoriesHideAllRepliesQuery hideAllReplies(final GroupActor actor, final Long ownerId) {
        return new StoriesHideAllRepliesQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("stories.hideAllReplies")
    public StoriesHideAllRepliesQuery hideAllReplies(final GroupActor actor) {
        return new StoriesHideAllRepliesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.hideReply")
    public StoriesHideReplyQuery hideReply(final UserActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesHideReplyQuery(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.hideReply")
    public StoriesHideReplyQuery hideReply(final UserActor actor) {
        return new StoriesHideReplyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.hideReply")
    public StoriesHideReplyQuery hideReply(final GroupActor actor, final Long ownerId, final Integer storyId) {
        return new StoriesHideReplyQuery(this.getClient(), actor, ownerId, storyId);
    }
    
    @ApiMethod("stories.hideReply")
    public StoriesHideReplyQuery hideReply(final GroupActor actor) {
        return new StoriesHideReplyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.save")
    public StoriesSaveQuery save(final UserActor actor) {
        return new StoriesSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.save")
    public StoriesSaveQuery save(final GroupActor actor) {
        return new StoriesSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.search")
    public StoriesSearchQueryWithV5113 searchV5113(final UserActor actor) {
        return new StoriesSearchQueryWithV5113(this.getClient(), actor);
    }
    
    @ApiMethod("stories.sendInteraction")
    public StoriesSendInteractionQuery sendInteraction(final ServiceActor actor, final String accessKey) {
        return new StoriesSendInteractionQuery(this.getClient(), actor, accessKey);
    }
    
    @ApiMethod("stories.sendInteraction")
    public StoriesSendInteractionQuery sendInteraction(final ServiceActor actor) {
        return new StoriesSendInteractionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stories.unbanOwner")
    public StoriesUnbanOwnerQuery unbanOwner(final UserActor actor, final Long... ownersIds) {
        return new StoriesUnbanOwnerQuery(this.getClient(), actor, ownersIds);
    }
    
    @ApiMethod("stories.unbanOwner")
    public StoriesUnbanOwnerQuery unbanOwner(final UserActor actor, final List<Long> ownersIds) {
        return new StoriesUnbanOwnerQuery(this.getClient(), actor, ownersIds);
    }
    
    @ApiMethod("stories.unbanOwner")
    public StoriesUnbanOwnerQuery unbanOwner(final UserActor actor) {
        return new StoriesUnbanOwnerQuery(this.getClient(), actor);
    }
}
