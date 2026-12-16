// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargetGroupTargetPixelRule implements Validable
{
    @SerializedName("event_full_match")
    private String eventFullMatch;
    @SerializedName("event_regex_match")
    private String eventRegexMatch;
    @SerializedName("event_substrings_match")
    private List<String> eventSubstringsMatch;
    @SerializedName("url_full_match")
    private String urlFullMatch;
    @SerializedName("url_regex_match")
    private String urlRegexMatch;
    @SerializedName("url_substrings_match")
    private List<String> urlSubstringsMatch;
    
    public String getEventFullMatch() {
        return this.eventFullMatch;
    }
    
    public TargetGroupTargetPixelRule setEventFullMatch(final String eventFullMatch) {
        this.eventFullMatch = eventFullMatch;
        return this;
    }
    
    public String getEventRegexMatch() {
        return this.eventRegexMatch;
    }
    
    public TargetGroupTargetPixelRule setEventRegexMatch(final String eventRegexMatch) {
        this.eventRegexMatch = eventRegexMatch;
        return this;
    }
    
    public List<String> getEventSubstringsMatch() {
        return this.eventSubstringsMatch;
    }
    
    public TargetGroupTargetPixelRule setEventSubstringsMatch(final List<String> eventSubstringsMatch) {
        this.eventSubstringsMatch = eventSubstringsMatch;
        return this;
    }
    
    public String getUrlFullMatch() {
        return this.urlFullMatch;
    }
    
    public TargetGroupTargetPixelRule setUrlFullMatch(final String urlFullMatch) {
        this.urlFullMatch = urlFullMatch;
        return this;
    }
    
    public String getUrlRegexMatch() {
        return this.urlRegexMatch;
    }
    
    public TargetGroupTargetPixelRule setUrlRegexMatch(final String urlRegexMatch) {
        this.urlRegexMatch = urlRegexMatch;
        return this;
    }
    
    public List<String> getUrlSubstringsMatch() {
        return this.urlSubstringsMatch;
    }
    
    public TargetGroupTargetPixelRule setUrlSubstringsMatch(final List<String> urlSubstringsMatch) {
        this.urlSubstringsMatch = urlSubstringsMatch;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.eventRegexMatch, this.urlRegexMatch, this.eventFullMatch, this.eventSubstringsMatch, this.urlSubstringsMatch, this.urlFullMatch);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargetGroupTargetPixelRule targetGroupTargetPixelRule = (TargetGroupTargetPixelRule)o;
        return Objects.equals(this.urlSubstringsMatch, targetGroupTargetPixelRule.urlSubstringsMatch) && Objects.equals(this.eventFullMatch, targetGroupTargetPixelRule.eventFullMatch) && Objects.equals(this.eventRegexMatch, targetGroupTargetPixelRule.eventRegexMatch) && Objects.equals(this.urlRegexMatch, targetGroupTargetPixelRule.urlRegexMatch) && Objects.equals(this.eventSubstringsMatch, targetGroupTargetPixelRule.eventSubstringsMatch) && Objects.equals(this.urlFullMatch, targetGroupTargetPixelRule.urlFullMatch);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargetGroupTargetPixelRule{");
        sb.append("urlSubstringsMatch='").append(this.urlSubstringsMatch).append("'");
        sb.append(", eventFullMatch='").append(this.eventFullMatch).append("'");
        sb.append(", eventRegexMatch='").append(this.eventRegexMatch).append("'");
        sb.append(", urlRegexMatch='").append(this.urlRegexMatch).append("'");
        sb.append(", eventSubstringsMatch='").append(this.eventSubstringsMatch).append("'");
        sb.append(", urlFullMatch='").append(this.urlFullMatch).append("'");
        sb.append('}');
        return sb.toString();
    }
}
