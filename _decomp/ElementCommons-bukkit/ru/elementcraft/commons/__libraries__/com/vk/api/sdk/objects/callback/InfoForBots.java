// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.TemplateActionTypeNames;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class InfoForBots implements Validable, CallbackEvent
{
    @SerializedName("button_actions")
    private List<TemplateActionTypeNames> buttonActions;
    @SerializedName("carousel")
    private Boolean carousel;
    @SerializedName("inline_keyboard")
    private Boolean inlineKeyboard;
    @SerializedName("keyboard")
    private Boolean keyboard;
    @SerializedName("lang_id")
    private Integer langId;
    
    public List<TemplateActionTypeNames> getButtonActions() {
        return this.buttonActions;
    }
    
    public InfoForBots setButtonActions(final List<TemplateActionTypeNames> buttonActions) {
        this.buttonActions = buttonActions;
        return this;
    }
    
    public Boolean getCarousel() {
        return this.carousel;
    }
    
    public InfoForBots setCarousel(final Boolean carousel) {
        this.carousel = carousel;
        return this;
    }
    
    public Boolean getInlineKeyboard() {
        return this.inlineKeyboard;
    }
    
    public InfoForBots setInlineKeyboard(final Boolean inlineKeyboard) {
        this.inlineKeyboard = inlineKeyboard;
        return this;
    }
    
    public Boolean getKeyboard() {
        return this.keyboard;
    }
    
    public InfoForBots setKeyboard(final Boolean keyboard) {
        this.keyboard = keyboard;
        return this;
    }
    
    public Integer getLangId() {
        return this.langId;
    }
    
    public InfoForBots setLangId(final Integer langId) {
        this.langId = langId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.keyboard, this.inlineKeyboard, this.buttonActions, this.langId, this.carousel);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final InfoForBots infoForBots = (InfoForBots)o;
        return Objects.equals(this.keyboard, infoForBots.keyboard) && Objects.equals(this.inlineKeyboard, infoForBots.inlineKeyboard) && Objects.equals(this.buttonActions, infoForBots.buttonActions) && Objects.equals(this.langId, infoForBots.langId) && Objects.equals(this.carousel, infoForBots.carousel);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("InfoForBots{");
        sb.append("keyboard=").append(this.keyboard);
        sb.append(", inlineKeyboard=").append(this.inlineKeyboard);
        sb.append(", buttonActions=").append(this.buttonActions);
        sb.append(", langId=").append(this.langId);
        sb.append(", carousel=").append(this.carousel);
        sb.append('}');
        return sb.toString();
    }
}
