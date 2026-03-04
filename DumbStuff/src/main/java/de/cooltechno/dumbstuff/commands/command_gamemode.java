package de.cooltechno.dumbstuff.commands;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class command_gamemode implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;

        if (args.length < 1 || args.length > 2){
            player.sendMessage("§c§bWrong Syntax: /gm <0/1/2/3>) or /gm <Player> <0/1/2/3>");
            return false;
        }

        if (args.length != 1){
            Player target = Bukkit.getPlayerExact(args[1]);
            setGamemode(target,args[0]);
            return false;
        }

        setGamemode(player,args[0]);
        return false;
    }


    public void setGamemode(Player player,String gm){

        switch (gm){

            case "0":
                player.setGameMode(GameMode.SURVIVAL);
                break;
            case "1":
                player.setGameMode(GameMode.CREATIVE);
                break;
            case "2":
                player.setGameMode(GameMode.ADVENTURE);
                break;
            case "3":
                player.setGameMode(GameMode.SPECTATOR);
                break;
            default:
                player.sendMessage("§cNot a valid gamemode");
                break;
        }

    }


}
