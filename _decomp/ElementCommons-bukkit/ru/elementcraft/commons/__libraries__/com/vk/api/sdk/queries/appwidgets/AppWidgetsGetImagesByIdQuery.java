// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses.GetImagesByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsGetImagesByIdQuery extends AbstractQueryBuilder<AppWidgetsGetImagesByIdQuery, List<GetImagesByIdResponse>>
{
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final GroupActor actor, final String... images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final GroupActor actor, final List<String> images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final ServiceActor actor, final String... images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final ServiceActor actor, final List<String> images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final UserActor actor, final String... images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final UserActor actor, final List<String> images) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.images(images);
    }
    
    public AppWidgetsGetImagesByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "appWidgets.getImagesById", Utils.buildParametrizedType(List.class, GetImagesByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("images")
    public AppWidgetsGetImagesByIdQuery images(final String... value) {
        return ((AbstractQueryBuilder<AppWidgetsGetImagesByIdQuery, R>)this).unsafeParam("images", value);
    }
    
    @ApiParam("images")
    public AppWidgetsGetImagesByIdQuery images(final List<String> value) {
        return ((AbstractQueryBuilder<AppWidgetsGetImagesByIdQuery, R>)this).unsafeParam("images", value);
    }
    
    @Override
    protected AppWidgetsGetImagesByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("images", "access_token");
    }
}
