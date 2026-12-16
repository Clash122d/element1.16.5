// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments;

import ru.cwcode.tkach.customenchantments.enchantments.LaggyEnderEyeEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.PhantomExecutionerEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.SpeedCasterEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.SelfHealerEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.FreezerEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ExperienceEaterEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.SafeGatherEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ProtectionChanceEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.MagicProtectionEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.MagicPowerEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.FastCastingEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ExperienceBonusEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.DropFilterEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.CriticalDamageEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ArmorCrashingEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.AntiThornsEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ExtraDamageInWaterEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.RestoreArmorEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ExtraUnbreakingEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.CorrosionEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.AutoPlantingEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.LavaTravellerEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ToolSaveEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.ParalysisEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.BoosterEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.AutoSmeltEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.MagnetizeEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import ru.cwcode.tkach.customenchantments.enchantments.DrillEnchantment;
import ru.cwcode.tkach.customenchantments.command.executor.SetFilterExecutor;
import ru.cwcode.commands.paperplatform.argument.OnlinePlayers;
import ru.cwcode.tkach.customenchantments.command.executor.GiveEnchantedBookExecutor;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.tkach.customenchantments.command.argument.CustomEnchantmentArg;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.tkach.customenchantments.command.executor.AddEnchantmentExecutor;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.paper.modern.MiniLocaleNew;
import ru.cwcode.tkach.customenchantments.registry.CustomEnchantmentRegistry;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public final class CustomEnchantments extends PaperPlatform
{
    private static CustomEnchantmentRegistry registry;
    
    public void onLoad() {
        MiniLocale.setInstance((MiniLocale)new MiniLocaleNew());
        super.onLoad();
    }
    
    public void onEnable() {
        this.diApplication.register((Object)RefreshMenu.getManager((JavaPlugin)this));
        super.onEnable();
        new Command("CustomEnchantments").subCommands(new Command[] { this.paperReload() }).arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new AddEnchantmentExecutor(), new ExactStringArg("addEnchantment"), new Argument[] { new CustomEnchantmentArg(), (Argument)new IntegerArg("level") }), new ArgumentSet((AbstractExecutor)new GiveEnchantedBookExecutor(), new ExactStringArg("giveBook"), new Argument[] { (Argument)new OnlinePlayers(), new CustomEnchantmentArg(), (Argument)new IntegerArg("level") }) }).register();
        new Command("setfilter", "$").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SetFilterExecutor(), "$", new Argument[0]) }).register();
        CustomEnchantments.registry.register(new DrillEnchantment());
        CustomEnchantments.registry.register(new MagnetizeEnchantment());
        CustomEnchantments.registry.register(new AutoSmeltEnchantment());
        CustomEnchantments.registry.register(new BoosterEnchantment());
        CustomEnchantments.registry.register(new ParalysisEnchantment());
        CustomEnchantments.registry.register(new ToolSaveEnchantment());
        CustomEnchantments.registry.register(new LavaTravellerEnchantment());
        CustomEnchantments.registry.register(new AutoPlantingEnchantment());
        CustomEnchantments.registry.register(new CorrosionEnchantment());
        CustomEnchantments.registry.register(new ExtraUnbreakingEnchantment());
        CustomEnchantments.registry.register(new RestoreArmorEnchantment());
        CustomEnchantments.registry.register(new ExtraDamageInWaterEnchantment());
        CustomEnchantments.registry.register(new AntiThornsEnchantment());
        CustomEnchantments.registry.register(new ArmorCrashingEnchantment());
        CustomEnchantments.registry.register(new CriticalDamageEnchantment());
        CustomEnchantments.registry.register(new DropFilterEnchantment());
        CustomEnchantments.registry.register(new ExperienceBonusEnchantment());
        CustomEnchantments.registry.register(new FastCastingEnchantment());
        CustomEnchantments.registry.register(new MagicPowerEnchantment());
        CustomEnchantments.registry.register(new MagicProtectionEnchantment());
        CustomEnchantments.registry.register(new ProtectionChanceEnchantment());
        CustomEnchantments.registry.register(new SafeGatherEnchantment());
        CustomEnchantments.registry.register(new ExperienceEaterEnchantment());
        CustomEnchantments.registry.register(new FreezerEnchantment());
        CustomEnchantments.registry.register(new SelfHealerEnchantment());
        CustomEnchantments.registry.register(new SpeedCasterEnchantment());
        CustomEnchantments.registry.register(new PhantomExecutionerEnchantment());
        CustomEnchantments.registry.register(new LaggyEnderEyeEnchantment());
    }
}
