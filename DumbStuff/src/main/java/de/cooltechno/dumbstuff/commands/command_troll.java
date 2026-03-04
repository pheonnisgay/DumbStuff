package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.inventories.inventory_troll;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class command_troll implements CommandExecutor {

    inventory_troll inventoryTroll = new inventory_troll();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;
        if (args.length != 1){
            player.sendMessage("Wrong Syntax: /troll <target>");
            return false;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        player.openInventory(inventoryTroll.CreateTrollInv(player, target));
        return false;
    }

}
