package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.Main;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.RayTraceResult;

import java.util.ArrayList;
import java.util.List;

public class command_LightningLook implements CommandExecutor {

    public final List<Player> LightnightMode = new ArrayList<>();


    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;

        if (LightnightMode.contains(player)){
            LightnightMode.remove(player);
            player.sendMessage("§cLightning Look mode disabled.");
            return false;
        }
        LightnightMode.add(player);
        player.sendMessage("§aLightning Look mode enabled.");
        LightnightLook(player);
        return false;
    }


    public void LightnightLook(Player player){
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline() || !LightnightMode.contains(player)) {
                    cancel();
                    return;
                }

                RayTraceResult result = player.getWorld().rayTraceEntities(
                        player.getEyeLocation(),
                        player.getLocation().getDirection(),
                        100,
                        entity -> !entity.equals(player)
                );

                if (result != null && result.getHitPosition() != null) {
                    Location loc = result.getHitEntity().getLocation();
                    SpawnLightning(loc,player);
                }
            }
        }.runTaskTimer(Main.plugin, 0L, 5L);
    }


    public void SpawnLightning(Location loc,Player player){
        player.getWorld().spawn(loc, org.bukkit.entity.LightningStrike.class, lightning -> {
            lightning.setCausingPlayer(player);
        });
    }

}
