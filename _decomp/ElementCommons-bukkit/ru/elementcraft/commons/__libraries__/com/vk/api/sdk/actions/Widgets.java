// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.widgets.WidgetsGetPagesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.widgets.WidgetsGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Widgets extends AbstractAction
{
    public Widgets(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("widgets.getComments")
    public WidgetsGetCommentsQuery getComments(final UserActor actor) {
        return new WidgetsGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("widgets.getComments")
    public WidgetsGetCommentsQuery getComments(final ServiceActor actor) {
        return new WidgetsGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("widgets.getPages")
    public WidgetsGetPagesQuery getPages(final UserActor actor) {
        return new WidgetsGetPagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("widgets.getPages")
    public WidgetsGetPagesQuery getPages(final ServiceActor actor) {
        return new WidgetsGetPagesQuery(this.getClient(), actor);
    }
}
