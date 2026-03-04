package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.*;
import org.bukkit.scheduler.BukkitRunnable;

public class command_test implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;

        if (args.length != 1){
            player.sendMessage("§cWrong Syntax: §b/test <feature>");
            return false;
        }


        return false;
    }

}
