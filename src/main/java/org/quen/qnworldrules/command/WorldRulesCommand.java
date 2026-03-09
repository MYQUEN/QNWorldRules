package org.quen.qnworldrules.command;

import org.quen.qnworldrules.QNWorldRules;
import org.quen.qnworldrules.config.Lang;
import org.quen.qnworldrules.config.Law;
import org.quen.qnworldrules.listener.QueryListener;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class WorldRulesCommand implements CommandExecutor {
    public static void init() {
        QNWorldRules.getPlugin().getCommand("WorldRules").setExecutor(new WorldRulesCommand());
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        switch (args.length != 0 ? args[0] : "help") {
            case "help":
                if (!sender.hasPermission("WorldRules.admin.help")) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-permission"));
                } else {
                    sender.sendMessage(Lang.get("command-help-message"));
                }
                break;
            case "reload":
                if (!sender.hasPermission("WorldRules.admin.reload")) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-permission"));
                } else {
                    Lang.load();
                    Law.load();
                    sender.sendMessage(Lang.getWithPrefix("command-reload-message"));
                }
                break;
            case "world":
                if (!(sender instanceof Player)) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-player"));
                } else if (!sender.hasPermission("WorldRules.admin.world")) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-permission"));
                } else {
                    sender.sendMessage(Lang.getWithPrefix("command-world-message", ((Player) sender).getWorld().getName()));
                }
                break;
            case "query":
                if (!(sender instanceof Player)) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-player"));
                } else if (!sender.hasPermission("WorldRules.admin.query")) {
                    sender.sendMessage(Lang.getWithPrefix("command-no-permission"));
                } else {
                    UUID uuid = ((Player) sender).getUniqueId();
                    if (QueryListener.add(uuid)) {
                        sender.sendMessage(Lang.getWithPrefix("command-query-enabled"));
                    } else {
                        QueryListener.remove(uuid);
                        sender.sendMessage(Lang.getWithPrefix("command-query-disabled"));
                    }
                }
                break;
            default:
                sender.sendMessage(Lang.getWithPrefix("command-usage-message"));
                break;
        }
        return true;
    }
}
