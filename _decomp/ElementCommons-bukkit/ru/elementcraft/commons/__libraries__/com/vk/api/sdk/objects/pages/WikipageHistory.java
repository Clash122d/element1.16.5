// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WikipageHistory implements Validable
{
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("editor_id")
    @Required
    private Integer editorId;
    @SerializedName("editor_name")
    @Required
    private String editorName;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("length")
    @Required
    private Integer length;
    
    public Integer getDate() {
        return this.date;
    }
    
    public WikipageHistory setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getEditorId() {
        return this.editorId;
    }
    
    public WikipageHistory setEditorId(final Integer editorId) {
        this.editorId = editorId;
        return this;
    }
    
    public String getEditorName() {
        return this.editorName;
    }
    
    public WikipageHistory setEditorName(final String editorName) {
        this.editorName = editorName;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public WikipageHistory setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public WikipageHistory setLength(final Integer length) {
        this.length = length;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.editorName, this.editorId, this.length, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WikipageHistory wikipageHistory = (WikipageHistory)o;
        return Objects.equals(this.date, wikipageHistory.date) && Objects.equals(this.editorName, wikipageHistory.editorName) && Objects.equals(this.length, wikipageHistory.length) && Objects.equals(this.editorId, wikipageHistory.editorId) && Objects.equals(this.id, wikipageHistory.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WikipageHistory{");
        sb.append("date=").append(this.date);
        sb.append(", editorName='").append(this.editorName).append("'");
        sb.append(", length=").append(this.length);
        sb.append(", editorId=").append(this.editorId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
