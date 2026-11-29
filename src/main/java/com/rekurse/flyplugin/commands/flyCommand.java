package com.rekurse.flyplugin.commands;

import com.rekurse.flyplugin.utils.Utils;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class flyCommand implements CommandExecutor {

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (args.length == 2) {
            if (!sender.hasPermission("flyplugin.fly")) {
                sender.sendMessage(Utils.mm("<red>You do not have permission!"));
                return true;
            }

            Player target = Bukkit.getPlayerExact(args[0]);

            if (target == null) {
                sender.sendMessage(Utils.mm("<red>Player not found!"));
                return true;
            }

            TagResolver playerName =
                    Utils.playerPlaceholder(target.getName());

            if (args[1].equalsIgnoreCase("enable")) {
                if (target.getAllowFlight()) {
                    sender.sendMessage(Utils.mm(
                            "<yellow><player> already has flight enabled!",
                            playerName
                    ));
                    return true;
                }

                target.setAllowFlight(true);
                sender.sendMessage(Utils.mm(
                        "<green>Flight enabled for <player>",
                        playerName
                ));
                target.sendMessage(Utils.mm("<green>Flight enabled!"));
                return true;
            }

            if (args[1].equalsIgnoreCase("disable")) {
                if (!target.getAllowFlight()) {
                    sender.sendMessage(Utils.mm(
                            "<yellow><player> already has flight disabled!",
                            playerName
                    ));
                    return true;
                }

                target.setFlying(false);
                target.setAllowFlight(false);
                sender.sendMessage(Utils.mm(
                        "<red>Flight disabled for <player>",
                        playerName
                ));
                target.sendMessage(Utils.mm("<red>Flight disabled!"));
                return true;
            }

            sender.sendMessage(Utils.mm(
                    "<red>Usage: /fly <player> <enable|disable>"
            ));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(Utils.mm(
                    "<red>This command can only be used by players."
            ));
            return true;
        }

        if (!player.hasPermission("flyplugin.fly")) {
            player.sendMessage(Utils.mm(
                    "<red>You do not have permission to fly!"
            ));
            return true;
        }

        if (player.getAllowFlight()) {
            player.setAllowFlight(false);
            player.setFlying(false);
            player.sendMessage(Utils.mm("<red>Flight disabled!"));
        } else {
            player.setAllowFlight(true);
            player.setFlying(true);
            player.sendMessage(Utils.mm("<green>Flight enabled!"));
        }

        return true;
    }
}
