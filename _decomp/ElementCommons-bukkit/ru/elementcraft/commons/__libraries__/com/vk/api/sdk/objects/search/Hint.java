// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserMin;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Group;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.App;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Hint implements Validable
{
    @SerializedName("app")
    private App app;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("global")
    private BoolInt global;
    @SerializedName("group")
    private Group group;
    @SerializedName("link")
    private Link link;
    @SerializedName("profile")
    private UserMin profile;
    @SerializedName("section")
    private HintSection section;
    @SerializedName("type")
    @Required
    private HintType type;
    
    public App getApp() {
        return this.app;
    }
    
    public Hint setApp(final App app) {
        this.app = app;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Hint setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public boolean isGlobal() {
        return this.global == BoolInt.YES;
    }
    
    public BoolInt getGlobal() {
        return this.global;
    }
    
    public Group getGroup() {
        return this.group;
    }
    
    public Hint setGroup(final Group group) {
        this.group = group;
        return this;
    }
    
    public Link getLink() {
        return this.link;
    }
    
    public Hint setLink(final Link link) {
        this.link = link;
        return this;
    }
    
    public UserMin getProfile() {
        return this.profile;
    }
    
    public Hint setProfile(final UserMin profile) {
        this.profile = profile;
        return this;
    }
    
    public HintSection getSection() {
        return this.section;
    }
    
    public Hint setSection(final HintSection section) {
        this.section = section;
        return this;
    }
    
    public HintType getType() {
        return this.type;
    }
    
    public Hint setType(final HintType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.app, this.profile, this.link, this.description, this.global, this.section, this.type, this.group);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Hint hint = (Hint)o;
        return Objects.equals(this.app, hint.app) && Objects.equals(this.profile, hint.profile) && Objects.equals(this.link, hint.link) && Objects.equals(this.description, hint.description) && Objects.equals(this.global, hint.global) && Objects.equals(this.section, hint.section) && Objects.equals(this.type, hint.type) && Objects.equals(this.group, hint.group);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Hint{");
        sb.append("app=").append(this.app);
        sb.append(", profile=").append(this.profile);
        sb.append(", link=").append(this.link);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", global=").append(this.global);
        sb.append(", section=").append(this.section);
        sb.append(", type=").append(this.type);
        sb.append(", group=").append(this.group);
        sb.append('}');
        return sb.toString();
    }
}
