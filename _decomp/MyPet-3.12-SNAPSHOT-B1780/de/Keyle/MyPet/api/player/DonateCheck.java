// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.player;

import java.util.HashMap;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

public class DonateCheck
{
    private static Map<String, Character> donMap;
    
    private static void fillDonMap() {
        BufferedReader donation = null;
        final int timeout = 2000;
        try {
            final URL url = new URL("https://raw.githubusercontent.com/MyPetORG/MyPet/particles/particles.csv");
            final HttpURLConnection huc = (HttpURLConnection)url.openConnection();
            huc.setConnectTimeout(timeout);
            huc.setReadTimeout(timeout);
            huc.setRequestMethod("GET");
            huc.connect();
            donation = new BufferedReader(new InputStreamReader(huc.getInputStream()));
            String line;
            while ((line = donation.readLine()) != null) {
                DonateCheck.donMap.put(line.substring(0, line.length() - 1), line.charAt(line.length() - 1));
            }
        }
        catch (final Exception ex) {}
    }
    
    public static DonationRank getDonationRank(final MyPetPlayer player) {
        try {
            String check;
            if (player.getMojangUUID() != null) {
                check = player.getName() + "," + player.getMojangUUID() + ",";
            }
            else {
                check = player.getName() + ",,";
            }
            if (DonateCheck.donMap.isEmpty()) {
                fillDonMap();
            }
            Character donCheck = '0';
            if (DonateCheck.donMap.containsKey(check)) {
                donCheck = DonateCheck.donMap.get(check);
            }
            switch ((char)donCheck) {
                case '1': {
                    return DonationRank.Donator;
                }
                case '2': {
                    return DonationRank.Developer;
                }
                case '3': {
                    return DonationRank.Translator;
                }
                case '4': {
                    return DonationRank.Helper;
                }
                case '5': {
                    return DonationRank.Creator;
                }
                case '6': {
                    return DonationRank.Premium;
                }
            }
        }
        catch (final Exception ex) {
            return (DonationRank)ex;
        }
        finally {
            return DonationRank.None;
        }
    }
    
    static {
        DonateCheck.donMap = new HashMap<String, Character>();
    }
    
    public enum DonationRank
    {
        Creator("\u2623"), 
        Donator("\u2764"), 
        Translator("\u2708"), 
        Developer("\u272a"), 
        Helper("\u2618"), 
        Premium("$"), 
        None("");
        
        String defaultIcon;
        
        private DonationRank(final String defaultIcon) {
            this.defaultIcon = defaultIcon;
        }
        
        public String getDefaultIcon() {
            return this.defaultIcon;
        }
    }
}
