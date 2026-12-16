// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.translations.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TranslateResponse implements Validable
{
    @SerializedName("source_lang")
    private String sourceLang;
    @SerializedName("texts")
    private List<String> texts;
    
    public String getSourceLang() {
        return this.sourceLang;
    }
    
    public TranslateResponse setSourceLang(final String sourceLang) {
        this.sourceLang = sourceLang;
        return this;
    }
    
    public List<String> getTexts() {
        return this.texts;
    }
    
    public TranslateResponse setTexts(final List<String> texts) {
        this.texts = texts;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.texts, this.sourceLang);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TranslateResponse translateResponse = (TranslateResponse)o;
        return Objects.equals(this.sourceLang, translateResponse.sourceLang) && Objects.equals(this.texts, translateResponse.texts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TranslateResponse{");
        sb.append("sourceLang='").append(this.sourceLang).append("'");
        sb.append(", texts='").append(this.texts).append("'");
        sb.append('}');
        return sb.toString();
    }
}
