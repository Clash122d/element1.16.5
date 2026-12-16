// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.region;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.serializer.legacy.LegacyComponentSerializer;
import java.util.SortedSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.Comparator;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.registry.Registry;
import com.sk89q.worldedit.registry.Keyed;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.Iterators;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import java.util.ArrayList;
import java.util.Collections;
import com.google.common.collect.ImmutableSet;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import javax.annotation.Nullable;
import java.util.Iterator;
import com.sk89q.worldguard.protection.flags.NumberFlag;
import com.sk89q.worldguard.protection.flags.LocationFlag;
import com.sk89q.worldguard.protection.flags.StringFlag;
import com.sk89q.worldguard.protection.flags.RegistryFlag;
import com.sk89q.worldguard.protection.flags.SetFlag;
import com.sk89q.worldguard.protection.flags.BooleanFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.google.common.base.Strings;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldguard.protection.flags.registry.UnknownFlag;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.world.World;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.List;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;

class FlagHelperBox extends PaginationBox
{
    private static final List<Flag<?>> FLAGS;
    private static final int SIZE;
    private static final int PAD_PX_SIZE = 180;
    static final Set<Flag<?>> DANGER_ZONE;
    private final World world;
    private final ProtectedRegion region;
    private final RegionPermissionModel perms;
    private boolean monoSpace;
    
    FlagHelperBox(final World world, final ProtectedRegion region, final RegionPermissionModel perms) {
        super("\u0424\u043b\u0430\u0433\u0438 \u0434\u043b\u044f " + region.getId(), "/rg flags -w \"" + world.getName() + "\" -p %page% " + region.getId());
        this.world = world;
        this.region = region;
        this.perms = perms;
    }
    
    public Component getComponent(int number) {
        if (number == Flags.INBUILT_FLAGS.size()) {
            return this.centerAndBorder(TextComponent.of("\u0421\u0442\u043e\u0440\u043e\u043d\u043d\u0438\u0435 \u0444\u043b\u0430\u0433\u0438", TextColor.AQUA));
        }
        if (number > Flags.INBUILT_FLAGS.size()) {
            --number;
        }
        final Flag<?> flag = FlagHelperBox.FLAGS.get(number);
        return this.createLine(flag, number >= Flags.INBUILT_FLAGS.size());
    }
    
    public int getComponentsSize() {
        return FlagHelperBox.SIZE;
    }
    
    private Component createLine(final Flag<?> flag, final boolean thirdParty) {
        final TextComponent.Builder builder = TextComponent.builder("");
        this.appendFlagName(builder, flag, (flag instanceof UnknownFlag) ? TextColor.GRAY : (thirdParty ? TextColor.LIGHT_PURPLE : TextColor.GOLD));
        this.appendFlagValue(builder, flag);
        return (Component)builder.build();
    }
    
    private void appendFlagName(final TextComponent.Builder builder, final Flag<?> flag, final TextColor color) {
        final String name = flag.getName();
        int length = this.monoSpace ? name.length() : FlagFontInfo.getPxLength(name);
        builder.append((Component)TextComponent.of(name, color));
        if (flag.usesMembershipAsDefault()) {
            builder.append(((TextComponent)TextComponent.empty().append((Component)TextComponent.of("*", TextColor.AQUA))).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("This is a special flag which defaults to allow for members, and deny for non-members"))));
            length += (this.monoSpace ? 1 : FlagFontInfo.getPxLength('*'));
        }
        if (flag == Flags.PASSTHROUGH) {
            builder.append(((TextComponent)TextComponent.empty().append((Component)TextComponent.of("*", TextColor.AQUA))).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("This is a special flag which overrides build checks. (Not movement related!)"))));
            length += (this.monoSpace ? 1 : FlagFontInfo.getPxLength('*'));
        }
        int leftover = (this.monoSpace ? 60 : 180) - length;
        builder.append((Component)TextComponent.space());
        leftover -= 4;
        if (leftover > 0) {
            builder.append((Component)TextComponent.of(Strings.repeat(".", this.monoSpace ? leftover : (leftover / 2)), TextColor.DARK_GRAY));
        }
    }
    
    private void appendFlagValue(final TextComponent.Builder builder, final Flag<?> flag) {
        if (flag instanceof StateFlag) {
            this.appendStateFlagValue(builder, (StateFlag)flag);
        }
        else if (flag instanceof BooleanFlag) {
            this.appendBoolFlagValue(builder, (BooleanFlag)flag);
        }
        else if (flag instanceof SetFlag) {
            this.appendSetFlagValue(builder, (SetFlag<Object>)(SetFlag)flag);
        }
        else if (flag instanceof RegistryFlag) {
            this.appendRegistryFlagValue(builder, (RegistryFlag)flag);
        }
        else if (flag instanceof StringFlag) {
            this.appendStringFlagValue(builder, (StringFlag)flag);
        }
        else if (flag instanceof LocationFlag) {
            this.appendLocationFlagValue(builder, (LocationFlag)flag);
        }
        else if (flag instanceof NumberFlag) {
            this.appendNumericFlagValue(builder, (NumberFlag<Number>)(NumberFlag)flag);
        }
        else {
            String display = String.valueOf(this.region.getFlag(flag));
            if (display.length() > 23) {
                display = display.substring(0, 20) + "...";
            }
            this.appendValueText(builder, flag, display, null);
        }
    }
    
    private <T> T getInheritedValue(final ProtectedRegion region, final Flag<T> flag) {
        for (ProtectedRegion parent = region.getParent(); parent != null; parent = parent.getParent()) {
            final T val = parent.getFlag(flag);
            if (val != null) {
                return val;
            }
        }
        return null;
    }
    
    private <V> void appendValueChoices(final TextComponent.Builder builder, final Flag<V> flag, final Iterator<V> choices, @Nullable final String suggestChoice) {
        final V defVal = flag.getDefault();
        V currVal = this.region.getFlag(flag);
        boolean inherited = false;
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, flag);
            if (currVal != null) {
                inherited = true;
            }
        }
        while (choices.hasNext()) {
            final V choice = choices.next();
            final boolean isExplicitSet = currVal == choice && !inherited;
            final boolean maySet = this.perms.maySetFlag(this.region, flag, isExplicitSet ? null : String.valueOf(choice));
            final TextColor col = isExplicitSet ? TextColor.WHITE : ((inherited && currVal == choice) ? TextColor.GRAY : TextColor.DARK_GRAY);
            final Set<TextDecoration> styles = (Set<TextDecoration>)((choice == defVal) ? ImmutableSet.of((Object)TextDecoration.UNDERLINED) : Collections.emptySet());
            Component choiceComponent = TextComponent.empty().append((Component)TextComponent.of(this.capitalize(String.valueOf(choice)), col, (Set)styles));
            final List<Component> hoverTexts = new ArrayList<Component>();
            if (maySet) {
                if (isExplicitSet) {
                    hoverTexts.add((Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0434\u043b\u044f \u043e\u0442\u043c\u0435\u043d\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438", TextColor.GOLD));
                }
                else if (FlagHelperBox.DANGER_ZONE.contains(flag) && (!"__global__".equals(this.region.getId()) || flag != Flags.PASSTHROUGH)) {
                    hoverTexts.add(((TextComponent)TextComponent.of("\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u044d\u0442\u043e\u0433\u043e \u0444\u043b\u0430\u0433\u0430 \u043c\u043e\u0436\u0435\u0442 \u0438\u043c\u0435\u0442\u044c \u043f\u043e\u0441\u043b\u0435\u0434\u0441\u0442\u0432\u0438\u044f.", TextColor.RED).append((Component)TextComponent.newline())).append(((TextComponent)TextComponent.of("\u041f\u043e\u0436\u0430\u043b\u0443\u0439\u0441\u0442\u0430, \u043f\u0440\u043e\u0447\u0438\u0442\u0430\u0439\u0442\u0435 \u0434\u043e\u043a\u0443\u043c\u0435\u043d\u0442\u0430\u0446\u0438\u044e \u0438 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u0435 \u044d\u0442\u043e\u0442 \u0444\u043b\u0430\u0433 \u0432\u0440\u0443\u0447\u043d\u0443\u044e, \u0435\u0441\u043b\u0438 \u0432\u044b \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0442\u0435\u043b\u044c\u043d\u043e \u0441\u043e\u0431\u0438\u0440\u0430\u0435\u0442\u0435\u0441\u044c \u044d\u0442\u043e \u0441\u0434\u0435\u043b\u0430\u0442\u044c.").append((Component)TextComponent.newline())).append((Component)TextComponent.of("(\u041f\u043e\u0434\u0441\u043a\u0430\u0437\u043a\u0430: \u0412\u0430\u043c \u043d\u0435 \u043d\u0443\u0436\u043d\u043e \u0443\u0441\u0442\u0430\u043d\u0430\u0432\u043b\u0438\u0432\u0430\u0442\u044c \u044d\u0442\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0434\u043b\u044f \u0437\u0430\u0449\u0438\u0442\u044b \u0440\u0435\u0433\u0438\u043e\u043d\u0430!)"))));
                }
                else {
                    hoverTexts.add((Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c", TextColor.GOLD));
                }
            }
            final Component valType = this.getToolTipHint(defVal, choice, inherited);
            if (valType != null) {
                hoverTexts.add(valType);
            }
            if (!hoverTexts.isEmpty()) {
                final TextComponent.Builder hoverBuilder = TextComponent.builder("");
                final Iterator<Component> hovIt = hoverTexts.iterator();
                while (hovIt.hasNext()) {
                    hoverBuilder.append((Component)hovIt.next());
                    if (hovIt.hasNext()) {
                        hoverBuilder.append((Component)TextComponent.newline());
                    }
                }
                choiceComponent = choiceComponent.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)hoverBuilder.build()));
            }
            if (maySet && (isExplicitSet || !FlagHelperBox.DANGER_ZONE.contains(flag))) {
                builder.append(choiceComponent.clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, this.makeCommand(flag, isExplicitSet ? "" : choice))));
            }
            else {
                builder.append(choiceComponent);
            }
            builder.append((Component)TextComponent.space());
        }
        if (suggestChoice != null && this.perms.maySetFlag(this.region, flag)) {
            builder.append(((TextComponent)TextComponent.of(suggestChoice, TextColor.DARK_GRAY).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u0435\u043b\u044c\u0441\u043a\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435", TextColor.GOLD)))).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, this.makeCommand(flag, ""))));
        }
    }
    
    private <V> void appendValueText(final TextComponent.Builder builder, final Flag<V> flag, final String display, @Nullable final Component hover) {
        final V defVal = flag.getDefault();
        V currVal = this.region.getFlag(flag);
        boolean inherited = false;
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, flag);
            if (currVal != null) {
                inherited = true;
            }
        }
        final boolean isExplicitSet = currVal != null && !inherited;
        final boolean maySet = !(flag instanceof UnknownFlag) && this.perms.maySetFlag(this.region, flag);
        final TextColor col = isExplicitSet ? TextColor.WHITE : (inherited ? TextColor.GRAY : TextColor.DARK_GRAY);
        final Set<TextDecoration> styles = (Set<TextDecoration>)((currVal == defVal) ? ImmutableSet.of((Object)TextDecoration.UNDERLINED) : Collections.emptySet());
        Component displayComponent = TextComponent.empty().append((Component)TextComponent.of(display, col, (Set)styles));
        final List<Component> hoverTexts = new ArrayList<Component>();
        if (maySet) {
            if (isExplicitSet) {
                hoverTexts.add((Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c", TextColor.GOLD));
            }
            else {
                hoverTexts.add((Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c", TextColor.GOLD));
            }
        }
        final Component valType = this.getToolTipHint(defVal, currVal, inherited);
        if (valType != null) {
            hoverTexts.add(valType);
        }
        if (!hoverTexts.isEmpty()) {
            final TextComponent.Builder hoverBuilder = TextComponent.builder("");
            final Iterator<Component> hovIt = hoverTexts.iterator();
            while (hovIt.hasNext()) {
                hoverBuilder.append((Component)hovIt.next());
                if (hovIt.hasNext()) {
                    hoverBuilder.append((Component)TextComponent.newline());
                }
            }
            if (hover != null) {
                hoverBuilder.append((Component)TextComponent.newline());
                hoverBuilder.append(hover);
            }
            displayComponent = displayComponent.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)hoverBuilder.build()));
        }
        if (maySet) {
            builder.append(displayComponent.clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, this.makeCommand(flag, ""))));
        }
        else {
            builder.append(displayComponent);
        }
        builder.append((Component)TextComponent.space());
    }
    
    private String makeCommand(final Flag<?> flag, final Object choice) {
        return "/rg flag -w \"" + this.world.getName() + "\" -h " + this.getCurrentPage() + " " + this.region.getId() + " " + flag.getName() + " " + choice;
    }
    
    private String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        value = value.toLowerCase();
        return (value.length() > 1) ? (Character.toUpperCase(value.charAt(0)) + value.substring(1)) : String.valueOf(Character.toUpperCase(value.charAt(0)));
    }
    
    @Nullable
    private <V> Component getToolTipHint(final V defVal, final V currVal, final boolean inherited) {
        Component valType;
        if (inherited) {
            if (currVal == defVal) {
                valType = ((TextComponent)TextComponent.of("Inherited & ").append(TextComponent.of("default").decoration(TextDecoration.UNDERLINED, true))).append((Component)TextComponent.of(" value"));
            }
            else {
                valType = (Component)TextComponent.of("Inherited value");
            }
        }
        else if (currVal == defVal) {
            valType = ((TextComponent)TextComponent.empty().append(TextComponent.of("Default").decoration(TextDecoration.UNDERLINED, true))).append((Component)TextComponent.of(" value"));
        }
        else {
            valType = null;
        }
        return valType;
    }
    
    private void appendStateFlagValue(final TextComponent.Builder builder, final StateFlag flag) {
        final Iterator<StateFlag.State> choices = (Iterator<StateFlag.State>)Iterators.forArray((Object[])StateFlag.State.values());
        this.appendValueChoices(builder, flag, choices, null);
    }
    
    private void appendBoolFlagValue(final TextComponent.Builder builder, final BooleanFlag flag) {
        final Iterator<Boolean> choices = (Iterator<Boolean>)Iterators.forArray((Object[])new Boolean[] { Boolean.TRUE, Boolean.FALSE });
        this.appendValueChoices(builder, flag, choices, null);
    }
    
    private <V> void appendSetFlagValue(final TextComponent.Builder builder, final SetFlag<V> flag) {
        final Flag<V> subType = flag.getType();
        final Class<?> clazz = subType.getClass();
        final String subName = clazz.isAssignableFrom(RegistryFlag.class) ? ((RegistryFlag)subType).getRegistry().getName() : subType.getClass().getSimpleName().replace("Flag", "");
        Set<V> currVal = this.region.getFlag(flag);
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, flag);
        }
        final String display = ((currVal == null) ? "" : (currVal.size() + "x ")) + subName;
        final String stringValue = (currVal == null) ? "" : currVal.stream().map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        TextComponent hoverComp = TextComponent.of("");
        if (currVal != null) {
            hoverComp = (TextComponent)((TextComponent)((TextComponent)hoverComp.append((Component)TextComponent.of("\u0422\u0435\u043a\u0443\u0449\u0438\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u044f:"))).append((Component)TextComponent.newline())).append((Component)TextComponent.of(stringValue));
        }
        this.appendValueText(builder, flag, display, (Component)hoverComp);
    }
    
    private void appendRegistryFlagValue(final TextComponent.Builder builder, final RegistryFlag<?> flag) {
        final Registry<?> registry = flag.getRegistry();
        final String regName = registry.getName();
        Keyed currVal = this.region.getFlag(flag);
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, flag);
        }
        final String display = (currVal == null) ? regName : currVal.getId();
        this.appendValueText(builder, flag, display, null);
    }
    
    private void appendLocationFlagValue(final TextComponent.Builder builder, final LocationFlag flag) {
        Location currVal = this.region.getFlag(flag);
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, (Flag<Location>)flag);
        }
        if (currVal == null) {
            final Location defVal = flag.getDefault();
            if (defVal == null) {
                this.appendValueText(builder, (Flag<Object>)flag, "unset location", null);
            }
            else {
                this.appendValueText(builder, (Flag<Object>)flag, defVal.toString(), ((TextComponent)TextComponent.of("\u0417\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043f\u043e \u0443\u043c\u043e\u043b\u0447\u0430\u043d\u0438\u044e:").append((Component)TextComponent.newline())).append((Component)TextComponent.of(defVal.toString())));
            }
        }
        else {
            this.appendValueText(builder, (Flag<Object>)flag, currVal.toString(), ((TextComponent)TextComponent.of("\u0422\u0435\u043a\u0443\u0449\u0435\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435:").append((Component)TextComponent.newline())).append((Component)TextComponent.of(currVal.toString())));
        }
    }
    
    private <V extends Number> void appendNumericFlagValue(final TextComponent.Builder builder, final NumberFlag<V> flag) {
        Number currVal = this.region.getFlag(flag);
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, flag);
        }
        final Number defVal = flag.getDefault();
        final Number[] suggested = flag.getSuggestedValues();
        final SortedSet<Number> choices = new TreeSet<Number>(Comparator.comparing((Function<? super Number, ? extends Comparable>)Number::doubleValue));
        if (currVal != null) {
            choices.add(currVal);
        }
        if (defVal != null) {
            choices.add(defVal);
        }
        if (suggested.length > 0) {
            choices.addAll((Collection<?>)Arrays.asList(suggested));
        }
        this.appendValueChoices(builder, flag, (Iterator<V>)choices.iterator(), choices.isEmpty() ? "unset number" : "[custom]");
    }
    
    private void appendStringFlagValue(final TextComponent.Builder builder, final StringFlag flag) {
        String currVal = this.region.getFlag(flag);
        if (currVal == null) {
            currVal = this.getInheritedValue(this.region, (Flag<String>)flag);
        }
        if (currVal == null) {
            final String defVal = flag.getDefault();
            if (defVal == null) {
                this.appendValueText(builder, (Flag<Object>)flag, "unset string", null);
            }
            else {
                final TextComponent defComp = LegacyComponentSerializer.INSTANCE.deserialize(defVal);
                String display = reduceToText((Component)defComp);
                display = display.replace("\n", "\\n");
                if (display.length() > 23) {
                    display = display.substring(0, 20) + "...";
                }
                this.appendValueText(builder, (Flag<Object>)flag, display, ((TextComponent)TextComponent.of("\u0417\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043f\u043e \u0443\u043c\u043e\u043b\u0447\u0430\u043d\u0438\u044e:").append((Component)TextComponent.newline())).append((Component)defComp));
            }
        }
        else {
            final TextComponent currComp = LegacyComponentSerializer.INSTANCE.deserialize(currVal);
            String display2 = reduceToText((Component)currComp);
            display2 = display2.replace("\n", "\\n");
            if (display2.length() > 23) {
                display2 = display2.substring(0, 20) + "...";
            }
            this.appendValueText(builder, (Flag<Object>)flag, display2, ((TextComponent)TextComponent.of("\u0422\u0435\u043a\u0443\u0449\u0435\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435:").append((Component)TextComponent.newline())).append((Component)currComp));
        }
    }
    
    private static String reduceToText(final Component component) {
        final StringBuilder text = new StringBuilder();
        appendTextTo(text, component);
        return text.toString();
    }
    
    private static void appendTextTo(final StringBuilder builder, final Component component) {
        if (component instanceof TextComponent) {
            builder.append(((TextComponent)component).content());
        }
        else if (component instanceof TranslatableComponent) {
            builder.append(((TranslatableComponent)component).key());
        }
        for (final Component child : component.children()) {
            appendTextTo(builder, child);
        }
    }
    
    void tryMonoSpacing() {
        this.monoSpace = true;
    }
    
    static {
        FLAGS = WorldGuard.getInstance().getFlagRegistry().getAll().stream().sorted((f1, f2) -> {
            if (f1 == f2) {
                return 0;
            }
            else {
                final int idx1 = Flags.INBUILT_FLAGS.indexOf(f1.getName());
                final int idx2 = Flags.INBUILT_FLAGS.indexOf(f2.getName());
                if (idx1 < 0 && idx2 >= 0) {
                    return 1;
                }
                else if (idx2 < 0 && idx1 >= 0) {
                    return -1;
                }
                else if (idx1 < 0) {
                    return f1.getName().compareTo(f2.getName());
                }
                else {
                    return (idx1 < idx2) ? -1 : 1;
                }
            }
        }).collect((Collector<? super Object, ?, List<Flag<?>>>)Collectors.toList());
        SIZE = ((FlagHelperBox.FLAGS.size() == Flags.INBUILT_FLAGS.size()) ? FlagHelperBox.FLAGS.size() : (FlagHelperBox.FLAGS.size() + 1));
        DANGER_ZONE = (Set)ImmutableSet.of((Object)Flags.BUILD, (Object)Flags.PASSTHROUGH, (Object)Flags.BLOCK_PLACE, (Object)Flags.BLOCK_BREAK);
    }
    
    private static final class FlagFontInfo
    {
        static int getPxLength(final char c) {
            switch (c) {
                case ':':
                case 'i': {
                    return 1;
                }
                case 'l': {
                    return 2;
                }
                case '*':
                case 't': {
                    return 3;
                }
                case 'f':
                case 'k': {
                    return 4;
                }
                default: {
                    return 5;
                }
            }
        }
        
        static int getPxLength(final String string) {
            return string.chars().reduce(0, (p, i) -> p + getPxLength((char)i) + 1);
        }
    }
}
