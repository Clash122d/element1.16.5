// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallUnpinQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallSearchQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallRepostQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallReportPostQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.ReportPostReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallReportCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.ReportCommentReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallPostAdsStealthQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallPostQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallPinQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallParseAttachedLinkQuery;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallOpenCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetRepostsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetCommentsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetCommentQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetByIdQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetByIdQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallGetQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallEditAdsStealthQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallCreateCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallCloseCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall.WallCheckCopyrightLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Wall extends AbstractAction
{
    public Wall(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("wall.checkCopyrightLink")
    public WallCheckCopyrightLinkQuery checkCopyrightLink(final UserActor actor, final String link) {
        return new WallCheckCopyrightLinkQuery(this.getClient(), actor, link);
    }
    
    @ApiMethod("wall.checkCopyrightLink")
    public WallCheckCopyrightLinkQuery checkCopyrightLink(final UserActor actor) {
        return new WallCheckCopyrightLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.closeComments")
    public WallCloseCommentsQuery closeComments(final UserActor actor, final Long ownerId, final Integer postId) {
        return new WallCloseCommentsQuery(this.getClient(), actor, ownerId, postId);
    }
    
    @ApiMethod("wall.closeComments")
    public WallCloseCommentsQuery closeComments(final UserActor actor) {
        return new WallCloseCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.closeComments")
    public WallCloseCommentsQuery closeComments(final GroupActor actor, final Long ownerId, final Integer postId) {
        return new WallCloseCommentsQuery(this.getClient(), actor, ownerId, postId);
    }
    
    @ApiMethod("wall.closeComments")
    public WallCloseCommentsQuery closeComments(final GroupActor actor) {
        return new WallCloseCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.createComment")
    public WallCreateCommentQuery createComment(final UserActor actor, final Integer postId) {
        return new WallCreateCommentQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.createComment")
    public WallCreateCommentQuery createComment(final UserActor actor) {
        return new WallCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.createComment")
    public WallCreateCommentQuery createComment(final GroupActor actor, final Integer postId) {
        return new WallCreateCommentQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.createComment")
    public WallCreateCommentQuery createComment(final GroupActor actor) {
        return new WallCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.delete")
    public WallDeleteQuery delete(final UserActor actor) {
        return new WallDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.deleteComment")
    public WallDeleteCommentQuery deleteComment(final UserActor actor, final Integer commentId) {
        return new WallDeleteCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("wall.deleteComment")
    public WallDeleteCommentQuery deleteComment(final UserActor actor) {
        return new WallDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.edit")
    public WallEditQuery edit(final UserActor actor, final Integer postId) {
        return new WallEditQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.edit")
    public WallEditQuery edit(final UserActor actor) {
        return new WallEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.editAdsStealth")
    public WallEditAdsStealthQuery editAdsStealth(final UserActor actor, final Integer postId) {
        return new WallEditAdsStealthQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.editAdsStealth")
    public WallEditAdsStealthQuery editAdsStealth(final UserActor actor) {
        return new WallEditAdsStealthQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.editComment")
    public WallEditCommentQuery editComment(final UserActor actor, final Integer commentId) {
        return new WallEditCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("wall.editComment")
    public WallEditCommentQuery editComment(final UserActor actor) {
        return new WallEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.get")
    public WallGetQueryWithExtended getExtended(final UserActor actor) {
        return new WallGetQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.get")
    public WallGetQueryWithExtended getExtended(final ServiceActor actor) {
        return new WallGetQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.get")
    public WallGetQuery get(final UserActor actor) {
        return new WallGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.get")
    public WallGetQuery get(final ServiceActor actor) {
        return new WallGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final String... posts) {
        return new WallGetByIdQueryWithExtended(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final List<String> posts) {
        return new WallGetByIdQueryWithExtended(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQueryWithExtended getByIdExtended(final ServiceActor actor, final String... posts) {
        return new WallGetByIdQueryWithExtended(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQueryWithExtended getByIdExtended(final ServiceActor actor, final List<String> posts) {
        return new WallGetByIdQueryWithExtended(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final UserActor actor, final String... posts) {
        return new WallGetByIdQuery(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final UserActor actor, final List<String> posts) {
        return new WallGetByIdQuery(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final UserActor actor) {
        return new WallGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final ServiceActor actor, final String... posts) {
        return new WallGetByIdQuery(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final ServiceActor actor, final List<String> posts) {
        return new WallGetByIdQuery(this.getClient(), actor, posts);
    }
    
    @ApiMethod("wall.getById")
    public WallGetByIdQuery getById(final ServiceActor actor) {
        return new WallGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getComment")
    public WallGetCommentQueryWithExtended getCommentExtended(final UserActor actor, final Integer commentId) {
        return new WallGetCommentQueryWithExtended(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("wall.getComment")
    public WallGetCommentQuery getComment(final UserActor actor, final Integer commentId) {
        return new WallGetCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("wall.getComment")
    public WallGetCommentQuery getComment(final UserActor actor) {
        return new WallGetCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getComments")
    public WallGetCommentsQueryWithExtended getCommentsExtended(final UserActor actor) {
        return new WallGetCommentsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getComments")
    public WallGetCommentsQueryWithExtended getCommentsExtended(final ServiceActor actor) {
        return new WallGetCommentsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getComments")
    public WallGetCommentsQuery getComments(final UserActor actor) {
        return new WallGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getComments")
    public WallGetCommentsQuery getComments(final ServiceActor actor) {
        return new WallGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getReposts")
    public WallGetRepostsQuery getReposts(final UserActor actor) {
        return new WallGetRepostsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.getReposts")
    public WallGetRepostsQuery getReposts(final ServiceActor actor) {
        return new WallGetRepostsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.openComments")
    public WallOpenCommentsQuery openComments(final UserActor actor, final Long ownerId, final Integer postId) {
        return new WallOpenCommentsQuery(this.getClient(), actor, ownerId, postId);
    }
    
    @ApiMethod("wall.openComments")
    public WallOpenCommentsQuery openComments(final UserActor actor) {
        return new WallOpenCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.openComments")
    public WallOpenCommentsQuery openComments(final GroupActor actor, final Long ownerId, final Integer postId) {
        return new WallOpenCommentsQuery(this.getClient(), actor, ownerId, postId);
    }
    
    @ApiMethod("wall.openComments")
    public WallOpenCommentsQuery openComments(final GroupActor actor) {
        return new WallOpenCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.parseAttachedLink")
    public WallParseAttachedLinkQuery parseAttachedLink(final UserActor actor, final JsonObject... links) {
        return new WallParseAttachedLinkQuery(this.getClient(), actor, links);
    }
    
    @ApiMethod("wall.parseAttachedLink")
    public WallParseAttachedLinkQuery parseAttachedLink(final UserActor actor, final List<JsonObject> links) {
        return new WallParseAttachedLinkQuery(this.getClient(), actor, links);
    }
    
    @ApiMethod("wall.parseAttachedLink")
    public WallParseAttachedLinkQuery parseAttachedLink(final UserActor actor) {
        return new WallParseAttachedLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.pin")
    public WallPinQuery pin(final UserActor actor, final Integer postId) {
        return new WallPinQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.pin")
    public WallPinQuery pin(final UserActor actor) {
        return new WallPinQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.post")
    public WallPostQuery post(final UserActor actor) {
        return new WallPostQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.postAdsStealth")
    public WallPostAdsStealthQuery postAdsStealth(final UserActor actor, final Long ownerId) {
        return new WallPostAdsStealthQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("wall.postAdsStealth")
    public WallPostAdsStealthQuery postAdsStealth(final UserActor actor) {
        return new WallPostAdsStealthQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.reportComment")
    public WallReportCommentQuery reportComment(final UserActor actor, final Long ownerId, final Integer commentId, final ReportCommentReason reason) {
        return new WallReportCommentQuery(this.getClient(), actor, ownerId, commentId, reason);
    }
    
    @ApiMethod("wall.reportComment")
    public WallReportCommentQuery reportComment(final UserActor actor) {
        return new WallReportCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.reportPost")
    public WallReportPostQuery reportPost(final UserActor actor, final Long ownerId, final Integer postId, final ReportPostReason reason) {
        return new WallReportPostQuery(this.getClient(), actor, ownerId, postId, reason);
    }
    
    @ApiMethod("wall.reportPost")
    public WallReportPostQuery reportPost(final UserActor actor) {
        return new WallReportPostQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.repost")
    public WallRepostQuery repost(final UserActor actor, final String object) {
        return new WallRepostQuery(this.getClient(), actor, object);
    }
    
    @ApiMethod("wall.repost")
    public WallRepostQuery repost(final UserActor actor) {
        return new WallRepostQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.restore")
    public WallRestoreQuery restore(final UserActor actor) {
        return new WallRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.restoreComment")
    public WallRestoreCommentQuery restoreComment(final UserActor actor, final Integer commentId) {
        return new WallRestoreCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("wall.restoreComment")
    public WallRestoreCommentQuery restoreComment(final UserActor actor) {
        return new WallRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.search")
    public WallSearchQuery search(final UserActor actor) {
        return new WallSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.search")
    public WallSearchQuery search(final ServiceActor actor) {
        return new WallSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("wall.search")
    public WallSearchQueryWithExtended searchExtended(final UserActor actor) {
        return new WallSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.search")
    public WallSearchQueryWithExtended searchExtended(final ServiceActor actor) {
        return new WallSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("wall.unpin")
    public WallUnpinQuery unpin(final UserActor actor, final Integer postId) {
        return new WallUnpinQuery(this.getClient(), actor, postId);
    }
    
    @ApiMethod("wall.unpin")
    public WallUnpinQuery unpin(final UserActor actor) {
        return new WallUnpinQuery(this.getClient(), actor);
    }
}
