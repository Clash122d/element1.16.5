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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetAppImageUploadServerImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.GetAppImageUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsGetAppImageUploadServerQuery extends AbstractQueryBuilder<AppWidgetsGetAppImageUploadServerQuery, GetAppImageUploadServerResponse>
{
    public AppWidgetsGetAppImageUploadServerQuery(final VkApiClient client, final ServiceActor actor, final GetAppImageUploadServerImageType imageType) {
        super(client, "appWidgets.getAppImageUploadServer", GetAppImageUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.imageType(imageType);
    }
    
    public AppWidgetsGetAppImageUploadServerQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "appWidgets.getAppImageUploadServer", GetAppImageUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("image_type")
    public AppWidgetsGetAppImageUploadServerQuery imageType(final GetAppImageUploadServerImageType value) {
        return ((AbstractQueryBuilder<AppWidgetsGetAppImageUploadServerQuery, R>)this).unsafeParam("image_type", (EnumParam)value);
    }
    
    @Override
    protected AppWidgetsGetAppImageUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("image_type", "access_token");
    }
}
