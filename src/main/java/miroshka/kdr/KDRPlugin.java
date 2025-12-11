package miroshka.kdr;

import miroshka.kdr.command.KDRCommand;
import miroshka.kdr.language.KDRLanguage;
import miroshka.kdr.listener.KDRListener;
import miroshka.kdr.manager.KDRManager;
import org.allaymc.api.plugin.Plugin;
import org.allaymc.api.registry.Registries;
import org.allaymc.papi.PlaceholderAPI;

import static org.allaymc.api.server.Server.getInstance;

public class KDRPlugin extends Plugin {
    private KDRManager manager;

    @Override
    public void onEnable() {
        this.manager = new KDRManager(getPluginContainer().dataFolder().toFile());
        KDRLanguage.getInstance().load();
        
        getInstance().getEventBus().registerListener(new KDRListener(manager));
        Registries.COMMANDS.register(new KDRCommand(manager));
        
        getInstance().getScheduler().scheduleRepeating(this, () -> {
            manager.save();
            return true;
        }, 36000 * 50);
        
        if (getInstance().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            PlaceholderAPI.getAPI().registerPlaceholder(this, "kdr_kills", (player, params) ->
                String.valueOf(manager.getKills(player.getCommandSenderName())));
            PlaceholderAPI.getAPI().registerPlaceholder(this, "kdr_deaths", (player, params) ->
                String.valueOf(manager.getDeaths(player.getCommandSenderName())));
            PlaceholderAPI.getAPI().registerPlaceholder(this, "kdr_kdr", (player, params) ->
                String.format("%.2f", manager.getKDR(player.getCommandSenderName())));
            getPluginLogger().info("Registered KDR placeholders!");
        }

        getPluginLogger().info("KDR Plugin enabled!");
    }

    @Override
    public void onDisable() {
        if (manager != null) {
            manager.save();
        }
    }
}
