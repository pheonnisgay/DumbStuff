package de.cooltechno.dumbstuff.listener;

import de.cooltechno.dumbstuff.util.ItemAPI;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;

public class listener_DJump implements Listener {

    ItemStack Spring = new ItemAPI(Material.FEATHER).setName("§gDJump").setLore("You will get propelled on right click").build();

    @EventHandler
    public void onDoubleJump(PlayerToggleFlightEvent event){
        Player player = event.getPlayer();

        if (player.getGameMode().equals(GameMode.SURVIVAL) || player.getGameMode().equals(GameMode.ADVENTURE)){
            player.setVelocity(player.getLocation().getDirection().multiply(1).setY(1));
            event.setCancelled(true);

        }
    }

    @EventHandler
    public void onInteract(PlayerDropItemEvent event){
        Player player = event.getPlayer();

        if (player.getGameMode().equals(GameMode.CREATIVE) || player.getGameMode().equals(GameMode.SPECTATOR)){
            return;
        }

        if (event.getItemDrop().getItemStack().equals(Spring)){
            if (player.getAllowFlight()){
                player.setAllowFlight(false);
                player.sendMessage("§6You can no longer jump in the air");
                event.setCancelled(true);
                return;
            }
            player.setAllowFlight(true);
            player.sendMessage("§gYou can now jump in the air");
            event.setCancelled(true);
        }

    }

}
