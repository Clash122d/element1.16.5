// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook;

import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import me.realized.duels.hook.hooks.custom.ProtocolLibHook;
import me.realized.duels.hook.hooks.worldguard.WorldGuardHook;
import me.realized.duels.hook.hooks.VaultHook;
import me.realized.duels.hook.hooks.SimpleClansHook;
import me.realized.duels.hook.hooks.PvPManagerHook;
import me.realized.duels.hook.hooks.PlaceholderHook;
import me.realized.duels.hook.hooks.MyPetHook;
import me.realized.duels.hook.hooks.McMMOHook;
import me.realized.duels.hook.hooks.LeaderHeadsHook;
import me.realized.duels.hook.hooks.FactionsHook;
import me.realized.duels.hook.hooks.EssentialsHook;
import me.realized.duels.hook.hooks.CombatTagPlusHook;
import me.realized.duels.util.hook.PluginHook;
import me.realized.duels.hook.hooks.BountyHuntersHook;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.AbstractHookManager;

public class HookManager extends AbstractHookManager<DuelsPlugin>
{
    public HookManager(final DuelsPlugin plugin) {
        super(plugin);
        this.register("BountyHunters", BountyHuntersHook.class);
        this.register("CombatTagPlus", CombatTagPlusHook.class);
        this.register("Essentials", EssentialsHook.class);
        this.register("Factions", FactionsHook.class);
        this.register("LeaderHeads", LeaderHeadsHook.class);
        this.register("mcMMO", McMMOHook.class);
        this.register("MyPet", MyPetHook.class);
        this.register("PlaceholderAPI", PlaceholderHook.class);
        this.register("PvPManager", PvPManagerHook.class);
        this.register("SimpleClans", SimpleClansHook.class);
        this.register("Vault", VaultHook.class);
        this.register("WorldGuard", WorldGuardHook.class);
        this.register("ProtocolLib", ProtocolLibHook.class);
        this.register("ProjectKorra", ProjectKorraHook.class);
    }
}
