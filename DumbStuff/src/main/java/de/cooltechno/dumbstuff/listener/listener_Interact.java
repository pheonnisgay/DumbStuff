package de.cooltechno.dumbstuff.listener;

import de.cooltechno.dumbstuff.util.ItemAPI;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.RayTraceResult;

public class listener_Interact implements Listener {

    ItemStack LightningRod = new ItemAPI(Material.BREEZE_ROD).setName("§3Lighting Rod").build();

    @EventHandler
    public void onHit(PlayerInteractEvent event){
        Player player = event.getPlayer();
        if (event.getAction().isLeftClick()) {
            if (event.getItem().equals(LightningRod)) {
                SpawnLighting(player);
            }
        }
    }


    public void SpawnLighting(Player player){
        RayTraceResult result = player.getWorld().rayTraceBlocks(
                player.getEyeLocation(),
                player.getLocation().getDirection(),
                100
        );

        if (result != null && result.getHitPosition() != null) {
            Location loc = result.getHitBlock().getLocation();
            loc.getWorld().spawn(loc, org.bukkit.entity.LightningStrike.class);
        }

    }

}
