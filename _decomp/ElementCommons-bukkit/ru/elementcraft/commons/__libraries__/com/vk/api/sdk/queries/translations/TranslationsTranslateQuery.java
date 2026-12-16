// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.translations;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.translations.responses.TranslateResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class TranslationsTranslateQuery extends AbstractQueryBuilder<TranslationsTranslateQuery, TranslateResponse>
{
    public TranslationsTranslateQuery(final VkApiClient client, final ServiceActor actor, final String translationLanguage, final String... texts) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.translationLanguage(translationLanguage);
        this.texts(texts);
    }
    
    public TranslationsTranslateQuery(final VkApiClient client, final ServiceActor actor, final String translationLanguage, final List<String> texts) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.translationLanguage(translationLanguage);
        this.texts(texts);
    }
    
    public TranslationsTranslateQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public TranslationsTranslateQuery(final VkApiClient client, final UserActor actor, final String translationLanguage, final String... texts) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.translationLanguage(translationLanguage);
        this.texts(texts);
    }
    
    public TranslationsTranslateQuery(final VkApiClient client, final UserActor actor, final String translationLanguage, final List<String> texts) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.translationLanguage(translationLanguage);
        this.texts(texts);
    }
    
    public TranslationsTranslateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "translations.translate", TranslateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("translation_language")
    public TranslationsTranslateQuery translationLanguage(final String value) {
        return ((AbstractQueryBuilder<TranslationsTranslateQuery, R>)this).unsafeParam("translation_language", value);
    }
    
    @ApiParam("texts")
    public TranslationsTranslateQuery texts(final String... value) {
        return ((AbstractQueryBuilder<TranslationsTranslateQuery, R>)this).unsafeParam("texts", value);
    }
    
    @ApiParam("texts")
    public TranslationsTranslateQuery texts(final List<String> value) {
        return ((AbstractQueryBuilder<TranslationsTranslateQuery, R>)this).unsafeParam("texts", value);
    }
    
    @Override
    protected TranslationsTranslateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("texts", "translation_language", "access_token");
    }
}
