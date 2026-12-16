// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsUpdateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.UpdateType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsSaveGroupImageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsSaveAppImageQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsGetImagesByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsGetGroupImagesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsGetGroupImageUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetGroupImageUploadServerImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsGetAppImagesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets.AppWidgetsGetAppImageUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetAppImageUploadServerImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class AppWidgets extends AbstractAction
{
    public AppWidgets(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("appWidgets.getAppImageUploadServer")
    public AppWidgetsGetAppImageUploadServerQuery getAppImageUploadServer(final ServiceActor actor, final GetAppImageUploadServerImageType imageType) {
        return new AppWidgetsGetAppImageUploadServerQuery(this.getClient(), actor, imageType);
    }
    
    @ApiMethod("appWidgets.getAppImageUploadServer")
    public AppWidgetsGetAppImageUploadServerQuery getAppImageUploadServer(final ServiceActor actor) {
        return new AppWidgetsGetAppImageUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getAppImages")
    public AppWidgetsGetAppImagesQuery getAppImages(final UserActor actor) {
        return new AppWidgetsGetAppImagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getAppImages")
    public AppWidgetsGetAppImagesQuery getAppImages(final GroupActor actor) {
        return new AppWidgetsGetAppImagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getAppImages")
    public AppWidgetsGetAppImagesQuery getAppImages(final ServiceActor actor) {
        return new AppWidgetsGetAppImagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getGroupImageUploadServer")
    public AppWidgetsGetGroupImageUploadServerQuery getGroupImageUploadServer(final GroupActor actor, final GetGroupImageUploadServerImageType imageType) {
        return new AppWidgetsGetGroupImageUploadServerQuery(this.getClient(), actor, imageType);
    }
    
    @ApiMethod("appWidgets.getGroupImageUploadServer")
    public AppWidgetsGetGroupImageUploadServerQuery getGroupImageUploadServer(final GroupActor actor) {
        return new AppWidgetsGetGroupImageUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getGroupImages")
    public AppWidgetsGetGroupImagesQuery getGroupImages(final GroupActor actor) {
        return new AppWidgetsGetGroupImagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final UserActor actor, final String... images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final UserActor actor, final List<String> images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final UserActor actor) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final GroupActor actor, final String... images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final GroupActor actor, final List<String> images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final GroupActor actor) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final ServiceActor actor, final String... images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final ServiceActor actor, final List<String> images) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor, images);
    }
    
    @ApiMethod("appWidgets.getImagesById")
    public AppWidgetsGetImagesByIdQuery getImagesById(final ServiceActor actor) {
        return new AppWidgetsGetImagesByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.saveAppImage")
    public AppWidgetsSaveAppImageQuery saveAppImage(final ServiceActor actor, final String hash, final String image) {
        return new AppWidgetsSaveAppImageQuery(this.getClient(), actor, hash, image);
    }
    
    @ApiMethod("appWidgets.saveAppImage")
    public AppWidgetsSaveAppImageQuery saveAppImage(final ServiceActor actor) {
        return new AppWidgetsSaveAppImageQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.saveGroupImage")
    public AppWidgetsSaveGroupImageQuery saveGroupImage(final GroupActor actor, final String hash, final String image) {
        return new AppWidgetsSaveGroupImageQuery(this.getClient(), actor, hash, image);
    }
    
    @ApiMethod("appWidgets.saveGroupImage")
    public AppWidgetsSaveGroupImageQuery saveGroupImage(final GroupActor actor) {
        return new AppWidgetsSaveGroupImageQuery(this.getClient(), actor);
    }
    
    @ApiMethod("appWidgets.update")
    public AppWidgetsUpdateQuery update(final GroupActor actor, final String code, final UpdateType type) {
        return new AppWidgetsUpdateQuery(this.getClient(), actor, code, type);
    }
    
    @ApiMethod("appWidgets.update")
    public AppWidgetsUpdateQuery update(final GroupActor actor) {
        return new AppWidgetsUpdateQuery(this.getClient(), actor);
    }
}
