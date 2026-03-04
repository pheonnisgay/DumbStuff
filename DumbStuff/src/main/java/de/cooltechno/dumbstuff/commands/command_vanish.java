package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;

import java.util.ArrayList;
import java.util.List;

public class command_vanish implements CommandExecutor {


    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;
        if (Main.plugin.SetInvisMode(player)){
            PlayerVanish(player);
            return false;
        }
    PlayerUnVanish(player);
        return false;
    }

    public void PlayerVanish(Player player){
        player.setInvulnerable(true);
        for (Player all : Main.plugin.getServer().getOnlinePlayers()){
            all.hideEntity(Main.plugin, player);
        }
    }

    public void PlayerUnVanish(Player player){
        player.setInvulnerable(false);
        for (Player all : Main.plugin.getServer().getOnlinePlayers()){

            //this check is for some reason i dont understand needed :)
            if (!all.canSee(player)){
                all.showPlayer(player);
            }
            all.showPlayer(player);

        }

    }
}
