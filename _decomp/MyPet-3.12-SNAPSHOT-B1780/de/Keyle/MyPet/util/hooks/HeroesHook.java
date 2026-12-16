// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import com.herocraftonline.heroes.characters.party.HeroParty;
import com.herocraftonline.heroes.characters.Hero;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import com.herocraftonline.heroes.Heroes;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PartyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Heroes")
public class HeroesHook implements PlayerVersusPlayerHook, PartyHook
{
    protected Heroes heroes;
    
    @Override
    public boolean onEnable() {
        this.heroes = MyPetApi.getPluginHookManager().getPluginInstance(Heroes.class).get();
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final Hero heroAttacker = this.heroes.getCharacterManager().getHero(attacker);
            final Hero heroDefender = this.heroes.getCharacterManager().getHero(defender);
            final int attackerLevel = heroAttacker.getTieredLevel(false);
            final int defenderLevel = heroDefender.getTieredLevel(false);
            if (Math.abs(attackerLevel - defenderLevel) > Heroes.properties.pvpLevelRange) {
                return false;
            }
            if (defenderLevel < Heroes.properties.minPvpLevel || attackerLevel < Heroes.properties.minPvpLevel) {
                return false;
            }
            final HeroParty party = heroDefender.getParty();
            if (party != null && party.isNoPvp() && party.isPartyMember(heroAttacker)) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean isInParty(final Player player) {
        try {
            final Hero heroPlayer = this.heroes.getCharacterManager().getHero(player);
            return heroPlayer.getParty() != null;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public List<Player> getPartyMembers(final Player player) {
        try {
            final Hero heroPlayer = this.heroes.getCharacterManager().getHero(player);
            if (heroPlayer.getParty() != null) {
                final List<Player> members = new ArrayList<Player>();
                for (final Hero hero : heroPlayer.getParty().getMembers()) {
                    if (hero.getPlayer().isOnline()) {
                        members.add(hero.getPlayer());
                    }
                }
                return members;
            }
        }
        catch (final Exception ex) {}
        return null;
    }
}
