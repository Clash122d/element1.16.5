// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.rating;

import lombok.Generated;
import java.util.Arrays;
import java.util.HashMap;
import ru.elementcraft.commons.java.JavaLegacyItemConfigurationBuilder;
import java.util.List;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.Map;
import ru.elementcraft.commons.java.LegacyItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class RatingMenuConfiguration
{
    private ComponentWrapper title;
    private ItemConfiguration info;
    private LegacyItemConfiguration first;
    private LegacyItemConfiguration second;
    private Map<Integer, LeagueMenuConfiguration> leagues;
    
    @Generated
    public RatingMenuConfiguration() {
        this.title = new ComponentWrapper((Component)Component.text("\u041b\u0438\u0433\u0430", (TextColor)NamedTextColor.GREEN));
        this.info = new JavaItemConfigurationBuilder().setDisplayName("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f").setLore((List)List.of("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f")).build();
        this.first = new JavaLegacyItemConfigurationBuilder().setDisplayName("\u041f\u0435\u0440\u0432\u044b\u0439 \u0441\u043b\u043e\u0442 \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u0438").setLore((List)List.of("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f")).build();
        this.second = new JavaLegacyItemConfigurationBuilder().setDisplayName("\u0412\u0442\u043e\u0440\u043e\u0439 \u0441\u043b\u043e\u0442 \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u0438").setLore((List)List.of("\u0418\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u044f")).build();
        this.leagues = new HashMap<Integer, LeagueMenuConfiguration>();
        for (int i = 1; i <= 8; ++i) {
            this.leagues.put(i, new LeagueMenuConfiguration(i * 10, 10 + i * 10, new JavaItemConfigurationBuilder().setDisplayName("\u0421\u043b\u043e\u0442 \u043b\u0438\u0433\u0438 \u043d\u043e\u043c\u0435\u0440 " + i).setLore((List)Arrays.asList("\u0412\u0430\u0448 \u0420\u0435\u0439\u0442\u0438\u043d\u0433 %rating%", "\u0418\u0433\u0440\u043e\u043a\u0438 \u043b\u0438\u0433\u0438 %league_players%", "\u041c\u043e\u0436\u043d\u043e \u0437\u0430\u0431\u0440\u0430\u0442\u044c")).build(), new JavaItemConfigurationBuilder().setDisplayName("\u0421\u043b\u043e\u0442 \u043b\u0438\u0433\u0438 \u043d\u043e\u043c\u0435\u0440 " + i).setLore((List)Arrays.asList("\u0412\u0430\u0448 \u0420\u0435\u0439\u0442\u0438\u043d\u0433 %rating%", "\u0418\u0433\u0440\u043e\u043a\u0438 \u043b\u0438\u0433\u0438 %league_players%", "\u0417\u0430\u043a\u0440\u044b\u0442\u043e")).build(), new JavaItemConfigurationBuilder().setDisplayName("\u0421\u043b\u043e\u0442 \u043b\u0438\u0433\u0438 \u043d\u043e\u043c\u0435\u0440 " + i).setLore((List)Arrays.asList("\u0412\u0430\u0448 \u0420\u0435\u0439\u0442\u0438\u043d\u0433 %rating%", "\u0418\u0433\u0440\u043e\u043a\u0438 \u043b\u0438\u0433\u0438 %league_players%", "\u0412\u0437\u044f\u0442\u043e")).build(), List.of("bc " + i + " \u043d\u0430\u0433\u0440\u0430\u0434\u0430 \u0434\u043b\u044f %player%")));
        }
    }
    
    @Generated
    public ComponentWrapper getTitle() {
        return this.title;
    }
    
    @Generated
    public ItemConfiguration getInfo() {
        return this.info;
    }
    
    @Generated
    public LegacyItemConfiguration getFirst() {
        return this.first;
    }
    
    @Generated
    public LegacyItemConfiguration getSecond() {
        return this.second;
    }
    
    @Generated
    public Map<Integer, LeagueMenuConfiguration> getLeagues() {
        return this.leagues;
    }
    
    @Generated
    public void setTitle(final ComponentWrapper title) {
        this.title = title;
    }
    
    @Generated
    public void setInfo(final ItemConfiguration info) {
        this.info = info;
    }
    
    @Generated
    public void setFirst(final LegacyItemConfiguration first) {
        this.first = first;
    }
    
    @Generated
    public void setSecond(final LegacyItemConfiguration second) {
        this.second = second;
    }
    
    @Generated
    public void setLeagues(final Map<Integer, LeagueMenuConfiguration> leagues) {
        this.leagues = leagues;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RatingMenuConfiguration)) {
            return false;
        }
        final RatingMenuConfiguration other = (RatingMenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        Label_0065: {
            if (this$title == null) {
                if (other$title == null) {
                    break Label_0065;
                }
            }
            else if (this$title.equals(other$title)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$info = this.getInfo();
        final Object other$info = other.getInfo();
        Label_0102: {
            if (this$info == null) {
                if (other$info == null) {
                    break Label_0102;
                }
            }
            else if (this$info.equals(other$info)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$first = this.getFirst();
        final Object other$first = other.getFirst();
        Label_0139: {
            if (this$first == null) {
                if (other$first == null) {
                    break Label_0139;
                }
            }
            else if (this$first.equals(other$first)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$second = this.getSecond();
        final Object other$second = other.getSecond();
        Label_0176: {
            if (this$second == null) {
                if (other$second == null) {
                    break Label_0176;
                }
            }
            else if (this$second.equals(other$second)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$leagues = this.getLeagues();
        final Object other$leagues = other.getLeagues();
        if (this$leagues == null) {
            if (other$leagues == null) {
                return true;
            }
        }
        else if (this$leagues.equals(other$leagues)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof RatingMenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $title = this.getTitle();
        result = result * 59 + (($title == null) ? 43 : $title.hashCode());
        final Object $info = this.getInfo();
        result = result * 59 + (($info == null) ? 43 : $info.hashCode());
        final Object $first = this.getFirst();
        result = result * 59 + (($first == null) ? 43 : $first.hashCode());
        final Object $second = this.getSecond();
        result = result * 59 + (($second == null) ? 43 : $second.hashCode());
        final Object $leagues = this.getLeagues();
        result = result * 59 + (($leagues == null) ? 43 : $leagues.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "RatingMenuConfiguration(title=" + String.valueOf(this.getTitle()) + ", info=" + String.valueOf(this.getInfo()) + ", first=" + String.valueOf(this.getFirst()) + ", second=" + String.valueOf(this.getSecond()) + ", leagues=" + String.valueOf(this.getLeagues());
    }
}
