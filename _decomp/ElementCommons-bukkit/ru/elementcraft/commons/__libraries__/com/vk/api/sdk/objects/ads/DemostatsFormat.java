// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DemostatsFormat implements Validable
{
    @SerializedName("age")
    private List<StatsAge> age;
    @SerializedName("cities")
    private List<StatsCities> cities;
    @SerializedName("day")
    private String day;
    @SerializedName("day_from")
    private String dayFrom;
    @SerializedName("day_to")
    private String dayTo;
    @SerializedName("month")
    private String month;
    @SerializedName("overall")
    private Integer overall;
    @SerializedName("sex")
    private List<StatsSex> sex;
    @SerializedName("sex_age")
    private List<StatsSexAge> sexAge;
    
    public List<StatsAge> getAge() {
        return this.age;
    }
    
    public DemostatsFormat setAge(final List<StatsAge> age) {
        this.age = age;
        return this;
    }
    
    public List<StatsCities> getCities() {
        return this.cities;
    }
    
    public DemostatsFormat setCities(final List<StatsCities> cities) {
        this.cities = cities;
        return this;
    }
    
    public String getDay() {
        return this.day;
    }
    
    public DemostatsFormat setDay(final String day) {
        this.day = day;
        return this;
    }
    
    public String getDayFrom() {
        return this.dayFrom;
    }
    
    public DemostatsFormat setDayFrom(final String dayFrom) {
        this.dayFrom = dayFrom;
        return this;
    }
    
    public String getDayTo() {
        return this.dayTo;
    }
    
    public DemostatsFormat setDayTo(final String dayTo) {
        this.dayTo = dayTo;
        return this;
    }
    
    public String getMonth() {
        return this.month;
    }
    
    public DemostatsFormat setMonth(final String month) {
        this.month = month;
        return this;
    }
    
    public Integer getOverall() {
        return this.overall;
    }
    
    public DemostatsFormat setOverall(final Integer overall) {
        this.overall = overall;
        return this;
    }
    
    public List<StatsSex> getSex() {
        return this.sex;
    }
    
    public DemostatsFormat setSex(final List<StatsSex> sex) {
        this.sex = sex;
        return this;
    }
    
    public List<StatsSexAge> getSexAge() {
        return this.sexAge;
    }
    
    public DemostatsFormat setSexAge(final List<StatsSexAge> sexAge) {
        this.sexAge = sexAge;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cities, this.month, this.sex, this.dayTo, this.overall, this.dayFrom, this.sexAge, this.day, this.age);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DemostatsFormat demostatsFormat = (DemostatsFormat)o;
        return Objects.equals(this.cities, demostatsFormat.cities) && Objects.equals(this.month, demostatsFormat.month) && Objects.equals(this.sex, demostatsFormat.sex) && Objects.equals(this.overall, demostatsFormat.overall) && Objects.equals(this.dayFrom, demostatsFormat.dayFrom) && Objects.equals(this.sexAge, demostatsFormat.sexAge) && Objects.equals(this.day, demostatsFormat.day) && Objects.equals(this.dayTo, demostatsFormat.dayTo) && Objects.equals(this.age, demostatsFormat.age);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DemostatsFormat{");
        sb.append("cities=").append(this.cities);
        sb.append(", month='").append(this.month).append("'");
        sb.append(", sex=").append(this.sex);
        sb.append(", overall=").append(this.overall);
        sb.append(", dayFrom='").append(this.dayFrom).append("'");
        sb.append(", sexAge=").append(this.sexAge);
        sb.append(", day='").append(this.day).append("'");
        sb.append(", dayTo='").append(this.dayTo).append("'");
        sb.append(", age=").append(this.age);
        sb.append('}');
        return sb.toString();
    }
}
