// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.GetGroupImagesImageType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.GetGroupImagesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsGetGroupImagesQuery extends AbstractQueryBuilder<AppWidgetsGetGroupImagesQuery, GetGroupImagesResponse>
{
    public AppWidgetsGetGroupImagesQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.getGroupImages", GetGroupImagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public AppWidgetsGetGroupImagesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AppWidgetsGetGroupImagesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public AppWidgetsGetGroupImagesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<AppWidgetsGetGroupImagesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("image_type")
    public AppWidgetsGetGroupImagesQuery imageType(final GetGroupImagesImageType value) {
        return ((AbstractQueryBuilder<AppWidgetsGetGroupImagesQuery, R>)this).unsafeParam("image_type", (EnumParam)value);
    }
    
    @Override
    protected AppWidgetsGetGroupImagesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
