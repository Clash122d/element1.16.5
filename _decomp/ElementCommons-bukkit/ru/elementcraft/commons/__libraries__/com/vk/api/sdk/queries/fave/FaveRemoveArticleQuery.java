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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveRemoveArticleQuery extends AbstractQueryBuilder<FaveRemoveArticleQuery, BoolResponse>
{
    public FaveRemoveArticleQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer articleId) {
        super(client, "fave.removeArticle", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.articleId(articleId);
    }
    
    public FaveRemoveArticleQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.removeArticle", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public FaveRemoveArticleQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<FaveRemoveArticleQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("article_id")
    public FaveRemoveArticleQuery articleId(final Integer value) {
        return ((AbstractQueryBuilder<FaveRemoveArticleQuery, R>)this).unsafeParam("article_id", (int)value);
    }
    
    @Override
    protected FaveRemoveArticleQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "article_id", "access_token");
    }
}
