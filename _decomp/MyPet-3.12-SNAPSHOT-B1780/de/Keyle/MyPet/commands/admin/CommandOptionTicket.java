// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.zip.ZipEntry;
import java.io.FileInputStream;
import java.util.List;
import java.util.Iterator;
import java.util.Collections;
import org.bukkit.permissions.PermissionAttachmentInfo;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.io.IOException;
import org.bukkit.ChatColor;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOption;

public class CommandOptionTicket implements CommandOption
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        try {
            final File ticketFile = new File(MyPetApi.getPlugin().getDataFolder(), "ticket.zip");
            final ZipOutputStream out = new ZipOutputStream(new FileOutputStream(ticketFile));
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "config.yml"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "pet-config.yml"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "hooks-config.yml"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "pet-shops.yml"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "My.Pets.old"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "pets.db"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "worldgroups.yml"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "skilltrees"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder(), "logs" + File.separator + "MyPet.log"), out, "");
            this.addFileToZip(new File(MyPetApi.getPlugin().getDataFolder().getParentFile().getParentFile(), "logs" + File.separator + "latest.log"), out, "");
            this.writeStreamToZip(new ByteArrayInputStream(this.accumulatePermissions().getBytes()), "permissions.txt", out);
            out.close();
            sender.sendMessage(ChatColor.RED + "------------------------------------------------");
            sender.sendMessage("Ticket file created. Please upload this file somewhere and add the link to your ticket.");
            sender.sendMessage("  " + ticketFile.getAbsoluteFile());
            sender.sendMessage(ChatColor.RED + "------------------------------------------------");
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return true;
    }
    
    private String accumulatePermissions() {
        final StringBuilder retValue = new StringBuilder();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            retValue.append(p.getName()).append(" (").append(p.getUniqueId().toString()).append(")\n");
            final List<String> permList = new ArrayList<String>();
            for (final PermissionAttachmentInfo perm : p.getEffectivePermissions()) {
                if (perm.getValue()) {
                    permList.add(perm.getPermission());
                }
            }
            Collections.sort(permList);
            for (final String perm2 : permList) {
                retValue.append("    ").append(perm2).append("\n");
            }
            retValue.append("\n\n\n");
        }
        return retValue.toString();
    }
    
    private void addFileToZip(final File file, final ZipOutputStream zip, final String folder) throws IOException {
        if (file.isFile()) {
            final FileInputStream in = new FileInputStream(file);
            this.writeStreamToZip(in, folder + file.getName(), zip);
        }
        else if (file.isDirectory()) {
            final File[] files = file.listFiles();
            if (files != null) {
                for (final File dirFile : files) {
                    this.addFileToZip(dirFile, zip, folder + file.getName() + File.separator);
                }
            }
        }
    }
    
    private void writeStreamToZip(final InputStream in, final String file, final ZipOutputStream zip) throws IOException {
        zip.putNextEntry(new ZipEntry(file));
        final byte[] b = new byte[1024];
        int count;
        while ((count = in.read(b)) > 0) {
            zip.write(b, 0, count);
        }
        in.close();
    }
}
