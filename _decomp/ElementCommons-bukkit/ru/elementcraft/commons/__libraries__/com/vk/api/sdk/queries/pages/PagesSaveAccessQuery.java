// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.SaveAccessEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.SaveAccessView;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesSaveAccessQuery extends AbstractQueryBuilder<PagesSaveAccessQuery, Integer>
{
    public PagesSaveAccessQuery(final VkApiClient client, final UserActor actor, final Integer pageId) {
        super(client, "pages.saveAccess", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.pageId(pageId);
    }
    
    public PagesSaveAccessQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.saveAccess", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("page_id")
    public PagesSaveAccessQuery pageId(final Integer value) {
        return ((AbstractQueryBuilder<PagesSaveAccessQuery, R>)this).unsafeParam("page_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PagesSaveAccessQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesSaveAccessQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public PagesSaveAccessQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PagesSaveAccessQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("view")
    public PagesSaveAccessQuery view(final SaveAccessView value) {
        return ((AbstractQueryBuilder<PagesSaveAccessQuery, R>)this).unsafeParam("view", (EnumParam)value);
    }
    
    @ApiParam("edit")
    public PagesSaveAccessQuery edit(final SaveAccessEdit value) {
        return ((AbstractQueryBuilder<PagesSaveAccessQuery, R>)this).unsafeParam("edit", (EnumParam)value);
    }
    
    @Override
    protected PagesSaveAccessQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token", "page_id");
    }
}
