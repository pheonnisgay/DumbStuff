package de.cooltechno.dumbstuff.commands;

import de.cooltechno.dumbstuff.Main;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.block.TNTPrimeEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.RayTraceResult;

import java.util.ArrayList;
import java.util.List;

public class command_LookTnT implements CommandExecutor {

    public final List<Player> TnTMode = new ArrayList<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Im sorry but this command can only be executed by a Player");
            return false;
        }
        Player player = (Player) sender;

        if (TnTMode.contains(player)){
            TnTMode.remove(player);
            player.sendMessage("§cTNT Look mode disabled.");
            return false;
        }
        TnTMode.add(player);
        player.sendMessage("§aTNT Look mode enabled.");
        TnTLook(player);
        return false;
    }

    private void TnTLook(Player player) {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline() || !TnTMode.contains(player)) {
                    cancel();
                    return;
                }

                RayTraceResult result = player.getWorld().rayTraceBlocks(
                        player.getEyeLocation(),
                        player.getLocation().getDirection(),
                        100
                );

                if (result != null && result.getHitPosition() != null) {
                    Location loc = result.getHitPosition().toLocation(player.getWorld());
                    spawnTNT(loc);
                }
            }
        }.runTaskTimer(Main.plugin, 0L, 1L);
    }

    private void spawnTNT(Location loc) {
        World world = loc.getWorld();
        if (world == null) return;

        TNTPrimed tnt = world.spawn(loc.add(0, 1, 0), TNTPrimed.class);
        tnt.setFuseTicks(60); // explode after 3 seconds
    }



}
