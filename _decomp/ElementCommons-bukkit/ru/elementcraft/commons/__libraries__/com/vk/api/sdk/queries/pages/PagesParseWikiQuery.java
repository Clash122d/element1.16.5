// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesParseWikiQuery extends AbstractQueryBuilder<PagesParseWikiQuery, String>
{
    public PagesParseWikiQuery(final VkApiClient client, final UserActor actor, final String text) {
        super(client, "pages.parseWiki", String.class);
        this.accessToken(actor.getAccessToken());
        this.text(text);
    }
    
    public PagesParseWikiQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.parseWiki", String.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("text")
    public PagesParseWikiQuery text(final String value) {
        return ((AbstractQueryBuilder<PagesParseWikiQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("group_id")
    public PagesParseWikiQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesParseWikiQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected PagesParseWikiQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("text", "access_token");
    }
}
