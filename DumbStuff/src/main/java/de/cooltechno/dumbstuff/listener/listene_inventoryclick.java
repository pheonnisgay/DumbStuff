package de.cooltechno.dumbstuff.listener;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import de.cooltechno.dumbstuff.util.ItemAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class listene_inventoryclick implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event){
        if (event.getClickedInventory() == null){
            event.setCancelled(false);
            return;
        }
        if (event.getCurrentItem() == null || event.getCurrentItem().getItemMeta() == null){
            return;
        }

        Player target = (Player) event.getClickedInventory().getHolder();

        if (event.getCurrentItem().getItemMeta().getDisplayName().equals("§6Open Demoscreen")){
            event.setCancelled(true);
            target.showDemoScreen();
        }
        if (event.getCurrentItem().getItemMeta().getDisplayName().equals("test")){
            event.setCancelled(true);
            target.setVelocity(target.getVelocity().setY(0.3).setZ(0.3).setX(0.3));
        }



    }

}
