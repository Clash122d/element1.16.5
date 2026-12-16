// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.translations.TranslationsTranslateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Translations extends AbstractAction
{
    public Translations(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final UserActor actor, final String translationLanguage, final String... texts) {
        return new TranslationsTranslateQuery(this.getClient(), actor, translationLanguage, texts);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final UserActor actor, final String translationLanguage, final List<String> texts) {
        return new TranslationsTranslateQuery(this.getClient(), actor, translationLanguage, texts);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final UserActor actor) {
        return new TranslationsTranslateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final ServiceActor actor, final String translationLanguage, final String... texts) {
        return new TranslationsTranslateQuery(this.getClient(), actor, translationLanguage, texts);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final ServiceActor actor, final String translationLanguage, final List<String> texts) {
        return new TranslationsTranslateQuery(this.getClient(), actor, translationLanguage, texts);
    }
    
    @ApiMethod("translations.translate")
    public TranslationsTranslateQuery translate(final ServiceActor actor) {
        return new TranslationsTranslateQuery(this.getClient(), actor);
    }
}
