// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.LanguageFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Personal implements Validable
{
    @SerializedName("alcohol")
    private Integer alcohol;
    @SerializedName("inspired_by")
    private String inspiredBy;
    @SerializedName("langs")
    private List<String> langs;
    @SerializedName("langs_full")
    private List<LanguageFull> langsFull;
    @SerializedName("life_main")
    private Integer lifeMain;
    @SerializedName("people_main")
    private Integer peopleMain;
    @SerializedName("political")
    private Integer political;
    @SerializedName("religion")
    private String religion;
    @SerializedName("religion_id")
    private Integer religionId;
    @SerializedName("smoking")
    private Integer smoking;
    
    public Integer getAlcohol() {
        return this.alcohol;
    }
    
    public Personal setAlcohol(final Integer alcohol) {
        this.alcohol = alcohol;
        return this;
    }
    
    public String getInspiredBy() {
        return this.inspiredBy;
    }
    
    public Personal setInspiredBy(final String inspiredBy) {
        this.inspiredBy = inspiredBy;
        return this;
    }
    
    public List<String> getLangs() {
        return this.langs;
    }
    
    public Personal setLangs(final List<String> langs) {
        this.langs = langs;
        return this;
    }
    
    public List<LanguageFull> getLangsFull() {
        return this.langsFull;
    }
    
    public Personal setLangsFull(final List<LanguageFull> langsFull) {
        this.langsFull = langsFull;
        return this;
    }
    
    public Integer getLifeMain() {
        return this.lifeMain;
    }
    
    public Personal setLifeMain(final Integer lifeMain) {
        this.lifeMain = lifeMain;
        return this;
    }
    
    public Integer getPeopleMain() {
        return this.peopleMain;
    }
    
    public Personal setPeopleMain(final Integer peopleMain) {
        this.peopleMain = peopleMain;
        return this;
    }
    
    public Integer getPolitical() {
        return this.political;
    }
    
    public Personal setPolitical(final Integer political) {
        this.political = political;
        return this;
    }
    
    public String getReligion() {
        return this.religion;
    }
    
    public Personal setReligion(final String religion) {
        this.religion = religion;
        return this;
    }
    
    public Integer getReligionId() {
        return this.religionId;
    }
    
    public Personal setReligionId(final Integer religionId) {
        this.religionId = religionId;
        return this;
    }
    
    public Integer getSmoking() {
        return this.smoking;
    }
    
    public Personal setSmoking(final Integer smoking) {
        this.smoking = smoking;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.alcohol, this.langsFull, this.peopleMain, this.smoking, this.political, this.lifeMain, this.langs, this.inspiredBy, this.religionId, this.religion);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Personal personal = (Personal)o;
        return Objects.equals(this.alcohol, personal.alcohol) && Objects.equals(this.religionId, personal.religionId) && Objects.equals(this.lifeMain, personal.lifeMain) && Objects.equals(this.peopleMain, personal.peopleMain) && Objects.equals(this.smoking, personal.smoking) && Objects.equals(this.political, personal.political) && Objects.equals(this.langs, personal.langs) && Objects.equals(this.langsFull, personal.langsFull) && Objects.equals(this.inspiredBy, personal.inspiredBy) && Objects.equals(this.religion, personal.religion);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Personal{");
        sb.append("alcohol=").append(this.alcohol);
        sb.append(", religionId=").append(this.religionId);
        sb.append(", lifeMain=").append(this.lifeMain);
        sb.append(", peopleMain=").append(this.peopleMain);
        sb.append(", smoking=").append(this.smoking);
        sb.append(", political=").append(this.political);
        sb.append(", langs='").append(this.langs).append("'");
        sb.append(", langsFull=").append(this.langsFull);
        sb.append(", inspiredBy='").append(this.inspiredBy).append("'");
        sb.append(", religion='").append(this.religion).append("'");
        sb.append('}');
        return sb.toString();
    }
}
