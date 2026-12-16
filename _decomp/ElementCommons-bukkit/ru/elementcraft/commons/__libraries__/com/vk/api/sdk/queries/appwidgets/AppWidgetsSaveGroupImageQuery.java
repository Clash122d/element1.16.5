// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.SaveGroupImageResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsSaveGroupImageQuery extends AbstractQueryBuilder<AppWidgetsSaveGroupImageQuery, SaveGroupImageResponse>
{
    public AppWidgetsSaveGroupImageQuery(final VkApiClient client, final GroupActor actor, final String hash, final String image) {
        super(client, "appWidgets.saveGroupImage", SaveGroupImageResponse.class);
        this.accessToken(actor.getAccessToken());
        this.hash(hash);
        this.image(image);
    }
    
    public AppWidgetsSaveGroupImageQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.saveGroupImage", SaveGroupImageResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("hash")
    public AppWidgetsSaveGroupImageQuery hash(final String value) {
        return ((AbstractQueryBuilder<AppWidgetsSaveGroupImageQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("image")
    public AppWidgetsSaveGroupImageQuery image(final String value) {
        return ((AbstractQueryBuilder<AppWidgetsSaveGroupImageQuery, R>)this).unsafeParam("image", value);
    }
    
    @Override
    protected AppWidgetsSaveGroupImageQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("image", "hash", "access_token");
    }
}
