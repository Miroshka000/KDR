package miroshka.kdr.command;

import miroshka.kdr.language.KDRLanguage;
import miroshka.kdr.manager.KDRManager;
import org.allaymc.api.command.Command;
import org.allaymc.api.command.CommandResult;
import org.allaymc.api.command.CommandSender;
import org.allaymc.api.command.tree.CommandContext;
import org.allaymc.api.command.tree.CommandTree;
import org.allaymc.api.entity.interfaces.EntityPlayer;
import org.allaymc.api.permission.Tristate;

public class KDRCommand extends Command {
    private final KDRManager manager;

    public KDRCommand(KDRManager manager) {
        super("kdr", "Check KDR stats", "kdr.command");
        this.manager = manager;
    }

    @Override
    public void prepareCommandTree(CommandTree tree) {
        tree.getRoot().exec(this::executeSelf)
            .str("arg").exec(this::executeArg);
    }

    private CommandResult executeSelf(CommandContext context) {
        CommandSender sender = context.getSender();
        if (sender instanceof EntityPlayer player) {
            sendStats(sender, player.getCommandSenderName());
        } else {
            sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.console_usage_error"));
        }
        return context.success();
    }

    private CommandResult executeArg(CommandContext context) {
        CommandSender sender = context.getSender();
        if (context.getArgs().length == 0) {
             return executeSelf(context);
        }
        
        String arg = context.getArgs()[0];

        if (arg.equalsIgnoreCase("top")) {
            if (sender.hasPermission("kdr.top") != Tristate.TRUE) {
                sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.no_permission_top"));
                return context.success();
            }
            sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.top_message", 
                String.format("%.2f", manager.getTopKDRScore()), 
                manager.getTopKDRPlayer()));
        } else {
            if (sender.hasPermission("kdr.others") != Tristate.TRUE) {
                sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.no_permission_others"));
                return context.success();
            }
            sendStats(sender, arg);
        }
        return context.success();
    }

    private void sendStats(CommandSender sender, String playerName) {
        sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.stats_kills", playerName, manager.getKills(playerName)));
        sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.stats_deaths", playerName, manager.getDeaths(playerName)));
        sender.sendMessage(KDRLanguage.getInstance().tr("kdr.command.stats_kdr", playerName, String.format("%.2f", manager.getKDR(playerName))));
    }
}
