package xSythv.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

public class flyCmd implements CommandExecutor {

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command cmd, @NonNull String label, String @NonNull [] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("You must be a player to use this command.");
            return true;
        }

        if (!sender.hasPermission("cwfly.fly")) {
            sender.sendMessage("You do not have permission to use this command.");
            return true;
        }

        if (player.getAllowFlight()) {
            player.setFlying(false);
            player.setAllowFlight(false);
            player.sendMessage("OFF.");
        } else {
            player.setFlying(true);
            player.setAllowFlight(true);
            player.sendMessage("ON.");
        }

        return true;
    }
}
