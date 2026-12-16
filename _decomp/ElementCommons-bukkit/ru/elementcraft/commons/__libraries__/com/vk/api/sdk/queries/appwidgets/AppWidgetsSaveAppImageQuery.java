// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.SaveAppImageResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsSaveAppImageQuery extends AbstractQueryBuilder<AppWidgetsSaveAppImageQuery, SaveAppImageResponse>
{
    public AppWidgetsSaveAppImageQuery(final VkApiClient client, final ServiceActor actor, final String hash, final String image) {
        super(client, "appWidgets.saveAppImage", SaveAppImageResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.hash(hash);
        this.image(image);
    }
    
    public AppWidgetsSaveAppImageQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "appWidgets.saveAppImage", SaveAppImageResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("hash")
    public AppWidgetsSaveAppImageQuery hash(final String value) {
        return ((AbstractQueryBuilder<AppWidgetsSaveAppImageQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("image")
    public AppWidgetsSaveAppImageQuery image(final String value) {
        return ((AbstractQueryBuilder<AppWidgetsSaveAppImageQuery, R>)this).unsafeParam("image", value);
    }
    
    @Override
    protected AppWidgetsSaveAppImageQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("image", "hash", "access_token");
    }
}
