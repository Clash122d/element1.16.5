// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetAppImagesImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.GetAppImagesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsGetAppImagesQuery extends AbstractQueryBuilder<AppWidgetsGetAppImagesQuery, GetAppImagesResponse>
{
    public AppWidgetsGetAppImagesQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.getAppImages", GetAppImagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public AppWidgetsGetAppImagesQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "appWidgets.getAppImages", GetAppImagesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppWidgetsGetAppImagesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "appWidgets.getAppImages", GetAppImagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public AppWidgetsGetAppImagesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AppWidgetsGetAppImagesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public AppWidgetsGetAppImagesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AppWidgetsGetAppImagesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("image_type")
    public AppWidgetsGetAppImagesQuery imageType(final GetAppImagesImageType value) {
        return ((AbstractQueryBuilder<AppWidgetsGetAppImagesQuery, R>)this).unsafeParam("image_type", (EnumParam)value);
    }
    
    @Override
    protected AppWidgetsGetAppImagesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
