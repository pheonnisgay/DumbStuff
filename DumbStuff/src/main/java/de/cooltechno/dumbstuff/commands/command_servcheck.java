package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.util.ServerPlayerCheck;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class command_servcheck implements CommandExecutor {

    ServerPlayerCheck serverPlayerCheck = new ServerPlayerCheck();

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;
        String server = String.valueOf(args[0]);

        serverPlayerCheck.ServPCheck(server,player);

        return false;
    }

}
