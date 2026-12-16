// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import de.Keyle.MyPet.api.commands.CommandOptionCreator;
import java.util.HashMap;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import org.apache.commons.lang.ArrayUtils;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import java.util.Optional;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.event.MyPetSaveEvent;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.event.MyPetCreateEvent;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import java.util.Arrays;
import de.Keyle.MyPet.entity.InactiveMyPet;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import java.util.Map;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionCreate implements CommandOptionTabCompleter
{
    private static List<String> petTypeList;
    private static Map<String, List<String>> petTypeOptionMap;
    private static List<String> commonTypeOptionList;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin create " + ChatColor.RED + "<a player name>");
            return false;
        }
        int forceOffset = 0;
        if (args[0].equalsIgnoreCase("-f")) {
            forceOffset = 1;
        }
        if (args.length < 2 + forceOffset) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin create " + ((forceOffset > 0) ? " -f " : "") + args[0] + " " + ChatColor.RED + "<a pet-type>");
            return false;
        }
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        try {
            final MyPetType myPetType = MyPetType.byName(args[1 + forceOffset]);
            if (myPetType.checkMinecraftVersion() && MyPetApi.getMyPetInfo().isLeashableEntityType(EntityType.valueOf(myPetType.getBukkitName()))) {
                final Player owner = Bukkit.getPlayer(args[forceOffset]);
                if (owner == null || !owner.isOnline()) {
                    sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
                    return true;
                }
                if (WorldGroup.getGroupByWorld(owner.getWorld()).isDisabled()) {
                    sender.sendMessage("Pets are not allowed in " + ChatColor.GOLD + owner.getWorld().getName());
                    return true;
                }
                MyPetPlayer newOwner;
                if (MyPetApi.getPlayerManager().isMyPetPlayer(owner)) {
                    newOwner = MyPetApi.getPlayerManager().getMyPetPlayer(owner);
                    if (newOwner.hasMyPet() && forceOffset == 1) {
                        MyPetApi.getMyPetManager().deactivateMyPet(newOwner, true);
                    }
                }
                else {
                    newOwner = MyPetApi.getPlayerManager().registerMyPetPlayer(owner);
                }
                final InactiveMyPet inactiveMyPet = new InactiveMyPet(newOwner);
                inactiveMyPet.setPetType(myPetType);
                inactiveMyPet.setPetName(Translation.getString("Name." + inactiveMyPet.getPetType().name(), inactiveMyPet.getOwner()));
                final TagCompound compound = inactiveMyPet.getInfo();
                createInfo(myPetType, Arrays.copyOfRange(args, 2 + forceOffset, args.length), compound);
                updateData(inactiveMyPet, Arrays.copyOfRange(args, 2 + forceOffset, args.length));
                final WorldGroup wg = WorldGroup.getGroupByWorld(owner.getWorld().getName());
                inactiveMyPet.setWorldGroup(wg.getName());
                final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
                for (final RepositoryMyPetConverterService converter : converters) {
                    converter.convert(inactiveMyPet);
                }
                final MyPetCreateEvent createEvent = new MyPetCreateEvent(inactiveMyPet, MyPetCreateEvent.Source.AdminCommand);
                Bukkit.getServer().getPluginManager().callEvent((Event)createEvent);
                final MyPetSaveEvent saveEvent = new MyPetSaveEvent(inactiveMyPet);
                Bukkit.getServer().getPluginManager().callEvent((Event)saveEvent);
                MyPetApi.getRepository().addMyPet(inactiveMyPet, new RepositoryCallback<Boolean>() {
                    @Override
                    public void callback(final Boolean added) {
                        if (added) {
                            if (!newOwner.hasMyPet()) {
                                inactiveMyPet.getOwner().setMyPetForWorldGroup(wg, inactiveMyPet.getUUID());
                                MyPetApi.getRepository().updateMyPetPlayer(inactiveMyPet.getOwner(), null);
                                final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(inactiveMyPet);
                                if (myPet.isPresent()) {
                                    myPet.get().createEntity();
                                    sender.sendMessage(Translation.getString("Message.Command.Success", sender));
                                }
                                else {
                                    sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] Can't create MyPet for " + newOwner.getName() + ". Is this player online?");
                                }
                            }
                            else {
                                sender.sendMessage(Translation.getString("Message.Command.Success", sender));
                            }
                        }
                    }
                });
            }
        }
        catch (final MyPetTypeNotFoundException e) {
            sender.sendMessage(Translation.getString("Message.Command.PetType.Unknown", lang));
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        int forceOffset = 0;
        if (strings.length >= 2 && strings[1].equalsIgnoreCase("-f")) {
            forceOffset = 1;
        }
        if (strings.length == 2 + forceOffset) {
            return null;
        }
        if (strings.length == 3 + forceOffset) {
            return this.filterTabCompletionResults(CommandOptionCreate.petTypeList, strings[2 + forceOffset]);
        }
        if (strings.length < 4 + forceOffset) {
            return Collections.emptyList();
        }
        if (CommandOptionCreate.petTypeOptionMap.containsKey(strings[2 + forceOffset].toLowerCase())) {
            final List<String> options = CommandOptionCreate.petTypeOptionMap.get(strings[2 + forceOffset].toLowerCase());
            if (!options.contains(CommandOptionCreate.commonTypeOptionList.get(0))) {
                options.addAll(CommandOptionCreate.commonTypeOptionList);
            }
            return this.filterTabCompletionResults(options, strings[strings.length - 1]);
        }
        return this.filterTabCompletionResults(CommandOptionCreate.commonTypeOptionList, strings[3 + forceOffset]);
    }
    
    public static void updateData(final InactiveMyPet inactiveMyPet, final String[] args) {
        for (final String arg : args) {
            if (arg.startsWith("skilltree:")) {
                final String skilltreeName = arg.replace("skilltree:", "");
                final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skilltreeName);
                if (skilltree != null) {
                    inactiveMyPet.setSkilltree(skilltree, MyPetSelectSkilltreeEvent.Source.AdminCreation);
                }
            }
            else if (arg.startsWith("name:")) {
                String name = arg.replace("name:", "");
                final int index = ArrayUtils.indexOf((Object[])args, (Object)arg);
                if (args.length > index + 1) {
                    name = name + " " + String.join(" ", (CharSequence[])Arrays.copyOfRange(args, index + 1, args.length));
                }
                inactiveMyPet.setPetName(name);
                break;
            }
        }
    }
    
    public static void createInfo(final MyPetType petType, final String[] args, final TagCompound compound) {
        for (final String arg : args) {
            if (arg.equalsIgnoreCase("baby")) {
                compound.getCompoundData().put("Baby", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("fire")) {
                compound.getCompoundData().put("Fire", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("noshake")) {
                compound.getCompoundData().put("ShakeImmune", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("powered")) {
                compound.getCompoundData().put("Powered", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("screaming")) {
                compound.getCompoundData().put("Screaming", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("noLeftHorn")) {
                compound.getCompoundData().put("LeftHorn", new TagByte(false));
            }
            else if (arg.equalsIgnoreCase("noRightHorn")) {
                compound.getCompoundData().put("RightHorn", new TagByte(false));
            }
            else if (arg.equalsIgnoreCase("saddle")) {
                compound.getCompoundData().put("Saddle", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("sheared")) {
                compound.getCompoundData().put("Sheared", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("wither")) {
                compound.getCompoundData().put("Type", new TagInt(1));
            }
            else if (arg.equalsIgnoreCase("stray")) {
                compound.getCompoundData().put("Type", new TagInt(2));
            }
            else if (arg.equalsIgnoreCase("husk")) {
                compound.getCompoundData().put("Type", new TagInt(6));
            }
            else if (arg.equalsIgnoreCase("tamed")) {
                compound.getCompoundData().put("Tamed", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("angry")) {
                compound.getCompoundData().put("Angry", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("villager")) {
                compound.getCompoundData().put("Villager", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("chest")) {
                compound.getCompoundData().put("Chest", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("elder")) {
                compound.getCompoundData().put("Elder", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("donkey")) {
                compound.getCompoundData().put("Type", new TagByte((byte)1));
            }
            else if (arg.equalsIgnoreCase("mule")) {
                compound.getCompoundData().put("Type", new TagByte((byte)2));
            }
            else if (arg.equalsIgnoreCase("zombie")) {
                compound.getCompoundData().put("Type", new TagByte((byte)3));
            }
            else if (arg.equalsIgnoreCase("skeleton")) {
                compound.getCompoundData().put("Type", new TagByte((byte)4));
            }
            else if (arg.equalsIgnoreCase("glowing")) {
                compound.getCompoundData().put("Glowing", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("rainbow")) {
                compound.getCompoundData().put("Rainbow", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("has-stung")) {
                compound.getCompoundData().put("HasStung", new TagByte(true));
            }
            else if (arg.equalsIgnoreCase("has-nectar")) {
                compound.getCompoundData().put("HasNectar", new TagByte(true));
            }
            else if (arg.startsWith("size:")) {
                final String size = arg.replace("size:", "");
                if (Util.isInt(size)) {
                    compound.getCompoundData().put("Size", new TagInt(Integer.parseInt(size)));
                }
            }
            else if (arg.startsWith("horse:")) {
                final String horseTypeString = arg.replace("horse:", "");
                if (Util.isByte(horseTypeString)) {
                    int horseType = Integer.parseInt(horseTypeString);
                    horseType = Math.min(Math.max(0, horseType), 4);
                    compound.getCompoundData().put("Type", new TagByte((byte)horseType));
                }
            }
            else if (arg.startsWith("variant:")) {
                final String variantString = arg.replace("variant:", "");
                if (Util.isInt(variantString)) {
                    int variant = Integer.parseInt(variantString);
                    if (petType == MyPetType.Horse) {
                        variant = Math.min(Math.max(0, variant), 1030);
                        compound.getCompoundData().put("Variant", new TagInt(variant));
                    }
                    else if (petType == MyPetType.Rabbit) {
                        if (variant != 99 && (variant > 5 || variant < 0)) {
                            variant = 0;
                        }
                        compound.getCompoundData().put("Variant", new TagByte(variant));
                    }
                    else if (petType == MyPetType.Llama || petType == MyPetType.TraderLlama) {
                        if (variant > 3 || variant < 0) {
                            variant = 0;
                        }
                        compound.getCompoundData().put("Variant", new TagInt(variant));
                    }
                    else if (petType == MyPetType.Parrot) {
                        compound.getCompoundData().put("Variant", new TagInt(variant));
                    }
                    else if (petType == MyPetType.Axolotl) {
                        compound.getCompoundData().put("Variant", new TagInt(variant));
                    }
                    else if (petType == MyPetType.Frog) {
                        compound.getCompoundData().put("FrogType", new TagInt(variant));
                    }
                    else if (petType == MyPetType.TropicalFish) {
                        compound.getCompoundData().put("Variant", new TagInt(variant));
                    }
                }
                else if (petType == MyPetType.Wolf) {
                    compound.getCompoundData().put("Variant", new TagString(variantString.toLowerCase()));
                }
            }
            else if (arg.startsWith("cat:")) {
                final String catTypeString = arg.replace("cat:", "");
                if (Util.isInt(catTypeString)) {
                    int catType = Integer.parseInt(catTypeString);
                    catType = Math.min(Math.max(0, catType), 3);
                    compound.getCompoundData().put("CatType", new TagInt(catType));
                }
            }
            else if (arg.startsWith("heartattack") && petType == MyPetType.Warden) {
                compound.getCompoundData().put("HeartAttack", new TagByte(true));
            }
            else if (arg.startsWith("profession:")) {
                final String professionString = arg.replace("profession:", "");
                if (Util.isInt(professionString)) {
                    int profession = Integer.parseInt(professionString);
                    profession = Math.min(Math.max(0, profession), MyPetApi.getCompatUtil().isCompatible("1.14") ? 14 : 5);
                    if (petType == MyPetType.Villager) {
                        compound.getCompoundData().put("Profession", new TagInt(profession));
                        if (!compound.getCompoundData().containsKey("VillagerLevel")) {
                            compound.getCompoundData().put("VillagerLevel", new TagInt(1));
                        }
                    }
                    else if (petType == MyPetType.Zombie || petType == MyPetType.ZombieVillager) {
                        compound.getCompoundData().put("Villager", new TagByte(true));
                        compound.getCompoundData().put("Profession", new TagInt(profession));
                        if (!compound.getCompoundData().containsKey("TradingLevel")) {
                            compound.getCompoundData().put("TradingLevel", new TagInt(1));
                        }
                    }
                }
            }
            else if (arg.startsWith("color:")) {
                final String colorString = arg.replace("color:", "");
                if (Util.isByte(colorString)) {
                    byte color = Byte.parseByte(colorString);
                    color = (byte)((color > 15) ? 15 : ((color < 0) ? 0 : color));
                    compound.getCompoundData().put("Color", new TagByte(color));
                }
            }
            else if (arg.startsWith("collar:")) {
                final String colorString = arg.replace("collar:", "");
                if (Util.isByte(colorString)) {
                    byte color = Byte.parseByte(colorString);
                    color = (byte)((color > 15) ? 15 : ((color < 0) ? 0 : color));
                    compound.getCompoundData().put("CollarColor", new TagByte(color));
                }
            }
            else if (arg.startsWith("block:")) {
                final String block = arg.replace("block:", "");
                final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
                final MaterialHolder materialHolder = itemDatabase.getByID(block.toLowerCase());
                if (materialHolder != null) {
                    compound.getCompoundData().put("BlockName", new TagString(materialHolder.getId()));
                }
            }
            else if (arg.startsWith("puff:")) {
                final String s = arg;
                switch (s) {
                    case "puff:none": {
                        compound.getCompoundData().put("PuffState", new TagInt(0));
                        break;
                    }
                    case "puff:semi": {
                        compound.getCompoundData().put("PuffState", new TagInt(1));
                        break;
                    }
                    case "puff:fully": {
                        compound.getCompoundData().put("PuffState", new TagInt(2));
                        break;
                    }
                }
            }
            else if (arg.startsWith("main-gene:") || arg.startsWith("hidden-gene:")) {
                String key;
                String gene;
                if (arg.startsWith("main-gene:")) {
                    key = "MainGene";
                    gene = arg.substring(10);
                }
                else {
                    key = "HiddenGene";
                    gene = arg.substring(12);
                }
                final String lowerCase = gene.toLowerCase();
                switch (lowerCase) {
                    case "normal": {
                        compound.getCompoundData().put(key, new TagInt(0));
                        break;
                    }
                    case "lazy": {
                        compound.getCompoundData().put(key, new TagInt(1));
                        break;
                    }
                    case "worried": {
                        compound.getCompoundData().put(key, new TagInt(2));
                        break;
                    }
                    case "playful": {
                        compound.getCompoundData().put(key, new TagInt(3));
                        break;
                    }
                    case "brown": {
                        compound.getCompoundData().put(key, new TagInt(4));
                        break;
                    }
                    case "weak": {
                        compound.getCompoundData().put(key, new TagInt(5));
                        break;
                    }
                    case "aggressive": {
                        compound.getCompoundData().put(key, new TagInt(6));
                        break;
                    }
                }
            }
            else if (arg.startsWith("type:")) {
                switch (petType) {
                    case Fox: {
                        final String s2 = arg;
                        switch (s2) {
                            case "type:white": {
                                compound.getCompoundData().put("FoxType", new TagInt(1));
                                break;
                            }
                            default: {
                                compound.getCompoundData().put("FoxType", new TagInt(0));
                                break;
                            }
                        }
                        break;
                    }
                    case Mooshroom: {
                        final String s3 = arg;
                        switch (s3) {
                            case "type:brown": {
                                compound.getCompoundData().put("CowType", new TagInt(1));
                                break;
                            }
                            default: {
                                compound.getCompoundData().put("CowType", new TagInt(0));
                                break;
                            }
                        }
                        break;
                    }
                    case Cat: {
                        final String catTypeString = arg.replace("type:", "");
                        if (Util.isInt(catTypeString)) {
                            int catType = Integer.parseInt(catTypeString);
                            catType = Util.clamp(catType, 0, 10);
                            compound.getCompoundData().put("CatType", new TagInt(catType));
                            break;
                        }
                        break;
                    }
                    case Villager:
                    case ZombieVillager: {
                        final String villagerTypeString = arg.replace("type:", "");
                        if (Util.isInt(villagerTypeString)) {
                            int villagerType = Integer.parseInt(villagerTypeString);
                            villagerType = Util.clamp(villagerType, 0, 6);
                            compound.getCompoundData().put("VillagerType", new TagInt(villagerType));
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    static {
        CommandOptionCreate.petTypeList = new ArrayList<String>();
        CommandOptionCreate.petTypeOptionMap = new HashMap<String, List<String>>();
        (CommandOptionCreate.commonTypeOptionList = new ArrayList<String>()).add("skilltree:");
        CommandOptionCreate.commonTypeOptionList.add("name:");
        CommandOptionCreate.petTypeOptionMap.put("axolotl", new CommandOptionCreator().add("baby").add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("armadillo", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("bee", new CommandOptionCreator().add("baby").add("angry").add("has-stung").add("has-nectar").get());
        CommandOptionCreate.petTypeOptionMap.put("blaze", new CommandOptionCreator().add("fire").get());
        CommandOptionCreate.petTypeOptionMap.put("bogged", new CommandOptionCreator().get());
        CommandOptionCreate.petTypeOptionMap.put("breeze", new CommandOptionCreator().get());
        CommandOptionCreate.petTypeOptionMap.put("chicken", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("camel", new CommandOptionCreator().add("baby").add("saddle").get());
        CommandOptionCreate.petTypeOptionMap.put("cat", new CommandOptionCreator().add("baby").add("type:").add("collar:").add("tamed").get());
        CommandOptionCreate.petTypeOptionMap.put("cow", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("creeper", new CommandOptionCreator().add("powered").get());
        CommandOptionCreate.petTypeOptionMap.put("donkey", new CommandOptionCreator().add("baby").add("saddle").add("chest").get());
        CommandOptionCreate.petTypeOptionMap.put("drowned", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("enderman", new CommandOptionCreator().add("block:").add("screaming").get());
        CommandOptionCreate.petTypeOptionMap.put("frog", new CommandOptionCreator().add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("fox", new CommandOptionCreator().add("baby").add("type:red").add("type:white").get());
        CommandOptionCreate.petTypeOptionMap.put("goat", new CommandOptionCreator().add("baby").add("screaming").add("noLeftHorn").add("noRightHorn").get());
        CommandOptionCreate.petTypeOptionMap.put("glowsquid", new CommandOptionCreator().get());
        CommandOptionCreate.petTypeOptionMap.put("guardian", new CommandOptionCreator().add("1.7.10", "1.11", "elder").get());
        CommandOptionCreate.petTypeOptionMap.put("hoglin", new CommandOptionCreator().add("baby").add("noshake").get());
        CommandOptionCreate.petTypeOptionMap.put("horse", new CommandOptionCreator().add("baby").add("saddle").add("variant:").add("horse:").add("1.7.10", "1.11", "chest").add("1.7.10", "1.11", "donkey:").add("1.7.10", "1.11", "mule:").add("1.7.10", "1.11", "zombie:").add("1.7.10", "1.11", "skeleton:").get());
        CommandOptionCreate.petTypeOptionMap.put("husk", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("llama", new CommandOptionCreator().add("baby").add("chest").add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("magmacube", new CommandOptionCreator().add("size:").get());
        CommandOptionCreate.petTypeOptionMap.put("mooshroom", new CommandOptionCreator().add("baby").add("1.14", "type:brown").add("1.14", "type:red").get());
        CommandOptionCreate.petTypeOptionMap.put("mule", new CommandOptionCreator().add("baby").add("saddle").add("chest").get());
        CommandOptionCreate.petTypeOptionMap.put("ocelot", new CommandOptionCreator().add("baby").add("1.7.10", "1.14", "cat:").get());
        CommandOptionCreate.petTypeOptionMap.put("panda", new CommandOptionCreator().add("baby").add("main-gene:lazy").add("main-gene:worried").add("main-gene:playful").add("main-gene:aggressive").add("main-gene:weak").add("main-gene:brown").add("main-gene:normal").add("hidden-gene:lazy").add("hidden-gene:worried").add("hidden-gene:playful").add("hidden-gene:aggressive").add("hidden-gene:weak").add("hidden-gene:brown").add("hidden-gene:normal").get());
        CommandOptionCreate.petTypeOptionMap.put("parrot", new CommandOptionCreator().add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("phantom", new CommandOptionCreator().add("size:").get());
        CommandOptionCreate.petTypeOptionMap.put("pig", new CommandOptionCreator().add("baby").add("saddle").get());
        CommandOptionCreate.petTypeOptionMap.put("piglin", new CommandOptionCreator().add("baby").add("noshake").get());
        CommandOptionCreate.petTypeOptionMap.put("piglinbrute", new CommandOptionCreator().add("noshake").get());
        CommandOptionCreate.petTypeOptionMap.put("pigzombie", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("polarbear", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("pufferfish", new CommandOptionCreator().add("puff:none").add("puff:semi").add("puff:fully").get());
        CommandOptionCreate.petTypeOptionMap.put("rabbit", new CommandOptionCreator().add("baby").add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("sheep", new CommandOptionCreator().add("baby").add("color:").add("sheared").add("rainbow").get());
        CommandOptionCreate.petTypeOptionMap.put("skeleton", new CommandOptionCreator().add("1.10", "1.11", "stray").add("1.7.10", "1.11", "wither").get());
        CommandOptionCreate.petTypeOptionMap.put("skeletonhorse", new CommandOptionCreator().add("baby").add("saddle").get());
        CommandOptionCreate.petTypeOptionMap.put("slime", new CommandOptionCreator().add("size:").get());
        CommandOptionCreate.petTypeOptionMap.put("sniffer", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("snowman", new CommandOptionCreator().add("sheared").get());
        CommandOptionCreate.petTypeOptionMap.put("strider", new CommandOptionCreator().add("saddle").add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("traderllama", new CommandOptionCreator().add("baby").add("chest").add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("tropicalfish", new CommandOptionCreator().add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("turtle", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("vex", new CommandOptionCreator().add("glowing").get());
        CommandOptionCreate.petTypeOptionMap.put("villager", new CommandOptionCreator().add("baby").add("profession:").add("1.14", "type:").get());
        CommandOptionCreate.petTypeOptionMap.put("wither", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("wolf", new CommandOptionCreator().add("baby").add("angry").add("tamed").add("collar:").add("variant:").get());
        CommandOptionCreate.petTypeOptionMap.put("zombie", new CommandOptionCreator().add("baby").add("1.10", "1.11", "husk").add("1.7.10", "1.11", "villager").add("1.7.10", "1.11", "profession:").get());
        CommandOptionCreate.petTypeOptionMap.put("zombiehorse", new CommandOptionCreator().add("baby").add("saddle").get());
        CommandOptionCreate.petTypeOptionMap.put("zombievillager", new CommandOptionCreator().add("baby").add("profession:").add("1.14", "type:").get());
        CommandOptionCreate.petTypeOptionMap.put("zombifiedpiglin", new CommandOptionCreator().add("baby").get());
        CommandOptionCreate.petTypeOptionMap.put("zoglin", new CommandOptionCreator().add("baby").get());
        for (final MyPetType petType : MyPetType.values()) {
            if (petType.checkMinecraftVersion()) {
                CommandOptionCreate.petTypeList.add(petType.name());
            }
        }
    }
}
