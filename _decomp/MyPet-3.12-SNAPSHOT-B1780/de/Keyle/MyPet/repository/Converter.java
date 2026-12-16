// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository;

import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.repository.Repository;
import java.io.File;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import java.util.HashSet;
import de.Keyle.MyPet.api.repository.RepositoryInitException;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.repository.types.SqLiteRepository;
import de.Keyle.MyPet.repository.types.MongoDbRepository;
import de.Keyle.MyPet.repository.types.MySqlRepository;
import de.Keyle.MyPet.repository.types.NbtRepository;
import de.Keyle.MyPet.api.Configuration;

public class Converter
{
    public static boolean convert() {
        if (Configuration.Repository.CONVERT_FROM.equalsIgnoreCase(Configuration.Repository.REPOSITORY_TYPE)) {
            return false;
        }
        Repository fromRepo;
        if (Configuration.Repository.CONVERT_FROM.equalsIgnoreCase("NBT")) {
            fromRepo = new NbtRepository();
        }
        else if (Configuration.Repository.CONVERT_FROM.equalsIgnoreCase("MySQL")) {
            fromRepo = new MySqlRepository();
        }
        else if (Configuration.Repository.CONVERT_FROM.equalsIgnoreCase("MongoDB")) {
            fromRepo = new MongoDbRepository();
        }
        else {
            if (!Configuration.Repository.CONVERT_FROM.equalsIgnoreCase("SQLite")) {
                return false;
            }
            fromRepo = new SqLiteRepository();
        }
        MyPetApi.getLogger().info("Converting from " + Configuration.Repository.CONVERT_FROM + " to " + Configuration.Repository.REPOSITORY_TYPE + "...");
        try {
            fromRepo.init();
        }
        catch (final RepositoryInitException e) {
            return false;
        }
        final Repository toRepo = MyPetApi.getRepository();
        final List<MyPetPlayer> playerList = fromRepo.getAllMyPetPlayers();
        if (toRepo instanceof NbtRepository) {
            return false;
        }
        if (toRepo instanceof MySqlRepository) {
            ((MySqlRepository)toRepo).addMyPetPlayers(playerList);
        }
        else if (toRepo instanceof SqLiteRepository) {
            ((SqLiteRepository)toRepo).addMyPetPlayers(playerList);
        }
        else if (toRepo instanceof MongoDbRepository) {
            final HashSet<String> playerNames = new HashSet<String>();
            for (final MyPetPlayer player : playerList) {
                final String playerName = player.getName();
                if (playerNames.contains(playerName)) {
                    MyPetApi.getLogger().info("Found duplicate Player: " + player.toString());
                }
                else {
                    playerNames.add(playerName);
                    ((MongoDbRepository)toRepo).addMyPetPlayer(player);
                }
            }
        }
        final List<StoredMyPet> pets = fromRepo.getAllMyPets();
        if (toRepo instanceof MySqlRepository) {
            ((MySqlRepository)toRepo).addMyPets(pets);
        }
        else if (toRepo instanceof SqLiteRepository) {
            ((SqLiteRepository)toRepo).addMyPets(pets);
        }
        else if (toRepo instanceof MongoDbRepository) {
            for (final StoredMyPet pet : pets) {
                ((MongoDbRepository)toRepo).addMyPet(pet);
            }
        }
        toRepo.save();
        fromRepo.disable();
        if (Configuration.Repository.CONVERT_FROM.equalsIgnoreCase("NBT")) {
            final File nbtFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "My.Pets");
            final File nbtFileOld = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "My.Pets.old");
            nbtFile.renameTo(nbtFileOld);
            MyPetApi.getPlugin().getConfig().set("MyPet.Repository.Type", (Object)Configuration.Repository.REPOSITORY_TYPE);
            MyPetApi.getPlugin().getConfig().set("MyPet.Repository.NBT", (Object)null);
        }
        MyPetApi.getPlugin().getConfig().set("MyPet.Repository.ConvertFrom", (Object)"-");
        MyPetApi.getPlugin().saveConfig();
        MyPetApi.getLogger().info("Conversion from " + Configuration.Repository.CONVERT_FROM + " to " + Configuration.Repository.REPOSITORY_TYPE + " complete!");
        return true;
    }
}
