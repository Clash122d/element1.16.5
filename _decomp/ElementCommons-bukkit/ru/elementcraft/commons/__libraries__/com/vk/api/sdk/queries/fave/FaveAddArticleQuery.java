// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveAddArticleQuery extends AbstractQueryBuilder<FaveAddArticleQuery, OkResponse>
{
    public FaveAddArticleQuery(final VkApiClient client, final UserActor actor, final String url) {
        super(client, "fave.addArticle", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.url(url);
    }
    
    public FaveAddArticleQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.addArticle", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("url")
    public FaveAddArticleQuery url(final String value) {
        return ((AbstractQueryBuilder<FaveAddArticleQuery, R>)this).unsafeParam("url", value);
    }
    
    @Override
    protected FaveAddArticleQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("url", "access_token");
    }
}
