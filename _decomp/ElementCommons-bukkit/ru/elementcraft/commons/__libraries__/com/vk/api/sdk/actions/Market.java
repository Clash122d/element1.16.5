// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketUngroupItemsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketSearchItemsBasicQueryWithBasic;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketSearchItemsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketSearchQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketSaveProductPhotoQueryWithId;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketReportCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.ReportCommentReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketReportQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketReorderItemsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketReorderAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketRemoveFromAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGroupItemsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetPropertiesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetProductPhotoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetOrdersQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetOrdersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetOrderItemsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetOrderByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetGroupOrdersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetCategoriesQueryWithNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetByIdQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetAlbumsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetAlbumByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketGetQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketFilterCategoriesQueryWithNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditPropertyVariantQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditPropertyQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditOrderQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketDeletePropertyVariantQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketDeletePropertyQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketDeleteAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketCreateCommentQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketAddToAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketAddPropertyVariantQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketAddPropertyQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketAddAlbumQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market.MarketAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Market extends AbstractAction
{
    public Market(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("market.add")
    public MarketAddQuery add(final UserActor actor, final Long ownerId, final String name, final String description, final Integer categoryId) {
        return new MarketAddQuery(this.getClient(), actor, ownerId, name, description, categoryId);
    }
    
    @ApiMethod("market.add")
    public MarketAddQuery add(final UserActor actor) {
        return new MarketAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.addAlbum")
    public MarketAddAlbumQuery addAlbum(final UserActor actor, final Long ownerId, final String title) {
        return new MarketAddAlbumQuery(this.getClient(), actor, ownerId, title);
    }
    
    @ApiMethod("market.addAlbum")
    public MarketAddAlbumQuery addAlbum(final UserActor actor) {
        return new MarketAddAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.addProperty")
    public MarketAddPropertyQuery addProperty(final UserActor actor, final Long groupId, final String title) {
        return new MarketAddPropertyQuery(this.getClient(), actor, groupId, title);
    }
    
    @ApiMethod("market.addProperty")
    public MarketAddPropertyQuery addProperty(final UserActor actor) {
        return new MarketAddPropertyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.addPropertyVariant")
    public MarketAddPropertyVariantQuery addPropertyVariant(final UserActor actor, final Long groupId, final Integer propertyId, final String title) {
        return new MarketAddPropertyVariantQuery(this.getClient(), actor, groupId, propertyId, title);
    }
    
    @ApiMethod("market.addPropertyVariant")
    public MarketAddPropertyVariantQuery addPropertyVariant(final UserActor actor) {
        return new MarketAddPropertyVariantQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.addToAlbum")
    public MarketAddToAlbumQuery addToAlbum(final UserActor actor, final Long ownerId, final Integer[] itemIds, final Integer... albumIds) {
        return new MarketAddToAlbumQuery(this.getClient(), actor, ownerId, itemIds, albumIds);
    }
    
    @ApiMethod("market.addToAlbum")
    public MarketAddToAlbumQuery addToAlbum(final UserActor actor, final Long ownerId, final List<Integer> itemIds, final List<Integer> albumIds) {
        return new MarketAddToAlbumQuery(this.getClient(), actor, ownerId, itemIds, albumIds);
    }
    
    @ApiMethod("market.addToAlbum")
    public MarketAddToAlbumQuery addToAlbum(final UserActor actor) {
        return new MarketAddToAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.createComment")
    public MarketCreateCommentQuery createComment(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketCreateCommentQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.createComment")
    public MarketCreateCommentQuery createComment(final UserActor actor) {
        return new MarketCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.delete")
    public MarketDeleteQuery delete(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketDeleteQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.delete")
    public MarketDeleteQuery delete(final UserActor actor) {
        return new MarketDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.deleteAlbum")
    public MarketDeleteAlbumQuery deleteAlbum(final UserActor actor, final Long ownerId, final Integer albumId) {
        return new MarketDeleteAlbumQuery(this.getClient(), actor, ownerId, albumId);
    }
    
    @ApiMethod("market.deleteAlbum")
    public MarketDeleteAlbumQuery deleteAlbum(final UserActor actor) {
        return new MarketDeleteAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.deleteComment")
    public MarketDeleteCommentQuery deleteComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new MarketDeleteCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("market.deleteComment")
    public MarketDeleteCommentQuery deleteComment(final UserActor actor) {
        return new MarketDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.deleteProperty")
    public MarketDeletePropertyQuery deleteProperty(final UserActor actor, final Long groupId, final Integer propertyId) {
        return new MarketDeletePropertyQuery(this.getClient(), actor, groupId, propertyId);
    }
    
    @ApiMethod("market.deleteProperty")
    public MarketDeletePropertyQuery deleteProperty(final UserActor actor) {
        return new MarketDeletePropertyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.deletePropertyVariant")
    public MarketDeletePropertyVariantQuery deletePropertyVariant(final UserActor actor, final Long groupId, final Integer variantId) {
        return new MarketDeletePropertyVariantQuery(this.getClient(), actor, groupId, variantId);
    }
    
    @ApiMethod("market.deletePropertyVariant")
    public MarketDeletePropertyVariantQuery deletePropertyVariant(final UserActor actor) {
        return new MarketDeletePropertyVariantQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.edit")
    public MarketEditQuery edit(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketEditQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.edit")
    public MarketEditQuery edit(final UserActor actor) {
        return new MarketEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editAlbum")
    public MarketEditAlbumQuery editAlbum(final UserActor actor, final Long ownerId, final Integer albumId, final String title) {
        return new MarketEditAlbumQuery(this.getClient(), actor, ownerId, albumId, title);
    }
    
    @ApiMethod("market.editAlbum")
    public MarketEditAlbumQuery editAlbum(final UserActor actor) {
        return new MarketEditAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editComment")
    public MarketEditCommentQuery editComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new MarketEditCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("market.editComment")
    public MarketEditCommentQuery editComment(final UserActor actor) {
        return new MarketEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editOrder")
    public MarketEditOrderQuery editOrder(final UserActor actor, final Long userId, final Integer orderId) {
        return new MarketEditOrderQuery(this.getClient(), actor, userId, orderId);
    }
    
    @ApiMethod("market.editOrder")
    public MarketEditOrderQuery editOrder(final UserActor actor) {
        return new MarketEditOrderQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editOrder")
    public MarketEditOrderQuery editOrder(final GroupActor actor, final Long userId, final Integer orderId) {
        return new MarketEditOrderQuery(this.getClient(), actor, userId, orderId);
    }
    
    @ApiMethod("market.editOrder")
    public MarketEditOrderQuery editOrder(final GroupActor actor) {
        return new MarketEditOrderQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editProperty")
    public MarketEditPropertyQuery editProperty(final UserActor actor, final Long groupId, final Integer propertyId, final String title) {
        return new MarketEditPropertyQuery(this.getClient(), actor, groupId, propertyId, title);
    }
    
    @ApiMethod("market.editProperty")
    public MarketEditPropertyQuery editProperty(final UserActor actor) {
        return new MarketEditPropertyQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.editPropertyVariant")
    public MarketEditPropertyVariantQuery editPropertyVariant(final UserActor actor, final Long groupId, final Integer variantId, final String title) {
        return new MarketEditPropertyVariantQuery(this.getClient(), actor, groupId, variantId, title);
    }
    
    @ApiMethod("market.editPropertyVariant")
    public MarketEditPropertyVariantQuery editPropertyVariant(final UserActor actor) {
        return new MarketEditPropertyVariantQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.filterCategories")
    public MarketFilterCategoriesQueryWithNew filterCategoriesNew(final UserActor actor) {
        return new MarketFilterCategoriesQueryWithNew(this.getClient(), actor);
    }
    
    @ApiMethod("market.get")
    public MarketGetQueryWithExtended getExtended(final UserActor actor, final Long ownerId) {
        return new MarketGetQueryWithExtended(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("market.get")
    public MarketGetQuery get(final UserActor actor, final Long ownerId) {
        return new MarketGetQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("market.get")
    public MarketGetQuery get(final UserActor actor) {
        return new MarketGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getAlbumById")
    public MarketGetAlbumByIdQuery getAlbumById(final UserActor actor, final Long ownerId, final Integer... albumIds) {
        return new MarketGetAlbumByIdQuery(this.getClient(), actor, ownerId, albumIds);
    }
    
    @ApiMethod("market.getAlbumById")
    public MarketGetAlbumByIdQuery getAlbumById(final UserActor actor, final Long ownerId, final List<Integer> albumIds) {
        return new MarketGetAlbumByIdQuery(this.getClient(), actor, ownerId, albumIds);
    }
    
    @ApiMethod("market.getAlbumById")
    public MarketGetAlbumByIdQuery getAlbumById(final UserActor actor) {
        return new MarketGetAlbumByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getAlbums")
    public MarketGetAlbumsQuery getAlbums(final UserActor actor, final Long ownerId) {
        return new MarketGetAlbumsQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("market.getAlbums")
    public MarketGetAlbumsQuery getAlbums(final UserActor actor) {
        return new MarketGetAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getById")
    public MarketGetByIdQuery getById(final UserActor actor, final String... itemIds) {
        return new MarketGetByIdQuery(this.getClient(), actor, itemIds);
    }
    
    @ApiMethod("market.getById")
    public MarketGetByIdQuery getById(final UserActor actor, final List<String> itemIds) {
        return new MarketGetByIdQuery(this.getClient(), actor, itemIds);
    }
    
    @ApiMethod("market.getById")
    public MarketGetByIdQuery getById(final UserActor actor) {
        return new MarketGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getById")
    public MarketGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final String... itemIds) {
        return new MarketGetByIdQueryWithExtended(this.getClient(), actor, itemIds);
    }
    
    @ApiMethod("market.getById")
    public MarketGetByIdQueryWithExtended getByIdExtended(final UserActor actor, final List<String> itemIds) {
        return new MarketGetByIdQueryWithExtended(this.getClient(), actor, itemIds);
    }
    
    @ApiMethod("market.getCategories")
    public MarketGetCategoriesQueryWithNew getCategoriesNew(final UserActor actor) {
        return new MarketGetCategoriesQueryWithNew(this.getClient(), actor);
    }
    
    @ApiMethod("market.getComments")
    public MarketGetCommentsQuery getComments(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketGetCommentsQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.getComments")
    public MarketGetCommentsQuery getComments(final UserActor actor) {
        return new MarketGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getGroupOrders")
    public MarketGetGroupOrdersQuery getGroupOrders(final UserActor actor) {
        return new MarketGetGroupOrdersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getGroupOrders")
    public MarketGetGroupOrdersQuery getGroupOrders(final GroupActor actor) {
        return new MarketGetGroupOrdersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrderById")
    public MarketGetOrderByIdQuery getOrderById(final UserActor actor, final Integer orderId) {
        return new MarketGetOrderByIdQuery(this.getClient(), actor, orderId);
    }
    
    @ApiMethod("market.getOrderById")
    public MarketGetOrderByIdQuery getOrderById(final UserActor actor) {
        return new MarketGetOrderByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrderById")
    public MarketGetOrderByIdQuery getOrderById(final GroupActor actor, final Integer orderId) {
        return new MarketGetOrderByIdQuery(this.getClient(), actor, orderId);
    }
    
    @ApiMethod("market.getOrderById")
    public MarketGetOrderByIdQuery getOrderById(final GroupActor actor) {
        return new MarketGetOrderByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrderItems")
    public MarketGetOrderItemsQuery getOrderItems(final UserActor actor, final Integer orderId) {
        return new MarketGetOrderItemsQuery(this.getClient(), actor, orderId);
    }
    
    @ApiMethod("market.getOrderItems")
    public MarketGetOrderItemsQuery getOrderItems(final UserActor actor) {
        return new MarketGetOrderItemsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrderItems")
    public MarketGetOrderItemsQuery getOrderItems(final GroupActor actor, final Integer orderId) {
        return new MarketGetOrderItemsQuery(this.getClient(), actor, orderId);
    }
    
    @ApiMethod("market.getOrderItems")
    public MarketGetOrderItemsQuery getOrderItems(final GroupActor actor) {
        return new MarketGetOrderItemsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrders")
    public MarketGetOrdersQuery getOrders(final UserActor actor) {
        return new MarketGetOrdersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getOrders")
    public MarketGetOrdersQueryWithExtended getOrdersExtended(final UserActor actor) {
        return new MarketGetOrdersQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("market.getProductPhotoUploadServer")
    public MarketGetProductPhotoUploadServerQuery getProductPhotoUploadServer(final UserActor actor, final Long groupId) {
        return new MarketGetProductPhotoUploadServerQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("market.getProductPhotoUploadServer")
    public MarketGetProductPhotoUploadServerQuery getProductPhotoUploadServer(final UserActor actor) {
        return new MarketGetProductPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.getProperties")
    public MarketGetPropertiesQuery getProperties(final UserActor actor, final Long groupId) {
        return new MarketGetPropertiesQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("market.getProperties")
    public MarketGetPropertiesQuery getProperties(final UserActor actor) {
        return new MarketGetPropertiesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.groupItems")
    public MarketGroupItemsQuery groupItems(final UserActor actor, final Long groupId, final Integer... itemIds) {
        return new MarketGroupItemsQuery(this.getClient(), actor, groupId, itemIds);
    }
    
    @ApiMethod("market.groupItems")
    public MarketGroupItemsQuery groupItems(final UserActor actor, final Long groupId, final List<Integer> itemIds) {
        return new MarketGroupItemsQuery(this.getClient(), actor, groupId, itemIds);
    }
    
    @ApiMethod("market.groupItems")
    public MarketGroupItemsQuery groupItems(final UserActor actor) {
        return new MarketGroupItemsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.removeFromAlbum")
    public MarketRemoveFromAlbumQuery removeFromAlbum(final UserActor actor, final Long ownerId, final Integer itemId, final Integer... albumIds) {
        return new MarketRemoveFromAlbumQuery(this.getClient(), actor, ownerId, itemId, albumIds);
    }
    
    @ApiMethod("market.removeFromAlbum")
    public MarketRemoveFromAlbumQuery removeFromAlbum(final UserActor actor, final Long ownerId, final Integer itemId, final List<Integer> albumIds) {
        return new MarketRemoveFromAlbumQuery(this.getClient(), actor, ownerId, itemId, albumIds);
    }
    
    @ApiMethod("market.removeFromAlbum")
    public MarketRemoveFromAlbumQuery removeFromAlbum(final UserActor actor) {
        return new MarketRemoveFromAlbumQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.reorderAlbums")
    public MarketReorderAlbumsQuery reorderAlbums(final UserActor actor, final Long ownerId, final Integer albumId) {
        return new MarketReorderAlbumsQuery(this.getClient(), actor, ownerId, albumId);
    }
    
    @ApiMethod("market.reorderAlbums")
    public MarketReorderAlbumsQuery reorderAlbums(final UserActor actor) {
        return new MarketReorderAlbumsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.reorderItems")
    public MarketReorderItemsQuery reorderItems(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketReorderItemsQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.reorderItems")
    public MarketReorderItemsQuery reorderItems(final UserActor actor) {
        return new MarketReorderItemsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.report")
    public MarketReportQuery report(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketReportQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.report")
    public MarketReportQuery report(final UserActor actor) {
        return new MarketReportQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.reportComment")
    public MarketReportCommentQuery reportComment(final UserActor actor, final Long ownerId, final Integer commentId, final ReportCommentReason reason) {
        return new MarketReportCommentQuery(this.getClient(), actor, ownerId, commentId, reason);
    }
    
    @ApiMethod("market.reportComment")
    public MarketReportCommentQuery reportComment(final UserActor actor) {
        return new MarketReportCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.restore")
    public MarketRestoreQuery restore(final UserActor actor, final Long ownerId, final Integer itemId) {
        return new MarketRestoreQuery(this.getClient(), actor, ownerId, itemId);
    }
    
    @ApiMethod("market.restore")
    public MarketRestoreQuery restore(final UserActor actor) {
        return new MarketRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.restoreComment")
    public MarketRestoreCommentQuery restoreComment(final UserActor actor, final Long ownerId, final Integer commentId) {
        return new MarketRestoreCommentQuery(this.getClient(), actor, ownerId, commentId);
    }
    
    @ApiMethod("market.restoreComment")
    public MarketRestoreCommentQuery restoreComment(final UserActor actor) {
        return new MarketRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.saveProductPhoto")
    public MarketSaveProductPhotoQueryWithId saveProductPhotoId(final UserActor actor, final String uploadResponse) {
        return new MarketSaveProductPhotoQueryWithId(this.getClient(), actor, uploadResponse);
    }
    
    @ApiMethod("market.search")
    public MarketSearchQueryWithExtended searchExtended(final UserActor actor, final Long ownerId) {
        return new MarketSearchQueryWithExtended(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("market.search")
    public MarketSearchQuery search(final UserActor actor, final Long ownerId) {
        return new MarketSearchQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("market.search")
    public MarketSearchQuery search(final UserActor actor) {
        return new MarketSearchQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.searchItems")
    public MarketSearchItemsQuery searchItems(final UserActor actor, final String q) {
        return new MarketSearchItemsQuery(this.getClient(), actor, q);
    }
    
    @ApiMethod("market.searchItems")
    public MarketSearchItemsQuery searchItems(final UserActor actor) {
        return new MarketSearchItemsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("market.searchItemsBasic")
    public MarketSearchItemsBasicQueryWithBasic searchItemsBasicBasic(final UserActor actor, final String q) {
        return new MarketSearchItemsBasicQueryWithBasic(this.getClient(), actor, q);
    }
    
    @ApiMethod("market.ungroupItems")
    public MarketUngroupItemsQuery ungroupItems(final UserActor actor, final Long groupId, final Integer itemGroupId) {
        return new MarketUngroupItemsQuery(this.getClient(), actor, groupId, itemGroupId);
    }
    
    @ApiMethod("market.ungroupItems")
    public MarketUngroupItemsQuery ungroupItems(final UserActor actor) {
        return new MarketUngroupItemsQuery(this.getClient(), actor);
    }
}
