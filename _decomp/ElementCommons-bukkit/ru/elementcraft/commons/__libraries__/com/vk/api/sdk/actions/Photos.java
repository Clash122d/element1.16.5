// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveWallPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveOwnerPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveOwnerCoverPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveMessagesPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveMarketPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveMarketAlbumPhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosSaveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosReportCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosReportQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosReorderPhotosQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosReorderAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosRemoveTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosPutTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosMoveQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosMakeCoverQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetWallUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetUserPhotosQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetTagsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetOwnerPhotoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetOwnerCoverPhotoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetNewTagsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetMessagesUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetMarketUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetMarketAlbumUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetCommentsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetChatUploadServerQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetAllCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetAllQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetAlbumsCountQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosEditAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosDeleteAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosCreateCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosCreateAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosCopyQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos.PhotosConfirmTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Photos extends AbstractAction
{
    public Photos(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("photos.confirmTag")
    public PhotosConfirmTagQuery confirmTag(final UserActor actor, final String photoId, final Integer tagId) {
        return new PhotosConfirmTagQuery(this.getClient(), actor, photoId, tagId);
    }
    
    @ApiMethod("photos.confirmTag")
    public PhotosConfirmTagQuery confirmTag(final UserActor actor) {
        return new PhotosConfirmTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.copy")
    public PhotosCopyQuery copy(final UserActor actor, final Long ownerId, final Integer photoId) {
        return new PhotosCopyQuery(this.getClient(), actor, ownerId, photoId);
    }
    
    @ApiMethod("photos.copy")
    public PhotosCopyQuery copy(final UserActor actor) {
        return new PhotosCopyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.createAlbum")
    public PhotosCreateAlbumQuery createAlbum(final UserActor actor, final String title) {
        return new PhotosCreateAlbumQuery(this.getClient(), actor, title);
    }
    
    @ApiMethod("photos.createAlbum")
    public PhotosCreateAlbumQuery createAlbum(final UserActor actor) {
        return new PhotosCreateAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.createComment")
    public PhotosCreateCommentQuery createComment(final UserActor actor, final Integer photoId) {
        return new PhotosCreateCommentQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.createComment")
    public PhotosCreateCommentQuery createComment(final UserActor actor) {
        return new PhotosCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.delete")
    public PhotosDeleteQuery delete(final UserActor actor) {
        return new PhotosDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.deleteAlbum")
    public PhotosDeleteAlbumQuery deleteAlbum(final UserActor actor, final Integer albumId) {
        return new PhotosDeleteAlbumQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("photos.deleteAlbum")
    public PhotosDeleteAlbumQuery deleteAlbum(final UserActor actor) {
        return new PhotosDeleteAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.deleteComment")
    public PhotosDeleteCommentQuery deleteComment(final UserActor actor, final Integer commentId) {
        return new PhotosDeleteCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("photos.deleteComment")
    public PhotosDeleteCommentQuery deleteComment(final UserActor actor) {
        return new PhotosDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.edit")
    public PhotosEditQuery edit(final UserActor actor, final Integer photoId) {
        return new PhotosEditQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.edit")
    public PhotosEditQuery edit(final UserActor actor) {
        return new PhotosEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.editAlbum")
    public PhotosEditAlbumQuery editAlbum(final UserActor actor, final Integer albumId) {
        return new PhotosEditAlbumQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("photos.editAlbum")
    public PhotosEditAlbumQuery editAlbum(final UserActor actor) {
        return new PhotosEditAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.editComment")
    public PhotosEditCommentQuery editComment(final UserActor actor, final Integer commentId) {
        return new PhotosEditCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("photos.editComment")
    public PhotosEditCommentQuery editComment(final UserActor actor) {
        return new PhotosEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.get")
    public PhotosGetQuery get(final UserActor actor) {
        return new PhotosGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.get")
    public PhotosGetQuery get(final ServiceActor actor) {
        return new PhotosGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getAlbums")
    public PhotosGetAlbumsQuery getAlbums(final UserActor actor) {
        return new PhotosGetAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getAlbums")
    public PhotosGetAlbumsQuery getAlbums(final ServiceActor actor) {
        return new PhotosGetAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getAlbumsCount")
    public PhotosGetAlbumsCountQuery getAlbumsCount(final UserActor actor) {
        return new PhotosGetAlbumsCountQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getAll")
    public PhotosGetAllQuery getAll(final UserActor actor) {
        return new PhotosGetAllQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getAllComments")
    public PhotosGetAllCommentsQuery getAllComments(final UserActor actor) {
        return new PhotosGetAllCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final UserActor actor, final String... photos) {
        return new PhotosGetByIdQuery(this.getClient(), actor, photos);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final UserActor actor, final List<String> photos) {
        return new PhotosGetByIdQuery(this.getClient(), actor, photos);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final UserActor actor) {
        return new PhotosGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final ServiceActor actor, final String... photos) {
        return new PhotosGetByIdQuery(this.getClient(), actor, photos);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final ServiceActor actor, final List<String> photos) {
        return new PhotosGetByIdQuery(this.getClient(), actor, photos);
    }
    
    @ApiMethod("photos.getById")
    public PhotosGetByIdQuery getById(final ServiceActor actor) {
        return new PhotosGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getChatUploadServer")
    public PhotosGetChatUploadServerQuery getChatUploadServer(final UserActor actor, final Integer chatId) {
        return new PhotosGetChatUploadServerQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("photos.getChatUploadServer")
    public PhotosGetChatUploadServerQuery getChatUploadServer(final UserActor actor) {
        return new PhotosGetChatUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getChatUploadServer")
    public PhotosGetChatUploadServerQuery getChatUploadServer(final GroupActor actor, final Integer chatId) {
        return new PhotosGetChatUploadServerQuery(this.getClient(), actor, chatId);
    }
    
    @ApiMethod("photos.getChatUploadServer")
    public PhotosGetChatUploadServerQuery getChatUploadServer(final GroupActor actor) {
        return new PhotosGetChatUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getComments")
    public PhotosGetCommentsQuery getComments(final UserActor actor, final Integer photoId) {
        return new PhotosGetCommentsQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.getComments")
    public PhotosGetCommentsQuery getComments(final UserActor actor) {
        return new PhotosGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getComments")
    public PhotosGetCommentsQueryWithExtended getCommentsExtended(final UserActor actor, final Integer photoId) {
        return new PhotosGetCommentsQueryWithExtended(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.getMarketAlbumUploadServer")
    public PhotosGetMarketAlbumUploadServerQuery getMarketAlbumUploadServer(final UserActor actor, final Long groupId) {
        return new PhotosGetMarketAlbumUploadServerQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("photos.getMarketAlbumUploadServer")
    public PhotosGetMarketAlbumUploadServerQuery getMarketAlbumUploadServer(final UserActor actor) {
        return new PhotosGetMarketAlbumUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getMarketUploadServer")
    public PhotosGetMarketUploadServerQuery getMarketUploadServer(final UserActor actor, final Long groupId) {
        return new PhotosGetMarketUploadServerQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("photos.getMarketUploadServer")
    public PhotosGetMarketUploadServerQuery getMarketUploadServer(final UserActor actor) {
        return new PhotosGetMarketUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getMessagesUploadServer")
    public PhotosGetMessagesUploadServerQuery getMessagesUploadServer(final UserActor actor) {
        return new PhotosGetMessagesUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getMessagesUploadServer")
    public PhotosGetMessagesUploadServerQuery getMessagesUploadServer(final GroupActor actor) {
        return new PhotosGetMessagesUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getNewTags")
    public PhotosGetNewTagsQuery getNewTags(final UserActor actor) {
        return new PhotosGetNewTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getOwnerCoverPhotoUploadServer")
    public PhotosGetOwnerCoverPhotoUploadServerQuery getOwnerCoverPhotoUploadServer(final UserActor actor) {
        return new PhotosGetOwnerCoverPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getOwnerCoverPhotoUploadServer")
    public PhotosGetOwnerCoverPhotoUploadServerQuery getOwnerCoverPhotoUploadServer(final GroupActor actor) {
        return new PhotosGetOwnerCoverPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getOwnerPhotoUploadServer")
    public PhotosGetOwnerPhotoUploadServerQuery getOwnerPhotoUploadServer(final UserActor actor) {
        return new PhotosGetOwnerPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getTags")
    public PhotosGetTagsQuery getTags(final UserActor actor, final Integer photoId) {
        return new PhotosGetTagsQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.getTags")
    public PhotosGetTagsQuery getTags(final UserActor actor) {
        return new PhotosGetTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getUploadServer")
    public PhotosGetUploadServerQuery getUploadServer(final UserActor actor) {
        return new PhotosGetUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getUserPhotos")
    public PhotosGetUserPhotosQuery getUserPhotos(final UserActor actor) {
        return new PhotosGetUserPhotosQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.getWallUploadServer")
    public PhotosGetWallUploadServerQuery getWallUploadServer(final UserActor actor) {
        return new PhotosGetWallUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.makeCover")
    public PhotosMakeCoverQuery makeCover(final UserActor actor, final Integer photoId) {
        return new PhotosMakeCoverQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.makeCover")
    public PhotosMakeCoverQuery makeCover(final UserActor actor) {
        return new PhotosMakeCoverQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.move")
    public PhotosMoveQuery move(final UserActor actor, final Integer targetAlbumId, final Integer... photoIds) {
        return new PhotosMoveQuery(this.getClient(), actor, targetAlbumId, photoIds);
    }
    
    @ApiMethod("photos.move")
    public PhotosMoveQuery move(final UserActor actor, final Integer targetAlbumId, final List<Integer> photoIds) {
        return new PhotosMoveQuery(this.getClient(), actor, targetAlbumId, photoIds);
    }
    
    @ApiMethod("photos.move")
    public PhotosMoveQuery move(final UserActor actor) {
        return new PhotosMoveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.putTag")
    public PhotosPutTagQuery putTag(final UserActor actor, final Integer photoId, final Long userId) {
        return new PhotosPutTagQuery(this.getClient(), actor, photoId, userId);
    }
    
    @ApiMethod("photos.putTag")
    public PhotosPutTagQuery putTag(final UserActor actor) {
        return new PhotosPutTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.removeTag")
    public PhotosRemoveTagQuery removeTag(final UserActor actor, final Integer photoId, final Integer tagId) {
        return new PhotosRemoveTagQuery(this.getClient(), actor, photoId, tagId);
    }
    
    @ApiMethod("photos.removeTag")
    public PhotosRemoveTagQuery removeTag(final UserActor actor) {
        return new PhotosRemoveTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.reorderAlbums")
    public PhotosReorderAlbumsQuery reorderAlbums(final UserActor actor, final Integer albumId) {
        return new PhotosReorderAlbumsQuery(this.getClient(), actor, albumId);
    }
    
    @ApiMethod("photos.reorderAlbums")
    public PhotosReorderAlbumsQuery reorderAlbums(final UserActor actor) {
        return new PhotosReorderAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.reorderPhotos")
    public PhotosReorderPhotosQuery reorderPhotos(final UserActor actor, final Integer photoId) {
        return new PhotosReorderPhotosQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.reorderPhotos")
    public PhotosReorderPhotosQuery reorderPhotos(final UserActor actor) {
        return new PhotosReorderPhotosQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.report")
    public PhotosReportQuery report(final UserActor actor, final Long ownerId, final Integer photoId) {
        return new PhotosReportQuery(this.getClient(), actor, ownerId, photoId);
    }
    
    @ApiMethod("photos.report")
    public PhotosReportQuery report(final UserActor actor) {
        return new PhotosReportQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.reportComment")
    public PhotosReportCommentQuery reportComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new PhotosReportCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("photos.reportComment")
    public PhotosReportCommentQuery reportComment(final UserActor actor) {
        return new PhotosReportCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.restore")
    public PhotosRestoreQuery restore(final UserActor actor, final Integer photoId) {
        return new PhotosRestoreQuery(this.getClient(), actor, photoId);
    }
    
    @ApiMethod("photos.restore")
    public PhotosRestoreQuery restore(final UserActor actor) {
        return new PhotosRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.restoreComment")
    public PhotosRestoreCommentQuery restoreComment(final UserActor actor, final Integer commentId) {
        return new PhotosRestoreCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("photos.restoreComment")
    public PhotosRestoreCommentQuery restoreComment(final UserActor actor) {
        return new PhotosRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.save")
    public PhotosSaveQuery save(final UserActor actor) {
        return new PhotosSaveQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveMarketAlbumPhoto")
    public PhotosSaveMarketAlbumPhotoQuery saveMarketAlbumPhoto(final UserActor actor, final Long groupId, final String photo, final Integer server, final String hash) {
        return new PhotosSaveMarketAlbumPhotoQuery(this.getClient(), actor, groupId, photo, server, hash);
    }
    
    @ApiMethod("photos.saveMarketAlbumPhoto")
    public PhotosSaveMarketAlbumPhotoQuery saveMarketAlbumPhoto(final UserActor actor) {
        return new PhotosSaveMarketAlbumPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveMarketPhoto")
    public PhotosSaveMarketPhotoQuery saveMarketPhoto(final UserActor actor, final String photo, final Integer server, final String hash) {
        return new PhotosSaveMarketPhotoQuery(this.getClient(), actor, photo, server, hash);
    }
    
    @ApiMethod("photos.saveMarketPhoto")
    public PhotosSaveMarketPhotoQuery saveMarketPhoto(final UserActor actor) {
        return new PhotosSaveMarketPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveMessagesPhoto")
    public PhotosSaveMessagesPhotoQuery saveMessagesPhoto(final UserActor actor, final String photo) {
        return new PhotosSaveMessagesPhotoQuery(this.getClient(), actor, photo);
    }
    
    @ApiMethod("photos.saveMessagesPhoto")
    public PhotosSaveMessagesPhotoQuery saveMessagesPhoto(final UserActor actor) {
        return new PhotosSaveMessagesPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveMessagesPhoto")
    public PhotosSaveMessagesPhotoQuery saveMessagesPhoto(final GroupActor actor, final String photo) {
        return new PhotosSaveMessagesPhotoQuery(this.getClient(), actor, photo);
    }
    
    @ApiMethod("photos.saveMessagesPhoto")
    public PhotosSaveMessagesPhotoQuery saveMessagesPhoto(final GroupActor actor) {
        return new PhotosSaveMessagesPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveOwnerCoverPhoto")
    public PhotosSaveOwnerCoverPhotoQuery saveOwnerCoverPhoto(final UserActor actor) {
        return new PhotosSaveOwnerCoverPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveOwnerCoverPhoto")
    public PhotosSaveOwnerCoverPhotoQuery saveOwnerCoverPhoto(final GroupActor actor) {
        return new PhotosSaveOwnerCoverPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveOwnerPhoto")
    public PhotosSaveOwnerPhotoQuery saveOwnerPhoto(final UserActor actor) {
        return new PhotosSaveOwnerPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.saveWallPhoto")
    public PhotosSaveWallPhotoQuery saveWallPhoto(final UserActor actor, final String photo) {
        return new PhotosSaveWallPhotoQuery(this.getClient(), actor, photo);
    }
    
    @ApiMethod("photos.saveWallPhoto")
    public PhotosSaveWallPhotoQuery saveWallPhoto(final UserActor actor) {
        return new PhotosSaveWallPhotoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.search")
    public PhotosSearchQuery search(final UserActor actor) {
        return new PhotosSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("photos.search")
    public PhotosSearchQuery search(final ServiceActor actor) {
        return new PhotosSearchQuery(this.getClient(), actor);
    }
}
