// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoUnpinCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoStopStreamingQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoStartStreamingQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoSearchQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoSaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoReportCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoReportQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoReorderVideosQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoReorderAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoRemoveFromAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoLiveGetCategoriesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetLongPollServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetCommentsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetAlbumsByVideoQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetAlbumsByVideoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetAlbumsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetAlbumByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoEditAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoDeleteAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoCreateCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoAddToAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoAddAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video.VideoAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Video extends AbstractAction
{
    public Video(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("video.add")
    public VideoAddQuery add(final UserActor actor, final Integer videoId, final Long ownerId) {
        return new VideoAddQuery(this.getClient(), actor, videoId, ownerId);
    }
    
    @ApiMethod("video.add")
    public VideoAddQuery add(final UserActor actor) {
        return new VideoAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.addAlbum")
    public VideoAddAlbumQuery addAlbum(final UserActor actor) {
        return new VideoAddAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.addToAlbum")
    public VideoAddToAlbumQuery addToAlbum(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoAddToAlbumQuery(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.addToAlbum")
    public VideoAddToAlbumQuery addToAlbum(final UserActor actor) {
        return new VideoAddToAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.createComment")
    public VideoCreateCommentQuery createComment(final UserActor actor, final Integer videoId) {
        return new VideoCreateCommentQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.createComment")
    public VideoCreateCommentQuery createComment(final UserActor actor) {
        return new VideoCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.delete")
    public VideoDeleteQuery delete(final UserActor actor, final Integer videoId) {
        return new VideoDeleteQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.delete")
    public VideoDeleteQuery delete(final UserActor actor) {
        return new VideoDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.deleteAlbum")
    public VideoDeleteAlbumQuery deleteAlbum(final UserActor actor, final Integer albumId) {
        return new VideoDeleteAlbumQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("video.deleteAlbum")
    public VideoDeleteAlbumQuery deleteAlbum(final UserActor actor) {
        return new VideoDeleteAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.deleteComment")
    public VideoDeleteCommentQuery deleteComment(final UserActor actor, final Integer commentId) {
        return new VideoDeleteCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("video.deleteComment")
    public VideoDeleteCommentQuery deleteComment(final UserActor actor) {
        return new VideoDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.edit")
    public VideoEditQuery edit(final UserActor actor, final Integer videoId) {
        return new VideoEditQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.edit")
    public VideoEditQuery edit(final UserActor actor) {
        return new VideoEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.editAlbum")
    public VideoEditAlbumQuery editAlbum(final UserActor actor, final Integer albumId) {
        return new VideoEditAlbumQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("video.editAlbum")
    public VideoEditAlbumQuery editAlbum(final UserActor actor) {
        return new VideoEditAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.editComment")
    public VideoEditCommentQuery editComment(final UserActor actor, final Integer commentId) {
        return new VideoEditCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("video.editComment")
    public VideoEditCommentQuery editComment(final UserActor actor) {
        return new VideoEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.get")
    public VideoGetQuery get(final UserActor actor) {
        return new VideoGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.getAlbumById")
    public VideoGetAlbumByIdQuery getAlbumById(final UserActor actor, final Integer albumId) {
        return new VideoGetAlbumByIdQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("video.getAlbumById")
    public VideoGetAlbumByIdQuery getAlbumById(final UserActor actor) {
        return new VideoGetAlbumByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.getAlbums")
    public VideoGetAlbumsQueryWithExtended getAlbumsExtended(final UserActor actor) {
        return new VideoGetAlbumsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("video.getAlbums")
    public VideoGetAlbumsQuery getAlbums(final UserActor actor) {
        return new VideoGetAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.getAlbumsByVideo")
    public VideoGetAlbumsByVideoQuery getAlbumsByVideo(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoGetAlbumsByVideoQuery(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.getAlbumsByVideo")
    public VideoGetAlbumsByVideoQuery getAlbumsByVideo(final UserActor actor) {
        return new VideoGetAlbumsByVideoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.getAlbumsByVideo")
    public VideoGetAlbumsByVideoQueryWithExtended getAlbumsByVideoExtended(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoGetAlbumsByVideoQueryWithExtended(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.getComments")
    public VideoGetCommentsQuery getComments(final UserActor actor, final Integer videoId) {
        return new VideoGetCommentsQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.getComments")
    public VideoGetCommentsQuery getComments(final UserActor actor) {
        return new VideoGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.getComments")
    public VideoGetCommentsQueryWithExtended getCommentsExtended(final UserActor actor, final Integer videoId) {
        return new VideoGetCommentsQueryWithExtended(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.getLongPollServer")
    public VideoGetLongPollServerQuery getLongPollServer(final UserActor actor, final Integer videoId) {
        return new VideoGetLongPollServerQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.getLongPollServer")
    public VideoGetLongPollServerQuery getLongPollServer(final UserActor actor) {
        return new VideoGetLongPollServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.liveGetCategories")
    public VideoLiveGetCategoriesQuery liveGetCategories(final UserActor actor) {
        return new VideoLiveGetCategoriesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.removeFromAlbum")
    public VideoRemoveFromAlbumQuery removeFromAlbum(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoRemoveFromAlbumQuery(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.removeFromAlbum")
    public VideoRemoveFromAlbumQuery removeFromAlbum(final UserActor actor) {
        return new VideoRemoveFromAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.reorderAlbums")
    public VideoReorderAlbumsQuery reorderAlbums(final UserActor actor, final Integer albumId) {
        return new VideoReorderAlbumsQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("video.reorderAlbums")
    public VideoReorderAlbumsQuery reorderAlbums(final UserActor actor) {
        return new VideoReorderAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.reorderVideos")
    public VideoReorderVideosQuery reorderVideos(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoReorderVideosQuery(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.reorderVideos")
    public VideoReorderVideosQuery reorderVideos(final UserActor actor) {
        return new VideoReorderVideosQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.report")
    public VideoReportQuery report(final UserActor actor, final Long ownerId, final Integer videoId) {
        return new VideoReportQuery(this.getClient(), actor, ownerId, videoId);
    }
    
    @ApiMethod("video.report")
    public VideoReportQuery report(final UserActor actor) {
        return new VideoReportQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.reportComment")
    public VideoReportCommentQuery reportComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new VideoReportCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("video.reportComment")
    public VideoReportCommentQuery reportComment(final UserActor actor) {
        return new VideoReportCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.restore")
    public VideoRestoreQuery restore(final UserActor actor, final Integer videoId) {
        return new VideoRestoreQuery(this.getClient(), actor, videoId);
    }
    
    @ApiMethod("video.restore")
    public VideoRestoreQuery restore(final UserActor actor) {
        return new VideoRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.restoreComment")
    public VideoRestoreCommentQuery restoreComment(final UserActor actor, final Integer commentId) {
        return new VideoRestoreCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("video.restoreComment")
    public VideoRestoreCommentQuery restoreComment(final UserActor actor) {
        return new VideoRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.save")
    public VideoSaveQuery save(final UserActor actor) {
        return new VideoSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.search")
    public VideoSearchQuery search(final UserActor actor) {
        return new VideoSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.search")
    public VideoSearchQueryWithExtended searchExtended(final UserActor actor) {
        return new VideoSearchQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("video.startStreaming")
    public VideoStartStreamingQuery startStreaming(final UserActor actor) {
        return new VideoStartStreamingQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.stopStreaming")
    public VideoStopStreamingQuery stopStreaming(final UserActor actor) {
        return new VideoStopStreamingQuery(this.getClient(), actor);
    }
    
    @ApiMethod("video.unpinComment")
    public VideoUnpinCommentQuery unpinComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new VideoUnpinCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("video.unpinComment")
    public VideoUnpinCommentQuery unpinComment(final UserActor actor) {
        return new VideoUnpinCommentQuery(this.getClient(), actor);
    }
}
