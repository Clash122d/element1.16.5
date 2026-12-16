// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.commands;

import java.text.SimpleDateFormat;
import lombok.Generated;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.time.temporal.TemporalAccessor;
import java.time.Instant;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.UUID;
import ru.elementcraft.elementtestdonate.repository.entity.TestPlayerLogEntity;
import ru.elementcraft.commons.universal.util.UUIDUtils;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Date;
import ru.elementcraft.elementtestdonate.utils.LuckPermsUtils;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter.CellContentFormatter;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.column.ColumnDefinition;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.BorderFormatter;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.TableFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import ru.elementcraft.elementtestdonate.ButtonClickType;
import java.util.HashMap;
import ru.elementcraft.elementtestdonate.utils.DateUtils;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtestdonate.managers.DonateManager;
import ru.elementcraft.elementtestdonate.managers.MenuManager;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementtestdonate.ElementTestDonate;
import java.text.DateFormat;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementtestdonate.command" })
@Route(name = "elementtestdonate")
public class ElementTestDonateCommand
{
    private static final DateFormat DATE_FORMAT;
    private final ElementTestDonate elementTestDonate;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final TestDonateRepository testDonateRepository;
    private final MenuManager menuManager;
    private final DonateManager donateManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.menuManager.load();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Async
    @Route(name = "buy")
    public final void buy(final CommandSender sender, @Arg final String playerName, @Arg final String groupName) {
        this.donateManager.handleGroupBuy(playerName, groupName);
        sender.sendMessage("Successfully applied buyer status for " + playerName + " with group " + groupName);
    }
    
    @Async
    @Route(name = "statistics")
    public final void statistics(final CommandSender sender, @Arg final String time) {
        final long startTime = DateUtils.parseDateDiff(time, false);
        final Map<ButtonClickType, ButtonClickData> clickedButtons = new HashMap<ButtonClickType, ButtonClickData>();
        final Map<String, GroupData> groups = new HashMap<String, GroupData>();
        int boughtGroupsCount = 0;
        final List<TestDonateEntity> testDonateEntities = this.testDonateRepository.getAllTestDonateEntities(startTime, System.currentTimeMillis());
        for (final TestDonateEntity testDonateEntity : testDonateEntities) {
            final String buttonType = testDonateEntity.getButtonType();
            if (buttonType != null) {
                try {
                    final ButtonClickData buttonClickData = clickedButtons.computeIfAbsent(ButtonClickType.valueOf(buttonType), ButtonClickData::new);
                    buttonClickData.setCount(buttonClickData.getCount() + 1);
                }
                catch (final Exception ex) {}
            }
            final String groupName = testDonateEntity.getGroupName();
            if (groupName != null) {
                final GroupData groupData = groups.computeIfAbsent(groupName, GroupData::new);
                groupData.setCount(groupData.getCount() + 1);
            }
            if (testDonateEntity.getBoughtTime() != null) {
                ++boughtGroupsCount;
            }
        }
        String maxDonate = "\u043d\u0435\u0442\u0443";
        int currentGroupCount = 0;
        for (final GroupData groupData2 : groups.values()) {
            if (groupData2.getCount() > currentGroupCount) {
                currentGroupCount = groupData2.getCount();
                maxDonate = groupData2.getGroupName();
            }
        }
        sender.sendMessage("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 \u043a\u043b\u0438\u043a\u043e\u0432 \u043d\u0430 \u043a\u043d\u043e\u043f\u043a\u0438:");
        final Iterator<ButtonClickData> iterator3 = clickedButtons.values().iterator();
        while (iterator3.hasNext()) {
            final ButtonClickData buttonClickData = iterator3.next();
            sender.sendMessage("\u041a\u043d\u043e\u043f\u043a\u0430: " + buttonClickData.getButtonClickType().name() + ": " + buttonClickData.getCount());
        }
        sender.sendMessage(" ");
        sender.sendMessage("\u0427\u0430\u0449\u0435 \u0432\u0441\u0435\u0433\u043e \u0432\u044b\u0431\u0438\u0440\u0430\u044e\u0442 \u0434\u043e\u043d\u0430\u0442: " + maxDonate);
        sender.sendMessage("\u0418\u0433\u0440\u043e\u043a\u043e\u0432 \u043a\u0443\u043f\u0438\u0432\u0448\u0438\u0445 \u0434\u043e\u043d\u0430\u0442 \u043f\u043e\u0441\u043b\u0435 \u0442\u0435\u0441\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u044f: " + boughtGroupsCount);
    }
    
    @Async
    @Route(name = "alllogs")
    public final void alllogs(final CommandSender sender, @Arg final String time) {
        final long startTime = DateUtils.parseDateDiff(time, false);
        final List<TestDonateEntity> testDonateEntities = this.testDonateRepository.getAllTestDonateEntities(startTime, System.currentTimeMillis());
        final String readyLogs = new TableFormatter.Builder().withHeading("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 \u0432\u0441\u0435\u0445 \u0442\u0435\u0441\u0442 \u0434\u043e\u043d\u0430\u0442\u043e\u0432").withBorderFormatter(new BorderFormatter.Builder(BorderFormatter.DefaultFormatters.UNICODE_LINEDRAW).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u0422\u0435\u043a\u0443\u0449\u0430\u044f \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f")).withDataExtractor(testDonateEntity -> {
            final String group = testDonateEntity.getLastGroupName();
            return (String)Objects.requireNonNullElse(group, "\u043d\u0435\u0442\u0443");
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041d\u0438\u043a")).withDataExtractor(testDonateEntity -> LuckPermsUtils.getPlayerName(testDonateEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u043d\u043e\u043f\u043a\u0430")).withDataExtractor(testDonateEntity -> {
            final String button = testDonateEntity.getButtonType();
            return (String)Objects.requireNonNullElse(button, "\u043d\u0435\u0442\u0443");
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u0412\u044b\u0431\u0440\u0430\u043d\u043d\u044b\u0439 \u0434\u043e\u043d\u0430\u0442")).withDataExtractor(testDonateEntity -> {
            final String group2 = testDonateEntity.getGroupName();
            return (String)Objects.requireNonNullElse(group2, "\u043d\u0435\u0442\u0443");
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u0414\u0430\u0442\u0430 \u0432\u044b\u0431\u043e\u0440\u0430 \u0434\u043e\u043d\u0430\u0442\u0430")).withDataExtractor(testDonateEntity -> {
            final Long started = testDonateEntity.getTestStartedTime();
            if (started == null) {
                return "\u043d\u0435\u0442\u0443";
            }
            else {
                return ElementTestDonateCommand.DATE_FORMAT.format(new Date(started));
            }
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u0443\u043f\u043b\u0435\u043d\u043d\u044b\u0439 \u0434\u043e\u043d\u0430\u0442")).withDataExtractor(testDonateEntity -> {
            final String group3 = testDonateEntity.getBoughtGroup();
            return (String)Objects.requireNonNullElse(group3, "\u043d\u0435\u0442\u0443");
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041f\u043e\u044f\u0432\u043b\u0435\u043d\u0438\u0435 \u043a\u0443\u043f\u043b\u0435\u043d\u043d\u043e\u0433\u043e \u0434\u043e\u043d\u0430\u0442\u0430")).withDataExtractor(testDonateEntity -> {
            final Long started2 = testDonateEntity.getTestStartedTime();
            if (started2 == null) {
                return "\u043d\u0435\u0442\u0443";
            }
            else {
                final Long bought = testDonateEntity.getBoughtTime();
                if (bought == null) {
                    return "\u043d\u0435\u0442\u0443";
                }
                else {
                    final long timeDuration = bought - started2;
                    return DateUtils.formattedTime(timeDuration);
                }
            }
        }).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).build().apply((List)testDonateEntities);
        try {
            this.saveLogs("players", readyLogs);
            sender.sendMessage("\u041b\u043e\u0433\u0438 \u0432\u0441\u0435\u0445 \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0437\u0434\u0430\u043d\u044b.");
        }
        catch (final IOException e) {
            sender.sendMessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u043b\u043e\u0433\u0438");
            this.elementTestDonate.getLogger().log(Level.SEVERE, "Failed to create logs", e);
        }
    }
    
    @Async
    @Route(name = "logs")
    public final void logs(final CommandSender sender, @Arg final String playerName) {
        final UUID uuid = UUIDUtils.Companion.getOfflineUUIDByPlayerName(playerName);
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getTestDonateEntityByUUID(uuid);
        if (testDonateEntity == null) {
            sender.sendMessage("\u0423\u043a\u0430\u0437\u0430\u043d\u043d\u044b\u0439 \u0438\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("\u0422\u0435\u043a\u0443\u0449\u0430\u044f \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f: ");
        sb.append(Objects.requireNonNullElse(testDonateEntity.getLastGroupName(), "\u043d\u0435\u0442\u0443"));
        sb.append("\n");
        sb.append("\u041d\u0438\u043a: ");
        sb.append(LuckPermsUtils.getPlayerName(testDonateEntity.getUuid()));
        sb.append("\n");
        sb.append("\u041a\u043d\u043e\u043f\u043a\u0430: ");
        sb.append(Objects.requireNonNullElse(testDonateEntity.getButtonType(), "\u043d\u0435\u0442\u0443"));
        sb.append("\n");
        sb.append("\u0412\u044b\u0431\u0440\u0430\u043d\u043d\u044b\u0439 \u0434\u043e\u043d\u0430\u0442: ");
        sb.append(Objects.requireNonNullElse(testDonateEntity.getGroupName(), "\u043d\u0435\u0442\u0443"));
        sb.append("\n");
        sb.append("\u0414\u0430\u0442\u0430 \u0432\u044b\u0431\u043e\u0440\u0430 \u0434\u043e\u043d\u0430\u0442\u0430: ");
        String dateStart = "\u043d\u0435\u0442\u0443";
        final Long testStartedTime = testDonateEntity.getTestStartedTime();
        if (testStartedTime != null) {
            dateStart = ElementTestDonateCommand.DATE_FORMAT.format(new Date(testStartedTime));
        }
        sb.append(dateStart);
        sb.append("\n");
        sb.append("\u041a\u0443\u043f\u043b\u0435\u043d\u043d\u044b\u0439 \u0434\u043e\u043d\u0430\u0442: ");
        sb.append(Objects.requireNonNullElse(testDonateEntity.getBoughtGroup(), "\u043d\u0435\u0442\u0443"));
        sb.append("\n");
        sb.append("\u041f\u043e\u044f\u0432\u043b\u0435\u043d\u0438\u0435 \u043a\u0443\u043f\u043b\u0435\u043d\u043d\u043e\u0433\u043e \u0434\u043e\u043d\u0430\u0442\u0430: ");
        String testFinishTime = "\u043d\u0435\u0442\u0443";
        final Long bought = testDonateEntity.getBoughtTime();
        if (testStartedTime != null && bought != null) {
            final long timeDuration = bought - testStartedTime;
            testFinishTime = DateUtils.formattedTime(timeDuration);
        }
        sb.append(testFinishTime);
        sb.append("\n");
        sb.append("\u041b\u043e\u0433\u0438 \u0447\u0430\u0442\u0430 \u0438 \u043a\u043e\u043c\u0430\u043d\u0434: ");
        sb.append("\n");
        final List<TestPlayerLogEntity> testPlayerLogEntities = this.testDonateRepository.getAllTestPlayerLogEntity(uuid);
        for (final TestPlayerLogEntity testPlayerLogEntity : testPlayerLogEntities) {
            String timeAdded = "\u043d\u0435\u0442\u0443";
            final Long timeAddedTime = testPlayerLogEntity.getTimeAdded();
            if (timeAddedTime != null) {
                timeAdded = ElementTestDonateCommand.DATE_FORMAT.format(new Date(timeAddedTime));
            }
            sb.append(timeAdded);
            sb.append(": ");
            sb.append(testPlayerLogEntity.getAction());
            sb.append(": \u0414\u0430\u043d\u043d\u044b\u0435: ");
            sb.append("'");
            sb.append(testPlayerLogEntity.getData());
            sb.append("'");
            sb.append("\n");
        }
        try {
            this.saveLogs("player-" + playerName, sb.toString());
            sender.sendMessage("\u041b\u043e\u0433\u0438 \u0438\u0433\u0440\u043e\u043a\u0430 " + playerName + " \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b.");
        }
        catch (final IOException e) {
            sender.sendMessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u043b\u043e\u0433\u0438");
            this.elementTestDonate.getLogger().log(Level.SEVERE, "Failed to create logs", e);
        }
    }
    
    private void saveLogs(final String logName, final String lines) throws IOException {
        final Path dir = this.elementTestDonate.getDataFolder().toPath().resolve("logs");
        Files.createDirectories(dir, (FileAttribute<?>[])new FileAttribute[0]);
        final Path file = dir.resolve(logName + "-" + DateTimeFormatters.Companion.getDayMouthYear().format(Instant.now()) + ".txt");
        if (Files.exists(file, new LinkOption[0])) {
            Files.delete(file);
        }
        Files.writeString(file, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
    }
    
    @Generated
    public ElementTestDonateCommand(final ElementTestDonate elementTestDonate, final ConfigurationProvider<Configuration> configurationProvider, final TestDonateRepository testDonateRepository, final MenuManager menuManager, final DonateManager donateManager) {
        this.elementTestDonate = elementTestDonate;
        this.configurationProvider = configurationProvider;
        this.testDonateRepository = testDonateRepository;
        this.menuManager = menuManager;
        this.donateManager = donateManager;
    }
    
    static {
        DATE_FORMAT = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
    }
    
    private static class ButtonClickData
    {
        private final ButtonClickType buttonClickType;
        private int count;
        
        @Generated
        public ButtonClickType getButtonClickType() {
            return this.buttonClickType;
        }
        
        @Generated
        public int getCount() {
            return this.count;
        }
        
        @Generated
        public void setCount(final int count) {
            this.count = count;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof ButtonClickData)) {
                return false;
            }
            final ButtonClickData other = (ButtonClickData)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getCount() != other.getCount()) {
                return false;
            }
            final Object this$buttonClickType = this.getButtonClickType();
            final Object other$buttonClickType = other.getButtonClickType();
            if (this$buttonClickType == null) {
                if (other$buttonClickType == null) {
                    return true;
                }
            }
            else if (this$buttonClickType.equals(other$buttonClickType)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof ButtonClickData;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getCount();
            final Object $buttonClickType = this.getButtonClickType();
            result = result * 59 + (($buttonClickType == null) ? 43 : $buttonClickType.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "ElementTestDonateCommand.ButtonClickData(buttonClickType=" + String.valueOf(this.getButtonClickType()) + ", count=" + this.getCount();
        }
        
        @Generated
        public ButtonClickData(final ButtonClickType buttonClickType) {
            this.count = 0;
            this.buttonClickType = buttonClickType;
        }
    }
    
    private static class GroupData
    {
        private final String groupName;
        private int count;
        
        @Generated
        public String getGroupName() {
            return this.groupName;
        }
        
        @Generated
        public int getCount() {
            return this.count;
        }
        
        @Generated
        public void setCount(final int count) {
            this.count = count;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof GroupData)) {
                return false;
            }
            final GroupData other = (GroupData)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getCount() != other.getCount()) {
                return false;
            }
            final Object this$groupName = this.getGroupName();
            final Object other$groupName = other.getGroupName();
            if (this$groupName == null) {
                if (other$groupName == null) {
                    return true;
                }
            }
            else if (this$groupName.equals(other$groupName)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof GroupData;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getCount();
            final Object $groupName = this.getGroupName();
            result = result * 59 + (($groupName == null) ? 43 : $groupName.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "ElementTestDonateCommand.GroupData(groupName=" + this.getGroupName() + ", count=" + this.getCount();
        }
        
        @Generated
        public GroupData(final String groupName) {
            this.count = 0;
            this.groupName = groupName;
        }
    }
}
