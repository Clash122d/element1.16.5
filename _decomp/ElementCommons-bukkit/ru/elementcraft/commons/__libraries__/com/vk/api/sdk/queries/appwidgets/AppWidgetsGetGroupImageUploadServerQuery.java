// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetGroupImageUploadServerImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.GetGroupImageUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsGetGroupImageUploadServerQuery extends AbstractQueryBuilder<AppWidgetsGetGroupImageUploadServerQuery, GetGroupImageUploadServerResponse>
{
    public AppWidgetsGetGroupImageUploadServerQuery(final VkApiClient client, final GroupActor actor, final GetGroupImageUploadServerImageType imageType) {
        super(client, "appWidgets.getGroupImageUploadServer", GetGroupImageUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.imageType(imageType);
    }
    
    public AppWidgetsGetGroupImageUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.getGroupImageUploadServer", GetGroupImageUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("image_type")
    public AppWidgetsGetGroupImageUploadServerQuery imageType(final GetGroupImageUploadServerImageType value) {
        return ((AbstractQueryBuilder<AppWidgetsGetGroupImageUploadServerQuery, R>)this).unsafeParam("image_type", (EnumParam)value);
    }
    
    @Override
    protected AppWidgetsGetGroupImageUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("image_type", "access_token");
    }
}
