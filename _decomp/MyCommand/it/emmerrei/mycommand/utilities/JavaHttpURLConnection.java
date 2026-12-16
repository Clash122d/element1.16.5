// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.io.DataOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.bukkit.configuration.file.FileConfiguration;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.File;
import it.emmerrei.mycommand.sql.SQLClass;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class JavaHttpURLConnection
{
    static Logger log;
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0";
    
    static {
        JavaHttpURLConnection.log = Logger.getLogger("Minecraft");
    }
    
    public static void main(final String url, final boolean GetResponse, final String Save_Response, final Player player, final boolean ShowOutputinGame, String UserAgent, final String RequestMethod, final String Post_Parameters, final String get_json_string, final String get_run_command) throws Exception {
        JavaHttpURLConnection.log.info("[Mycmd] Starting Http " + RequestMethod + " request");
        if (UserAgent == null) {
            UserAgent = "Mozilla/5.0";
        }
        final JavaHttpURLConnection http = new JavaHttpURLConnection();
        if (RequestMethod.equalsIgnoreCase("POST")) {
            try {
                http.sendPost(url, GetResponse, Save_Response, player, ShowOutputinGame, UserAgent, "POST", Post_Parameters);
            }
            catch (final Exception e) {
                JavaHttpURLConnection.log.info("[MyCmd] Error : " + e);
            }
        }
        else if (RequestMethod.equalsIgnoreCase("GET")) {
            try {
                http.sendGet(url, GetResponse, Save_Response, player, ShowOutputinGame, UserAgent, "GET", get_json_string, get_run_command);
            }
            catch (final Exception e) {
                JavaHttpURLConnection.log.info("[MyCmd] Error : " + e);
            }
        }
        else {
            JavaHttpURLConnection.log.info("[Mycmd] Request Method not Valid. Use GET or POST only");
        }
    }
    
    private void runCommand(final Player player, final String command, final String output) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    final String Command_to_Run = command.replace("$output", output);
                    player.chat(Command_to_Run);
                    if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                    }
                }
                catch (final Exception ex) {}
            }
        });
    }
    
    private void sendGet(final String url, final boolean GetResponse, final String Save_Response, final Player player, final boolean ShowOutputinGame, final String UserAgent, final String RequestMethod, final String get_json_string, final String get_run_command) throws Exception {
        Main.instance.getServer().getScheduler().runTaskAsynchronously((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    final URL obj = new URL(url);
                    final HttpURLConnection con = (HttpURLConnection)obj.openConnection();
                    con.setRequestMethod(RequestMethod);
                    con.setRequestProperty("User-Agent", UserAgent);
                    final int responseCode = con.getResponseCode();
                    JavaHttpURLConnection.log.info("[Mycmd] Sending " + RequestMethod + " request to : " + url);
                    JavaHttpURLConnection.log.info("[Mycmd] Response Code : " + responseCode);
                    final BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                    final StringBuffer response = new StringBuffer();
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                    in.close();
                    if (GetResponse) {
                        if (!get_json_string.equalsIgnoreCase("")) {
                            final JsonObject jsonString = new JsonParser().parse(response.toString()).getAsJsonObject();
                            final JsonElement output = jsonString.getAsJsonObject().get(get_json_string);
                            if (!get_run_command.equalsIgnoreCase("")) {
                                JavaHttpURLConnection.this.runCommand(player, get_run_command, output.getAsString());
                            }
                        }
                        else {
                            JavaHttpURLConnection.log.info("[Mycmd] Page Response : " + response.toString());
                            if (ShowOutputinGame) {
                                String[] split;
                                for (int length = (split = response.toString().split("<newline>")).length, i = 0; i < length; ++i) {
                                    final String s = split[i];
                                    player.sendMessage(s.replace("&", "§"));
                                }
                            }
                            if (!get_run_command.equalsIgnoreCase("")) {
                                JavaHttpURLConnection.this.runCommand(player, get_run_command, response.toString());
                            }
                        }
                    }
                    if (Save_Response != null) {
                        String PLAYER_NAME_OR_UUID = "";
                        if (Main.USE_UUID_FOR_PLAYERDATA) {
                            PLAYER_NAME_OR_UUID = String.valueOf(player.getUniqueId());
                        }
                        else {
                            PLAYER_NAME_OR_UUID = player.getName();
                        }
                        if (SQLClass.SQL_USE) {
                            SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, Save_Response, response.toString());
                            JavaHttpURLConnection.log.info("[Mycmd] Saved in the mysql database as Player : " + player.getName());
                        }
                        else {
                            final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                            PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + Save_Response, (Object)response.toString());
                            try {
                                final File PlayerDataFile = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                                PlayerDataConfigurationFile.save(PlayerDataFile);
                                JavaHttpURLConnection.log.info("[Mycmd] Saved in MyCommand/playerdata/" + PLAYER_NAME_OR_UUID + ".yml as player (name_or_uuid)");
                            }
                            catch (final IOException ex) {}
                        }
                    }
                }
                catch (final Exception ex2) {}
            }
        });
    }
    
    private void sendPost(final String url, final boolean GetResponse, final String Save_Response, final Player player, final boolean ShowOutputinGame, final String UserAgent, final String RequestMethod, final String Post_Parameters) throws Exception {
        final URL obj = new URL(url);
        final HttpsURLConnection con = (HttpsURLConnection)obj.openConnection();
        con.setRequestMethod(RequestMethod);
        con.setRequestProperty("User-Agent", UserAgent);
        con.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
        con.setDoOutput(true);
        final DataOutputStream wr = new DataOutputStream(con.getOutputStream());
        wr.writeBytes(Post_Parameters);
        wr.flush();
        wr.close();
        final int responseCode = con.getResponseCode();
        JavaHttpURLConnection.log.info("[Mycmd] Sending 'POST' request to URL : " + url);
        JavaHttpURLConnection.log.info("[Mycmd] Post parameters : " + Post_Parameters);
        JavaHttpURLConnection.log.info("[Mycmd] Response Code : " + responseCode);
        final BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        final StringBuffer response = new StringBuffer();
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        if (GetResponse) {
            JavaHttpURLConnection.log.info("[Mycmd] Page Response : " + response.toString());
            if (ShowOutputinGame) {
                player.sendMessage(response.toString().replace("&", "§"));
            }
        }
        if (Save_Response != null) {
            String PLAYER_NAME_OR_UUID = "";
            if (Main.USE_UUID_FOR_PLAYERDATA) {
                PLAYER_NAME_OR_UUID = String.valueOf(player.getUniqueId());
            }
            else {
                PLAYER_NAME_OR_UUID = player.getName();
            }
            if (SQLClass.SQL_USE) {
                SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, Save_Response, response.toString());
                JavaHttpURLConnection.log.info("[Mycmd] Saved in the mysql database as Player : " + player.getName());
            }
            else {
                final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
                PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + Save_Response, (Object)response.toString());
                try {
                    final File PlayerDataFile = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                    PlayerDataConfigurationFile.save(PlayerDataFile);
                    JavaHttpURLConnection.log.info("[Mycmd] Saved in MyCommand/playerdata/" + PLAYER_NAME_OR_UUID + ".yml as player (name_or_uuid)");
                }
                catch (final IOException ex) {}
            }
        }
    }
}
