package miroshka.kdr.manager;

import org.allaymc.api.utils.config.Config;
import java.io.File;

public class KDRManager {
    private final Config data;

    public KDRManager(File dataFolder) {
        this.data = new Config(new File(dataFolder, "kdr_data.yml"), Config.YAML);
    }

    public void save() {
        data.save();
    }

    public int getKills(String name) {
        return data.getInt("kills." + name, 0);
    }

    public int getDeaths(String name) {
        return data.getInt("deaths." + name, 0);
    }

    public double getKDR(String name) {
        int deaths = getDeaths(name);
        if (deaths == 0) return getKills(name);
        return (double) getKills(name) / deaths;
    }

    public void addKill(String name) {
        data.set("kills." + name, getKills(name) + 1);
    }

    public void addDeath(String name) {
        data.set("deaths." + name, getDeaths(name) + 1);
    }

    public String getTopKDRPlayer() {
        String topPlayer = "None";
        double topKDR = -1.0;

        if (!data.isSection("kills")) return topPlayer;
        
        for (String name : data.getSection("kills").getKeys()) {
            double kdr = getKDR(name);
            if (kdr > topKDR) {
                topKDR = kdr;
                topPlayer = name;
            }
        }
        return topPlayer;
    }

    public double getTopKDRScore() {
        double topKDR = 0;
        
        if (!data.isSection("kills")) return topKDR;

        for (String name : data.getSection("kills").getKeys()) {
            double kdr = getKDR(name);
            if (kdr > topKDR) {
                topKDR = kdr;
            }
        }
        return topKDR;
    }
}
